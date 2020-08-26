/*
 * DicomBrowser: org.nrg.dcm.edit.Deletion
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import java.util.Iterator;
import java.util.Map;

import org.dcm4che2.data.DicomElement;
import org.dcm4che2.data.DicomObject;
import org.dcm4che2.util.TagUtils;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class Deletion extends AbstractOperation {
    private final TagPattern pattern;
    public Integer row=0;
    public int difference=0;

    public Deletion(final TagPattern pattern) {
	super(DELETE);
	this.pattern = pattern;
	row=null;
    }
    
    public Deletion(final int tag) {
        this(new TagPattern(tag));
    }
    public Integer getRow() {
        return row;
    }
    public void setRow(Integer row) {
        this.row = row;
    }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#affects(int)
     */
    public boolean affects(final int tag) {
	return pattern.apply(tag);
    }
    
    public Action makeAction(final DicomObject o) throws AttributeException {
        return new Action() {
            int rowcounter = 0;
            int maxrow = 0;
            boolean isEdited = false;
            boolean isNotChanged = true;
            boolean wasEditedinFileMetaInfo = false;
            public void apply() throws ScriptEvaluationException {
                String tag = pattern.apply(o).toString();
                int tagofEdit = Integer.parseInt(tag.subSequence(1, tag.length() - 1).toString());
                this.maxrow = row+1;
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
                    for (Iterator<DicomElement> ei = o.datasetIterator(); ei.hasNext();) {
                        int currenttag=ei.next().tag();
                        DicomObject ob = getDicomTagValues(o.get(currenttag), o, currenttag, tagofEdit);
                        if (this.rowcounter >= this.maxrow && isNotChanged) {
                            ob.copyTo(o);
                            isNotChanged = false;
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
                                try {
                                    
                                    if (de.getDicomObject(i - 1)!=null) {
                                        this.setDifferenceItem(de, ob);
                                        de.removeDicomObject(i-1);
                                    }
                                } catch (UnsupportedOperationException e) {
                                    throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                            + TagUtils.toString(tagEdited));
                                }
                            }
                            DicomObject ItemOb = de.getDicomObject(i - 1);
                            for (final Iterator<DicomElement> ei = ItemOb.datasetIterator(); ei.hasNext();) {
                                Integer tag = ei.next().tag();
                                DicomElement ItemDe = ItemOb.get(tag);
                                if (ItemOb.get(tag).toString().contains(SEQUENCE)) {
                                    ItemOb = this.getDicomTagValues(ItemDe, ItemOb, tag, tagEdited);
                                } else {
                                    ItemOb = this.getDicomItemValues(ItemDe, ItemOb, tag, tagEdited);
                                }
                            }
                        }
                    } else {
                        rowcounter++;
                        if (rowcounter == maxrow) {
                                if (ob.get(tagEdited) != null&&ob.getParent().get(tagEdited)!=null) {
                                    for (final Iterator<DicomElement> ei = ob.getParent().datasetIterator(); ei.hasNext();) {
                                        Integer tag = ei.next().tag();
                                        DicomElement ItemDe = ob.getParent().get(tag);
                                        if(ItemDe.equals(de)&&ei.hasNext()&&!isEdited) {
                                            try {
                                                if (ob.contains(tagEdited)) {
                                                    ob.remove(tagEdited);
                                                    difference=1;
                                                }
                                            } catch (UnsupportedOperationException e) {
                                                throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                                        + TagUtils.toString(tagEdited));
                                            }
                                            isEdited = true;
                                            break;
                                        }
                                    }
                                }
                                else if(ob.get(tagEdited) != null) {
                                    try {
                                        if (ob.contains(tagEdited)) {
                                            ob.remove(tagEdited);
                                            difference=1;
                                            isEdited = true;
                                        }
                                    } catch (UnsupportedOperationException e) {
                                        throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                                + TagUtils.toString(tagEdited));
                                    }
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
                        try {
                            if (ob.contains(tagEdited)) {
                                    this.setDifferenceTag(de, ob);
                                    ob.remove(tagEdited);
                            }
                            
                        } catch (UnsupportedOperationException e) {
                            throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                    + TagUtils.toString(tagEdited));
                        }
                    }
                    if (de.hasItems()) {
                        for (int i = 1; i <= de.countItems(); i++) {
                            rowcounter++;
                            DicomObject ItemOb = de.getDicomObject(i - 1);
                            if (rowcounter == maxrow) {
                                try {
                                    if (de.getDicomObject(i - 1)!=null) {
                                        this.setDifferenceItem(de, ItemOb);
                                        de.removeDicomObject(i-1);
                                    }
                                } catch (UnsupportedOperationException e) {
                                    throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                            + TagUtils.toString(tagEdited));
                                }
                            }
                            for (final Iterator<DicomElement> ei = ItemOb.datasetIterator(); ei.hasNext();) {
                                Integer tag = ei.next().tag();
                                DicomElement ItemDe = ItemOb.get(tag);
                                if (ItemDe!=null&&ItemOb.get(tag).toString().contains(SEQUENCE)) {
                                    ItemOb = this.getDicomTagValues(ItemDe, ItemOb, tag, tagEdited);
                                } else {
                                    ItemOb = this.getDicomItemValues(ItemDe, ItemOb, tag, tagEdited);
                                    if (rowcounter == maxrow && isEdited == false) {
                                        try {
                                            if (ItemOb.contains(tagEdited)) {
                                                ItemOb.remove(tagEdited);
                                                difference=1;
                                            }
                                        } catch (UnsupportedOperationException e) {
                                            throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                                    + TagUtils.toString(tagEdited));
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (rowcounter == maxrow) {
                            try {
                                if (ob.contains(tagEdited)) {
                                    ob.remove(tagEdited);
                                    difference=1;
                                }
                            } catch (UnsupportedOperationException e) {
                                throw new ScriptEvaluationException("Unable to delete attribute with tag: "
                                        + TagUtils.toString(tagEdited));
                            }
                        }
                    }
                }
                return ob;
            }
            
            private DicomObject setDifferenceItem(DicomElement de, DicomObject ob)
                    throws ScriptEvaluationException {
                if (de != null) {
                    if (de.hasItems()) {
                        for (int i = 1; i <= de.countItems(); i++) {
                            difference++;
                            DicomObject ItemOb = de.getDicomObject(i - 1);
                            for (final Iterator<DicomElement> ei = ItemOb.datasetIterator(); ei.hasNext();) {
                                Integer tag = ei.next().tag();
                                DicomElement ItemDe = ItemOb.get(tag);
                                if (ItemOb.get(tag).toString().contains(SEQUENCE)) {
                                    ItemOb = this.setDifferenceTag(ItemDe, ItemOb);
                                } else {
                                    ItemOb = this.setDifferenceItem(ItemDe, ItemOb);
                                }
                            }
                        }
                    } else {
                        difference++;
                    }
                }
                return ob;
            }
            private DicomObject setDifferenceTag(DicomElement de, DicomObject ob)
                    throws ScriptEvaluationException {
                if (de != null) {
                    difference++;
                    if (de.hasItems()) {
                        for (int i = 1; i <= de.countItems(); i++) {
                            difference++;
                            DicomObject ItemOb = de.getDicomObject(i - 1);
                            for (final Iterator<DicomElement> ei = ItemOb.datasetIterator(); ei.hasNext();) {
                                Integer tag = ei.next().tag();
                                DicomElement ItemDe = ItemOb.get(tag);
                                if (ItemOb.get(tag).toString().contains(SEQUENCE)) {
                                    ItemOb = this.setDifferenceTag(ItemDe, ItemOb);
                                } else {
                                    ItemOb = this.setDifferenceItem(ItemDe, ItemOb);
                                }
                            }
                        }
                    } 
                }
                return ob;
            }

             public String toString() {
                return getName() + " " + pattern;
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

    public String apply(Map<Integer,String> vals) { return null; }

    /*
     * (non-Javadoc)
     * @see org.nrg.dcm.edit.Operation#getTopTag()
     */
    public int getTopTag() { return pattern.getTopTag(); }
    
    /*
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "Delete " + pattern;
    }
}
