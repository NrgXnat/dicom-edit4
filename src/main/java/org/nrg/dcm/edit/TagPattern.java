/**
 * Copyright (c) 2012-2014 Washington University School of Medicine
 */
package org.nrg.dcm.edit;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class TagPattern implements Function<DicomObject,Iterable<int[]>> {
    public static final Character ANY_DIGIT = Character.valueOf('X');
    public static final Character EVEN_DIGIT = Character.valueOf('@');
    public static final Character ODD_DIGIT = Character.valueOf('#');
    public static final ImmutableSet<Character> HEX_DIGITS = ImmutableSet.of('0','1','2','3','4','5','6','7','8','9','a','A','b','B','c','C','d','D','e','E','f','F');

    private static final long MASK_ALL = 0xffffffffL, MAX_EVEN = 0xeeeeeeeeL, MAX_ODD = 0xffffffffL;

    private static boolean matchesMod2(long v, long mask, final int mod2) {
        while (mask != 0) {
            if (0 != (mask & 0xf)) {
                if ((v & 0xf) % 2 != mod2) {
                    return false;
                }
            }
            v >>= 4;
            mask >>= 4;
        }
        return true;
    }

    private final String pattern;
    private final long[] exactMask, anyMask, evenMask, oddMask, exactPart;

    /**
     * Trivial tag matcher for exact tag value
     * @param exact tag
     */
    public TagPattern(final int...exact) {
    	if (0 == exact.length % 2) {
    		throw new IllegalArgumentException("tag pattern must have odd number of components");
    	}
    	exactMask = new long[exact.length];
    	Arrays.fill(exactMask, MASK_ALL);
        anyMask = evenMask = oddMask = new long[exact.length];
        Arrays.fill(anyMask, 0);
        exactPart = new long[exact.length];
        for (int i = 0; i < exact.length; i++) {
        	exactPart[i] = exact[i];
        }
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < exact.length-1; i+=2) {
        	sb.append("(");
        	appendHex(sb, exact[i]);
        	sb.append(")");
        	sb.append("[").append(exact[i+1]).append("]");
        }
        sb.append("(");
        appendHex(sb, exact[exact.length-1]);
        sb.append(")");
        this.pattern = sb.toString();
    }
    
    private static final StringBuilder appendHex(final StringBuilder sb, final int i) {
    	return sb.append(String.format("0x%08x", i));
    }
    
    private static CharSequence safeSubseq(final CharSequence cs, final int begin, final int count) {
    	if (null == cs || begin >= cs.length()) {
    		return "";
    	}
    	final int end = Math.min(cs.length(), begin+count);
    	return cs.subSequence(begin, end);
    }

    private static final Pattern tagPattern = Pattern.compile("\\(([X@#0-9A-Fa-f]{4})\\,([X@#0-9A-Fa-f]{4})\\)");
    private static final Pattern indexPattern = Pattern.compile("\\[([X0-9]|[1-9][0-9]+)\\]");
    
    private static List<String> tokenizeSpec(final CharSequence spec) throws ScriptEvaluationException {  	
    	int pos = 0;
    	ImmutableList.Builder<String> builder = ImmutableList.builder();
    	for (int i = 0; ; i++) {
    		if (pos == spec.length()) {
    			if (0 == i % 2) {
    				throw new ScriptEvaluationException("tag pattern must have odd component count");
    			}
    			return builder.build();
    		}
    		if (0 == i%2) {
    			final Matcher m = tagPattern.matcher(safeSubseq(spec, pos, 11));
    			if (m.matches()) {
    				builder.add(m.group(1) + m.group(2));
    				pos += 11;
    			} else {
        			throw new ScriptEvaluationException("expected tag pattern (gggg,eeee); found " + safeSubseq(spec, pos, 9));  				
    			}
     		} else {
     			final Matcher m = indexPattern.matcher(spec.subSequence(pos, spec.length()));
     			if (m.matches()) {
     				builder.add(m.group(1));
     				pos += m.group(1).length();
     			} else {
     				throw new ScriptEvaluationException("expected sequence index [n]; found "
     						+ spec.subSequence(pos, spec.length()) + " instead");
     			}
     		}
    	}
    }
    
    /**
     * Builds a tag matcher from a tag specification of the form gggg,eeee
     * For each of the four digits, a hex digit 0-9a-fA-F requires a value match
     * X indicates any digit is acceptable
     * @ indicates any even digit is acceptable [02468ace]
     * # indicates any odd digit is acceptable [13579bdf]
     * @param spec tag specification
     */
    public TagPattern(final String spec) throws ScriptEvaluationException {
        pattern = spec;
        final List<String> specs = tokenizeSpec(spec);
        final int length = specs.size();
        exactMask = new long[length];
        anyMask = new long[length];
        evenMask = new long[length];
        oddMask = new long[length];
        exactPart = new long[length];
        for (int i = 0; i < length; i++) {
        	final String s = specs.get(i);
        	if (0 == i%2) {	// tag pattern
                long exactm = 0L, anym = 0L, evenm = 0L, oddm = 0L, exactp = 0L;
                for (int ci = 0; ci < s.length(); ci++) {
                    exactm <<= 4;
                    anym <<= 4;
                    evenm <<= 4;
                    oddm <<= 4;
                    exactp <<= 4;
                    final Character c = s.charAt(ci);
                    if (HEX_DIGITS.contains(c)) {
                        exactm |= 0xf;
                        exactp |= Integer.parseInt(String.valueOf(c), 16);
                    } else if (ANY_DIGIT.equals(c)) {
                        anym |= 0xf;
                    } else if (ODD_DIGIT.equals(c)) {
                        oddm |= 0xf;
                    } else if (EVEN_DIGIT.equals(c)) {
                        evenm |= 0xf;
                    } else {
                        throw new ScriptEvaluationException("unrecognized tag digit '" + c + "' in \"" + s + "\"");
                    }
                }
                assert (exactm | anym | evenm | oddm) == MASK_ALL;
                assert (exactm & anym) == 0;
                assert (exactm & evenm) == 0;
                assert (exactm & oddm) == 0;
                assert (anym & evenm) == 0;
                assert (anym & oddm) == 0;
                assert (evenm & oddm) == 0;
                exactMask[i] = exactm;
                anyMask[i] = anym;
                evenMask[i] = evenm;
                oddMask[i] = oddm;
                this.exactPart[i] = exactp;
        	} else if ("X".equals(s)) {	// wildcard index
        		anyMask[i] = MASK_ALL;
        	} else { // must be numeric index
        		try {
        			exactPart[i] = Long.parseLong(specs.get(i));
        		} catch (NumberFormatException e) {
        			throw new ScriptEvaluationException("expected SQ index, found " + s, e);
        		}
        	}
        }
    }
    
    private int[] tagpath(final List<Integer> path, final int tag) {
    	final int n = path.size();
    	final int[] apath = new int[n+1];
    	for (int i = 0; i < n; i++) {
    		apath[i] = path.get(i);
    	}
    	apath[n] = tag;
    	return apath;
    }

    /**
     * Appends matching tagpaths to the tags list, then returns that list.
     * Assumes that this TagPattern is not exact -- those are filtered out in apply(DicomObject).
     * If the entire path matches up to the last element, and the final element is exact, matching
     * tagpaths are returned even if that final element does not appear in the template object.
     * @param tags accumulator for matching tagpaths
     * @param o DicomObject on which patterns are evaluated
     * @param path tagpath of o (empty for dataset root)
     * @return
     */
    private List<int[]> apply(final List<int[]> tags, final DicomObject o, final List<Integer> path) {
    	final int depth = path.size();
    	assert 0 == depth % 2 : "TagPattern.apply must have even path size";
    	if (MASK_ALL == exactMask[depth]) {
    		final int tag = (int)exactPart[depth];
    		if (depth == exactMask.length - 1) {
    			tags.add(tagpath(path, tag));	// yes, even if tag doesn't exist in template object
    		} else {
    			// descend only if there's a matching SQ
    			final DicomElement e = o.get(tag);
    			if (null != e && e.hasDicomObjects()) {
    				final List<Integer> childpath = Lists.newArrayList();	// really want persistent structure for this
    				childpath.add(tag);
    				for (int i = 0; i < e.countItems(); i++) {
    					if (anyMask[depth+1] != 0 || exactPart[depth+1] == i) {
    						childpath.set(depth+1, i);
    						apply(tags, e.getDicomObject(i), childpath);
    					}
    				}           		    				
    			}
    		}
    	} else { // not exact so we need to scan
    		for (final Iterator<DicomElement> ei = o.datasetIterator(); ei.hasNext(); ) {
    			final DicomElement e = ei.next();
    			final int tag = e.tag();
    			if (apply(tag, depth)) {
    				if (depth == exactMask.length - 1) {
    					tags.add(tagpath(path, tag));
    				} else if (e.hasDicomObjects()) {
    					final List<Integer> childpath = Lists.newArrayList();	// really want persistent structure for this
    					childpath.add(tag);
    					for (int i = 0; i < e.countItems(); i++) {
    						if (anyMask[depth+1] != 0 || exactPart[depth+1] == i) {
    							childpath.set(depth+1, i);
    							apply(tags, e.getDicomObject(i), childpath);
    						}
    					}           		
    				} // else pattern expected this tag to be SQ but it's not. weird but probably ok.
    			}
    		}
    	}
    	return tags;
    }
    
    /**
     * If this pattern is exact, returns the concrete int[] tagpath; otherwise null.
     * @return concrete tagpath or null
     */
    private int[] exactPath() {
    	for (final long m : exactMask) {
    		if (m != MASK_ALL) {
    			return null;
    		}
    	}
    	final int[] tagpath = new int[exactPart.length];
    	for (int i = 0; i < exactPart.length; i++) {
    		tagpath[i] = (int)exactPart[i];
    	}
    	return tagpath;
    }
    
    /*
     * (non-Javadoc)
     * @see com.google.common.base.Function#apply(java.lang.Object)
     */
    public Iterable<int[]> apply(final DicomObject o) {
    	final int[] exactPath = exactPath();
    	if (null == exactPath) {
    		return apply(Lists.<int[]>newArrayList(), o, Lists.<Integer>newArrayList());
    	} else {
    		return Collections.singleton(exactPath);
    	}
    }

    public boolean apply(final int tag, final int offset) {
        final long t = tag & 0xffffffffL;
        return (t & exactMask[offset]) == exactPart[offset]
                && matchesMod2(t, evenMask[offset], 0)
                && matchesMod2(t, oddMask[offset], 1);
    }
    
    /*
     * (non-Javadoc)
     * @see com.google.common.base.Predicate#apply(java.lang.Object)
     */
    public boolean apply(final int tag) {
    	return apply(tag, 0);
    }

    /**
     * Determine the largest tag value this pattern might represent.
     * @return
     */
    public long getTopTag() {
        return exactPart[0] | (evenMask[0] & MAX_EVEN) | ((oddMask[0] | anyMask[0]) & MAX_ODD);
    }

    /* TODO: hashCode equals */

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "TagPattern " + pattern;
    }
}
