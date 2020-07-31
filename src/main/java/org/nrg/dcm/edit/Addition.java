package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;

import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.VR;
import org.dcm4che2.util.TagUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Objects;
import com.google.common.collect.Sets;


/**
 * @author Elias Brandtner
 */
//Handles new Row Additions
public class Addition extends AbstractOperation {
    private final Logger logger = LoggerFactory.getLogger(Assignment.class);
    private final TagPattern pattern;
    private final Value value;
    public Integer row;
    public Integer difference=0;

    public Addition(final TagPattern tagpat, final Value value) {
        super("Addition");
        this.pattern = tagpat;
        this.value = value;
        row=null;
    }
    
    public Integer getRow() {
        return row;
    }

    public void setRow(Integer row) {
        this.row = row;
    }

    public Addition(final int tag, final Value value) {
        this(new TagPattern(tag), value);
    }

    public Addition(final Integer tag, final Value value) {
        this(tag.intValue(), value);
    }

    public Addition(final int tag, final String svalue) {
        this(tag, new ConstantValue(svalue));
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#affects(int)
     */
    public boolean affects(final int tag) {
        return pattern.apply(tag);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getTopTag()
     */
    public int getTopTag() {
        final SortedSet<Integer> tags = Sets.newTreeSet(value.getTags());
        tags.add(pattern.getTopTag());
        return tags.last();
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object o) {
        if (o instanceof Assignment) {
            final Addition oa = (Addition)o;
            return pattern.equals(oa.pattern) && value.equals(oa.value);
        } else {
            return false;
        }
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode() {
        return Objects.hashCode(pattern, value);
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#makeAction(org.dcm4che2.data.DicomObject)
     */
    public Action makeAction(final DicomObject o) throws ScriptEvaluationException {
        final String v = value.on(o);
        return new Action() {
            public void apply() throws ScriptEvaluationException {
                difference = 1;
                String tag = pattern.apply(o).toString();
                int tagofEdit = Integer.parseInt(tag.subSequence(1, tag.length() - 1).toString());
                VR vr = o.vrOf(tagofEdit);
                if (VR.UN.equals(vr)) {
                    logger.debug("VR for {} is UN; writing as LO instead", TagUtils.toString(tagofEdit));
                    vr = VR.LO;
                }
                try {
                    o.putString(new int[] { tagofEdit }, vr, v);
                } catch (UnsupportedOperationException e) {
                    throw new ScriptEvaluationException("Unable to set attribute " + TagUtils.toString(tagofEdit)
                            + " (VR " + vr + ") to \"" + v + "\"", e);
                }

            }
            
            public String toString() {
                return MessageFormat.format("{0}: {1} := {2}",
                        new Object[]{getName(), pattern, v});
            }

            public Integer getRow() {
                return row;
            }

            public void setRow(int newRow) {
                row=newRow;
            }

            public Integer getDifference() {
                // TODO Auto-generated method stub
                return difference;
            }
        };
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#apply(java.util.Map)
     */
    public String apply(final Map<Integer,String> vals) throws ScriptEvaluationException {
        return value.on(vals);
    }

    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        final StringBuffer sb = new StringBuffer(getName());
        sb.append(" ");
        sb.append(pattern);
        String v;
        try {
            v = value.on(new HashMap<Integer,String>());
        } catch (ScriptEvaluationException e) {
            v = value.toString();
        }
        sb.append(" := ").append(v);
        return sb.toString();
    }
}
