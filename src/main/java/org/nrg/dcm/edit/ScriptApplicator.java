/**
 * Copyright 2009-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

import org.antlr.runtime.ANTLRInputStream;
import org.antlr.runtime.CommonTokenStream;
import org.antlr.runtime.RecognitionException;
import org.antlr.runtime.tree.CommonTree;
import org.antlr.runtime.tree.CommonTreeNodeStream;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.io.DicomOutputStream;
import org.nrg.dcm.edit.DicomUtils.DicomObjectException;
import org.nrg.dcm.edit.fn.Format;
import org.nrg.dcm.edit.fn.GetURL;
import org.nrg.dcm.edit.fn.Lowercase;
import org.nrg.dcm.edit.fn.Match;
import org.nrg.dcm.edit.fn.Replace;
import org.nrg.dcm.edit.fn.Substring;
import org.nrg.dcm.edit.fn.Uppercase;
import org.nrg.dcm.edit.gen.UIDGenerator;
import org.nrg.io.FileMapper;
import org.nrg.io.PresuffixFileMapper;
import org.nrg.util.GraphUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public final class ScriptApplicator {
    private final Logger logger = LoggerFactory.getLogger(ScriptApplicator.class);
    private final StatementList statements;
    private final EditDCMTreeParser astParser;

    public ScriptApplicator(final InputStream script, final Map functions, final Map generators)
    throws IOException,ScriptEvaluationException {
        if (null == script) {
            statements = new StatementArrayList();
            astParser = null;
        } else {
            try {
                final EditDCMLexer lexer = new EditDCMLexer(new ANTLRInputStream(script));
                final EditDCMParser parser = new EditDCMParser(new CommonTokenStream(lexer));
                final EditDCMParser.script_return sr = parser.script();  // start rule method

                logger.trace("parsing to AST");
                final CommonTree ast = (CommonTree) sr.getTree();
                if (null == ast) {
                    logger.trace("unparseable");
                    astParser = null;
                    statements = new StatementArrayList();
                } else {
                    astParser = new EditDCMTreeParser(new CommonTreeNodeStream(ast));
                    astParser.setFunction(Substring.name, new Substring());
                    astParser.setFunction(Format.name, new Format());
                    astParser.setFunction(Lowercase.name, new Lowercase());
                    astParser.setFunction(Uppercase.name, new Uppercase());
                    astParser.setFunction(GetURL.name, new GetURL());
                    astParser.setFunction(Replace.name, new Replace());
                    astParser.setFunction(Match.name, new Match());
                    for (final Iterator mei = functions.entrySet().iterator(); mei.hasNext(); ) {
                        final Map.Entry me = (Map.Entry)mei.next();
                        logger.trace("adding function {}", me);
                        astParser.setFunction((String)me.getKey(), (ScriptFunction)me.getValue());
                    }

                    for (final Iterator mei = generators.entrySet().iterator(); mei.hasNext(); ) {
                        final Map.Entry me = (Map.Entry)mei.next();
                        logger.trace("adding generator {}", me);
                        astParser.setGenerator((String)me.getKey(), (ValueGenerator)me.getValue());
                    }
                    if (!generators.containsKey(UIDGenerator.name)) {
                        logger.trace("adding generator {}", UIDGenerator.name);
                        astParser.setGenerator(UIDGenerator.name, new UIDGenerator());
                    }
                    logger.trace("ready to parse");
                    statements = astParser.script();
                    logger.trace(statements.toString());
                }
            } catch (RecognitionException e) {
                throw new ScriptEvaluationException("error parsing script", e);
            }
        }
    }

    public ScriptApplicator(final InputStream script, final Map functions)
    throws IOException,ScriptEvaluationException {
        this(script, functions, Collections.EMPTY_MAP);
    }

    public ScriptApplicator(final InputStream script)
    throws IOException,ScriptEvaluationException {
        this(script, Collections.EMPTY_MAP, Collections.EMPTY_MAP);
    }

    public ScriptApplicator() {
        statements = new StatementArrayList();
        astParser = null;
    }

    public SortedSet getTags() {
        final SortedSet tags = new TreeSet();
        for (final Iterator vi = astParser.getVariables().values().iterator(); vi.hasNext(); ) {
            final Variable v = (Variable)vi.next();
            final Value iv = v.getInitialValue();
            if (null != iv) {
                tags.addAll(v.getInitialValue().getTags());
            }
        }
        for (final Iterator si = statements.getStatements().iterator(); si.hasNext(); ) {
            final Statement s = (Statement)si.next();
            tags.add(Integer.valueOf(s.getOperation().getTag()));
        }
        return tags;
    }

    public Variable getVariable(final String label) {
        return astParser.getVariable(label);
    }

    public Map getVariables() {
        return astParser.getVariables();
    }

    public List getSortedVariables(final Collection excluding) {
        final Map graph = new LinkedHashMap();
        for (final Iterator i = astParser.getVariables().values().iterator(); i.hasNext(); ) {
            final Variable v = (Variable)i.next();
            if (!excluding.contains(v.getName())) {
                final Value iv = v.getInitialValue();
                final Collection dependencies = new ArrayList();
                if (null != iv) {
                    for (final Iterator di = iv.getVariables().iterator(); di.hasNext(); ) {
                        final Variable dv = (Variable)di.next();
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


    public List getSortedVariables(final String[] excluding) {
        return getSortedVariables(Arrays.asList(excluding));
    }

    public List getSortedVariables() {
        return this.getSortedVariables(Collections.EMPTY_LIST);
    }

    public StatementList getStatements() {
        return statements;
    }

    public DicomObject apply(final File f, final DicomObject o)
    throws AttributeException,ScriptEvaluationException {
        final List actions = statements.getActions(f, o);
        // In order to ensure the semantics of multiple matching operations
        // (i.e., that the first match applies), we apply the operations
        // in reverse order.
        Collections.reverse(actions);
        for (final Iterator i = actions.iterator(); i.hasNext(); ) {
            ((Action)i.next()).apply();
        }
        return o;
    }


    public DicomObject apply(final File f)
    throws IOException,AttributeException,DicomObjectException,ScriptEvaluationException {
        return apply(f, DicomUtils.read(f));
    }

    public void setGenerator(final String label, final ValueGenerator generator) {
        astParser.setGenerator(label, generator);
    }

    public void setFunction(final String label, final ScriptFunction function) {
        astParser.setFunction(label, function);
    }


    /**
     * @param args
     */
    public static void main(final String args[]) throws Exception {
        final InputStream in;
        if (0 == args.length || "".equals(args[0])) {
            in = System.in;
        } else {
            in = new FileInputStream(args[0]);
        }
        final ScriptApplicator applicator;
        try {
            applicator = new ScriptApplicator(in);
        } finally {
            in.close();
        }

        final FileMapper mapper = new PresuffixFileMapper("-mod");

        for (int i = 1; i < args.length; i++) {
            final File f = new File(args[i]);
            final DicomOutputStream out = new DicomOutputStream(new FileOutputStream(mapper.map(f)));
            try {
                out.writeDicomFile(applicator.apply(f));
            } finally {
                out.close();
            }
        }
    }
}
