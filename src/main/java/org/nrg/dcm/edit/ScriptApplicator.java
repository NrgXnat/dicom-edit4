/*
 * DicomBrowser: org.nrg.dcm.edit.ScriptApplicator
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import lombok.extern.slf4j.Slf4j;
import org.antlr.runtime.ANTLRInputStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.tree.CommonTree;
import org.antlr.runtime.tree.CommonTreeNodeStream;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.DicomUtils;
import org.nrg.dcm.edit.fn.*;
import org.nrg.dcm.edit.gen.UIDGenerator;
import org.nrg.io.PresuffixFileMapper;
import org.nrg.util.GraphUtils;

import java.io.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
@Slf4j
public final class ScriptApplicator {
    private final List<Statement> statements;
    private final EditDCMTreeParser astParser;

    public ScriptApplicator(final InputStream script,
                            final Map<String, ScriptFunction> functions,
                            final Map<String, ValueGenerator> generators)
            throws IOException, ScriptEvaluationException {
        if (null == script) {
            statements = Collections.emptyList();
            astParser = null;
        } else {
            try {
                final EditDCMLexer                lexer  = new EditDCMLexer(new ANTLRInputStream(script));
                final EditDCMParser               parser = new EditDCMParser(new CommonTokenStream(lexer));
                final EditDCMParser.script_return sr     = parser.script();  // start rule method

                log.trace("parsing to AST");
                final CommonTree ast = (CommonTree) sr.getTree();
                if (null == ast) {
                    log.trace("Unparsable");
                    astParser = null;
                    statements = new ArrayList<>();
                } else {
                    astParser = new EditDCMTreeParser(new CommonTreeNodeStream(ast));
                    astParser.setFunction(Substring.name, new Substring());
                    astParser.setFunction(Format.name, new Format());
                    astParser.setFunction(Lowercase.name, new Lowercase());
                    astParser.setFunction(Uppercase.name, new Uppercase());
                    astParser.setFunction(GetURL.name, new GetURL());
                    astParser.setFunction(Replace.name, new Replace());
                    astParser.setFunction(Match.name, new Match());
                    astParser.setFunction(UrlEncode.name, new UrlEncode());
                    astParser.setFunction(HashUID.name, new HashUID());
                    for (final Map.Entry<String, ScriptFunction> me : functions.entrySet()) {
                        log.trace("adding function {}", me);
                        astParser.setFunction(me.getKey(), me.getValue());
                    }

                    for (final Map.Entry<String, ValueGenerator> me : generators.entrySet()) {
                        log.trace("adding generator {}", me);
                        astParser.setGenerator(me.getKey(), me.getValue());
                    }
                    if (!generators.containsKey(UIDGenerator.name)) {
                        log.trace("adding generator {}", UIDGenerator.name);
                        astParser.setGenerator(UIDGenerator.name, new UIDGenerator());
                    }
                    log.trace("ready to parse");
                    statements = astParser.script();
                    log.trace("{}", statements);
                }
            } catch (RecognitionException e) {
                throw new ScriptEvaluationException("error parsing script", e);
            }
        }
    }

    @SuppressWarnings("unused")
    public ScriptApplicator(final InputStream script, final Map<String, ScriptFunction> functions)
            throws IOException, ScriptEvaluationException {
        this(script, functions, new HashMap<>());
    }

    public ScriptApplicator(final InputStream script)
            throws IOException, ScriptEvaluationException {
        this(script, new HashMap<>(), new HashMap<>());
    }

    @SuppressWarnings("unused")
    public ScriptApplicator() {
        statements = Collections.emptyList();
        astParser = null;
    }

    public int getTopTag() {
        return statements.isEmpty() ? 0 : statements.parallelStream().map(Statement::getTopTag).max(Integer::compareTo).orElse(0);
    }

    public Variable getVariable(final String label) {
        return null == astParser ? null : astParser.getVariable(label);
    }

    public Map<String, Variable> getVariables() {
        return null == astParser ? Collections.emptyMap() : astParser.getVariables();
    }

    public List<Variable> getSortedVariables(final Collection<String> excluding) {
        final Map<Variable, Collection<Variable>> graph = new LinkedHashMap<>();
        for (final Variable v : getVariables().values()) {
            if (!excluding.contains(v.getName())) {
                final Value                iv           = v.getInitialValue();
                final Collection<Variable> dependencies = new ArrayList<>();
                if (null != iv) {
                    for (final Variable dv : iv.getVariables()) {
                        if (!excluding.contains(dv.getName())) {
                            dependencies.add(dv);
                        }
                    }
                }
                graph.put(v, dependencies);
            }
        }
        return GraphUtils.topologicalSort(graph);
    }


    public List<Variable> getSortedVariables(final String[] excluding) {
        return getSortedVariables(Arrays.asList(excluding));
    }

    public List<Variable> getSortedVariables() {
        return this.getSortedVariables(Collections.emptyList());
    }

    public List<Statement> getStatements() {
        return statements;
    }

    public DicomObject apply(final File f, final DicomObject o)
            throws AttributeException, ScriptEvaluationException {
        final List<Action> actions = Statement.getActions(statements, f, o);
        // In order to ensure the semantics of multiple matching operations
        // (i.e., that the first match applies), we apply the operations
        // in reverse order.
        Collections.reverse(actions);
        for (final Action action : actions) {
            action.apply();
        }
        return o;
    }


    public DicomObject apply(final File f)
            throws IOException, AttributeException, ScriptEvaluationException {
        return apply(f, DicomUtils.read(f));
    }

    @SuppressWarnings("unused")
    public void setGenerator(final String label, final ValueGenerator generator) {
        if (null != astParser) {
            astParser.setGenerator(label, generator);
        }
    }

    @SuppressWarnings("unused")
    public void setFunction(final String label, final ScriptFunction function) {
        if (null != astParser) {
            astParser.setFunction(label, function);
        }
    }


    /**
     * @param args The arguments.
     */
    public static void main(final String[] args) throws Exception {
        final ScriptApplicator applicator;
        try (final InputStream in = 0 == args.length || "-".equals(args[0]) ? System.in : new FileInputStream(args[0])) {
            applicator = new ScriptApplicator(in);
        }

        final Function<File, File> mapper = new PresuffixFileMapper("-mod");

        for (final File file : Arrays.stream(args).map(File::new).map(mapper).collect(Collectors.toList())) {
            try (final DicomOutputStream out = new DicomOutputStream(new FileOutputStream(file))) {
                out.writeDicomFile(applicator.apply(file));
            }
        }
    }
}
