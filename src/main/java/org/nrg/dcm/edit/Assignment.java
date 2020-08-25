/**
 * Copyright (c) 2006-2011 Washington University
 */
package org.nrg.dcm.edit;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;

import org.apache.commons.lang3.ObjectUtils;
import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.VR;
import org.dcm4che2.util.TagUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Objects;
import com.google.common.collect.Sets;


/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class Assignment extends AbstractOperation {
    private final Logger logger = LoggerFactory.getLogger(Assignment.class);
    private final TagPattern pattern;
    private final Value value;
    public Integer row;
    public Integer difference=0;

    public Assignment(final TagPattern tagpat, final Value value) {
        super("Assign");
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

    public Assignment(final int tag, final Value value) {
        this(new TagPattern(tag), value);
    }

    public Assignment(final Integer tag, final Value value) {
        this(tag.intValue(), value);
    }

    public Assignment(final int tag, final String svalue) {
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
            final Assignment oa = (Assignment)o;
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
            int rowcounter=0;
            int maxrow=0;
            boolean isEdited = false;
            boolean wasEditedinFileMetaInfo = false;
            public void apply() throws ScriptEvaluationException {
                if (row != null) {
                    maxrow = row;
                }
                String tag =pattern.apply(o).toString();
                int tagofEdit=Integer.parseInt(tag.subSequence(1, tag.length()-1).toString());
                for(Iterator<DicomElement> ei = o.fileMetaInfoIterator(); ei.hasNext();){
                    int currenttag=ei.next().tag();
                    DicomObject ob = getDicomTagValues(o.get(currenttag), o, currenttag, tagofEdit);
                    if (this.rowcounter >= this.maxrow) {
                        ob.copyTo(o);
                        wasEditedinFileMetaInfo = true;
                        break;
                    }
                }
                if(!wasEditedinFileMetaInfo) {
                    for(Iterator<DicomElement> ei = o.datasetIterator(); ei.hasNext();){
                        int currenttag=ei.next().tag();
                        DicomObject ob = getDicomTagValues(o.get(currenttag), o, currenttag, tagofEdit);
                        if (this.rowcounter >= this.maxrow) {
                            ob.copyTo(o);
                            break;
                        }
                    }  
                } 
            }
            private DicomObject getDicomItemValues(DicomElement de, DicomObject ob, int ItemTag, int tagEdited)
                    throws ScriptEvaluationException {
                if (de != null) {
                    if (de.hasItems()) {
                        for (int i = 1; i <= de.countItems(); i++) {
                            rowcounter++;
                            if (rowcounter == maxrow) {
                                VR vr = ob.vrOf(tagEdited);
                                if (VR.UN.equals(vr)) {
                                    logger.debug("VR for {} is UN; writing as LO instead",
                                            TagUtils.toString(tagEdited));
                                    vr = VR.LO;
                                }
                                try {
                                    if (ob.get(tagEdited) != null) {
                                        ob.putString(new int[] { tagEdited }, vr, v);
                                    }
                                } catch (UnsupportedOperationException e) {
                                    throw new ScriptEvaluationException("Unable to set attribute "
                                            + TagUtils.toString(tagEdited) + " (VR " + vr + ") to \"" + v + "\"",
                                            e);
                                }
                            }
                            DicomObject ItemOb = de.getDicomObject(i - 1);
                            for (final Iterator<DicomElement> ei = ItemOb.datasetIterator(); ei.hasNext();) {
                                Integer tag = ei.next().tag();
                                DicomElement ItemDe = ItemOb.get(tag);
                                if (ItemOb.get(tag).toString().contains("SQ")) {
                                    ItemOb = this.getDicomTagValues(ItemDe, ItemOb, tag, tagEdited);
                                } else {
                                    ItemOb = this.getDicomItemValues(ItemDe, ItemOb, tag, tagEdited);
                                }
                            }
                        }
                    } else {
                        rowcounter++;
                        if (rowcounter == maxrow) {
                            VR vr = ob.vrOf(tagEdited);
                            if (VR.UN.equals(vr)) {
                                logger.debug("VR for {} is UN; writing as LO instead", TagUtils.toString(tagEdited));
                                vr = VR.LO;
                            }
                            try {
                                isEdited = false;
                                if (ob.get(tagEdited) != null&&ob.getParent().get(tagEdited)!=null) {
                                    for (final Iterator<DicomElement> ei = ob.getParent().datasetIterator(); ei.hasNext();) {
                                        Integer tag = ei.next().tag();
                                        DicomElement ItemDe = ob.getParent().get(tag);
                                        if(ItemDe.equals(de)&&ei.hasNext()&&!isEdited) {
                                            ob.putString(new int[] { tagEdited }, vr, v);
                                            isEdited = true;
                                            break;
                                        }
                                    }
                                }
                                else if(ob.get(tagEdited) != null) {
                                    ob.putString(new int[] { tagEdited }, vr, v);
                                }
                            } catch (UnsupportedOperationException e) {
                                throw new ScriptEvaluationException("Unable to set attribute "
                                        + TagUtils.toString(tagEdited) + " (VR " + vr + ") to \"" + v + "\"", e);
                            }
                        }
                    }
                }
                return ob;
            }
            private DicomObject getDicomTagValues(DicomElement de, DicomObject ob, int tagDicomOb, int tagEdited)
                    throws ScriptEvaluationException {
                if (de != null) {
                    rowcounter++;
                    if (rowcounter == maxrow) {
                        VR vr = ob.vrOf(tagEdited);
                        if (VR.UN.equals(vr)) {
                            logger.debug("VR for {} is UN; writing as LO instead", TagUtils.toString(tagEdited));
                            vr = VR.LO;
                        }
                        try {
                            if (ob.get(tagEdited) != null) {
                                ob.putString(new int[] { tagEdited }, vr, v);
                            }
                        } catch (UnsupportedOperationException e) {
                            throw new ScriptEvaluationException("Unable to set attribute "
                                    + TagUtils.toString(tagEdited) + " (VR " + vr + ") to \"" + v + "\"", e);
                        }
                    }
                    if (de.hasItems()) {
                        for (int i = 1; i <= de.countItems(); i++) {
                            rowcounter++;
                            DicomObject ItemOb = de.getDicomObject(i - 1);
                            if (rowcounter == maxrow) {
                                VR vr = ItemOb.vrOf(tagEdited);
                                if (VR.UN.equals(vr)) {
                                    logger.debug("VR for {} is UN; writing as LO instead",
                                            TagUtils.toString(tagEdited));
                                    vr = VR.LO;
                                }
                                try {
                                    if (ItemOb.get(tagEdited) != null) {
                                        ItemOb.putString(new int[] { tagEdited }, vr, v);
                                    }
                                } catch (UnsupportedOperationException e) {
                                    throw new ScriptEvaluationException("Unable to set attribute "
                                            + TagUtils.toString(tagEdited) + " (VR " + vr + ") to \"" + v + "\"",
                                            e);
                                }
                            }
                            for (final Iterator<DicomElement> ei = ItemOb.datasetIterator(); ei.hasNext();) {
                                Integer tag = ei.next().tag();
                                DicomElement ItemDe = ItemOb.get(tag);
                                if (ItemOb.get(tag).toString().contains("SQ")) {
                                    ItemOb = this.getDicomTagValues(ItemDe, ItemOb, tag, tagEdited);
                                } else {
                                    ItemOb = this.getDicomItemValues(ItemDe, ItemOb, tag, tagEdited);
                                    if (rowcounter == maxrow && isEdited == false) {
                                        VR vr = ob.vrOf(tagEdited);
                                        if (VR.UN.equals(vr)) {
                                            logger.debug("VR for {} is UN; writing as LO instead",
                                                    TagUtils.toString(tagEdited));
                                            vr = VR.LO;
                                        }
                                        try {
                                            if (ob.get(tagEdited) != null) {
                                                ob.putString(new int[] { tagEdited }, vr, v);
                                            }
                                            else {
                                                //The edit was made in the DicomObject two levels lower and we know it should be next:
                                                rowcounter--;
                                            }
                                        } catch (UnsupportedOperationException e) {
                                            throw new ScriptEvaluationException(
                                                    "Unable to set attribute " + TagUtils.toString(tagEdited) + " (VR "
                                                            + vr + ") to \"" + v + "\"",
                                                    e);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (rowcounter == maxrow) {
                            VR vr = ob.vrOf(tagEdited);
                            if (VR.UN.equals(vr)) {
                                logger.debug("VR for {} is UN; writing as LO instead", TagUtils.toString(tagEdited));
                                vr = VR.LO;
                            }
                            try {
                                if (ob.get(tagEdited) != null) {
                                    ob.putString(new int[] { tagEdited }, vr, v);
                                }
                            } catch (UnsupportedOperationException e) {
                                throw new ScriptEvaluationException("Unable to set attribute "
                                        + TagUtils.toString(tagEdited) + " (VR " + vr + ") to \"" + v + "\"", e);
                            }
                        }
                    }
                }
                return ob;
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
