/**
 * Copyright (c) 2009-2012 Washington University
 */
package org.nrg.dcm.edit;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Set;

import junit.framework.TestCase;

import org.dcm4che2.data.DicomObject;
import org.dcm4che2.data.Tag;
import org.dcm4che2.util.UIDUtils;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.nrg.dcm.DicomUtils;

import com.google.common.base.Function;
import com.google.common.collect.Sets;

/**
 * The test scripts here are based on the script language documentation at:
 * http://nrg.wustl.edu/projects/DICOM/AnonScript.jsp
 * since that's the closest thing to a spec that exists.
 * Note that this package uses MessageFormat instead of Formatter, so the
 * formatting string syntax has changed from the original DicomBrowser code.
 * 
 * @author Kevin A. Archie <karchie@wustl.edu>
 */
public class ScriptApplicatorTest {
    private static final File DATA_FOLDER  = new File("src/test/resources/dicom");
    private static final File TEST_DICOM_4 = new File(DATA_FOLDER, "1.MR.head_DHead.4.1.20061214.091206.156000.1632817982.dcm.gz");
    private static final File TEST_DICOM_5 = new File(DATA_FOLDER, "1.MR.head_DHead.5.1.20061214.091206.156000.0972418693.dcm.gz");
    private static final File TEST_DICOM_6 = new File(DATA_FOLDER, "1.MR.head_DHead.6.1.20061214.091206.156000.2130219399.dcm.gz");

    private static final String ORIG_INSITUTION = "Hospital";
    private static final String NEW_INSTITUTION = "My Test Institution";

    private static final String ACQUISITION_DATE = "19530827111300.0";

    private static final String S_ASSIGN = "(0008,0080) := \"" + NEW_INSTITUTION + "\"\n";
    private static final String S_INSERT = "(0008,002A) := \"" + ACQUISITION_DATE + "\"\n";
    private static final String S_DELETE = "- (0010,0020)\n";

    private static final String S_COND_EQ = "(0020,0011) = \"5\" : (0008,103E) := \"Series Five\"\n"
        + "lowercase[(0020,0011)] = \"6\" : (0008,103E) := \"Series Six\"\n"
        + "(0020,0011) = \"4\" : - (0008,103E)\n";
    private static final int[] S_COND_EQ_TAG_INTS = { 0x00200011, 0x0008103e };
    private static final Set<Integer> S_COND_EQ_TAGS = Sets.newTreeSet();
    static {
        for (int i = 0; i < S_COND_EQ_TAG_INTS.length; i++) {
            S_COND_EQ_TAGS.add(Integer.valueOf(S_COND_EQ_TAG_INTS[i]));
        }
    }

    private static final String S_COND_RE = "(0020,0011) ~ \"[45]\" : (0008,103e) := \"Four or five: {0}\" (0020,0011)\n"
        + "(0020,0011) ~ \"[6-9]\" : (0008,103e) := \"Six through nine: {0}\" (0020,0011)\n";

    private static final String S_PRECEDENCE = "(0020,0011) = \"4\" : (0008,103e) := \"Series Four\"\n"
        + "(0008,103e) := \"Some other series\"\n";

    private static final String S_MULTILINE = "(0008,103e) :=\\\n\"foo\"\n";

    private static final String S_COMMENT = "// (0008,103e) := \"foo\"\n(0008,103e) := \"bar\"\n";

    private static final String S_USE_VARIABLE = "(0008,103e) := studyDescription\n";

    private static final String S_USE_SUBSTR = "(0010,0020) := \"{0}_{1}\" (0010,0020), substring[(0008,0020),2,8]\n";

    private static final String S_NEW_UID = "(0020,000E) := new UID";

    private static final String S_INIT_VAR = "studyDescription := \"var init\"\n(0008,103e) := studyDescription\n";

    private static final String S_USE_FORMAT = "(0008,103e) := format[\"{0}_{1}\", (0008,103e), \"extended\"]\n";

    private static final String S_USE_REPLACE = "(0008,103e) := replace[(0008,103e), \"_\", \":\"]\n";

    private static final String S_USE_HASHUID = "(0020,000d) := hashUID[(0020,000d)]\n";

    private static final String S_DESCRIPTION = "describe foo \"Description\"\nbar := foo\n";

    private static final String S_EXPORT_FIELD = "export foo \"baz:/my/export/path\"\nbar := foo\n";

    private static final String S_HIDDEN = "foo := \"bar\"\ndescribe foo hidden\n";

    private ByteArrayInputStream bytes(final String s) {
        return new ByteArrayInputStream(s.getBytes());
    }

    /**
     * Test method for {@link org.nrg.dcm.edit.ScriptApplicator#ScriptApplicator(java.io.InputStream)}.
     * @throws Exception When something goes wrong.
     */
    @Test
    public void testScriptApplicator() throws Exception {
        final ByteArrayInputStream bais1 = bytes(S_ASSIGN);
        new ScriptApplicator(bais1);
    }

    /**
     * Test method for {@link org.nrg.dcm.edit.ScriptApplicator#apply(java.io.File)}.
     */
    @Test
    @Ignore
    public void testApplyFile() throws Exception {
        final Function<File,DicomObject> loader = new Function<File,DicomObject>() {
            public DicomObject apply(final File f) {
                try {
                    return DicomUtils.read(f);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        final DicomObject do4 = loader.apply(TEST_DICOM_4);
        //	final DicomObject do5 = (DicomObject)loader.apply(TEST_DICOM_5);
        final DicomObject do6 = loader.apply(TEST_DICOM_6);
        Assert.assertNotNull(do6);

        final ScriptApplicator s_assign = new ScriptApplicator(bytes(S_ASSIGN));
        final DicomObject do6_assign = s_assign.apply(TEST_DICOM_6);

        Assert.assertEquals(ORIG_INSITUTION, do6.getString(Tag.InstitutionName));
        Assert.assertEquals(NEW_INSTITUTION, do6_assign.getString(Tag.InstitutionName));

        final ScriptApplicator s_insert = new ScriptApplicator(bytes(S_INSERT));
        final DicomObject do6_insert = s_insert.apply(TEST_DICOM_6);

        Assert.assertNull(do6.getString(Tag.AcquisitionDateTime));
        Assert.assertEquals(ACQUISITION_DATE, do6_insert.getString(Tag.AcquisitionDateTime));

        final ScriptApplicator s_delete = new ScriptApplicator(bytes(S_DELETE));
        final DicomObject do1_delete = s_delete.apply(TEST_DICOM_6);

        Assert.assertTrue(do6.contains(0x00100020));
        Assert.assertTrue(do6_assign.contains(0x00100020));
        Assert.assertFalse(do1_delete.contains(0x00100020));

        final ScriptApplicator s_cond_eq = new ScriptApplicator(bytes(S_COND_EQ));
        final DicomObject do4_cond_eq = s_cond_eq.apply(TEST_DICOM_4);
        final DicomObject do5_cond_eq = s_cond_eq.apply(TEST_DICOM_5);
        final DicomObject do6_cond_eq = s_cond_eq.apply(TEST_DICOM_6);

        Assert.assertTrue(do4.contains(Tag.SeriesDescription));
        Assert.assertFalse(do4_cond_eq.contains(Tag.SeriesDescription));
        Assert.assertEquals("Series Five", do5_cond_eq.getString(Tag.SeriesDescription));
        Assert.assertEquals("Series Six", do6_cond_eq.getString(Tag.SeriesDescription));

        final ScriptApplicator s_cond_re = new ScriptApplicator(bytes(S_COND_RE));
        final DicomObject do4_cond_re = s_cond_re.apply(TEST_DICOM_4);
        final DicomObject do5_cond_re = s_cond_re.apply(TEST_DICOM_5);
        final DicomObject do6_cond_re = s_cond_re.apply(TEST_DICOM_6);

        Assert.assertEquals("Four or five: 4", do4_cond_re.getString(Tag.SeriesDescription));
        Assert.assertEquals("Four or five: 5", do5_cond_re.getString(Tag.SeriesDescription));
        Assert.assertEquals("Six through nine: 6", do6_cond_re.getString(Tag.SeriesDescription));

        final ScriptApplicator s_precedence = new ScriptApplicator(bytes(S_PRECEDENCE));
        final DicomObject do4_prec = s_precedence.apply(TEST_DICOM_4);
        final DicomObject do6_prec = s_precedence.apply(TEST_DICOM_6);

        Assert.assertEquals("Series Four", do4_prec.getString(Tag.SeriesDescription));
        Assert.assertEquals("Some other series", do6_prec.getString(Tag.SeriesDescription));

        final ScriptApplicator s_multiline = new ScriptApplicator(bytes(S_MULTILINE));
        final DicomObject do4_multiline = s_multiline.apply(TEST_DICOM_4);
        Assert.assertEquals("foo", do4_multiline.getString(Tag.SeriesDescription));

        final ScriptApplicator s_comment = new ScriptApplicator(bytes(S_COMMENT));
        final DicomObject do4_comment = s_comment.apply(TEST_DICOM_4);
        Assert.assertEquals("bar", do4_comment.getString(Tag.SeriesDescription));

        final ScriptApplicator s_use_variable = new ScriptApplicator(bytes(S_USE_VARIABLE));
        final Variable studyDescVar = s_use_variable.getVariable("studyDescription");
        studyDescVar.setValue("my study");
        final DicomObject do5_use_variable = s_use_variable.apply(TEST_DICOM_5);
        Assert.assertEquals("my study", do5_use_variable.getString(Tag.SeriesDescription));

        final ScriptApplicator s_use_substr = new ScriptApplicator(bytes(S_USE_SUBSTR));
        final DicomObject do4_use_substr = s_use_substr.apply(TEST_DICOM_4);
        Assert.assertEquals(do4.getString(Tag.PatientID) + "_" + do4.getString(Tag.StudyDate).substring(2, 8),
                            do4_use_substr.getString(Tag.PatientID));


        final ScriptApplicator s_new_uid = new ScriptApplicator(bytes(S_NEW_UID));
        final DicomObject do4_new_uid = s_new_uid.apply(TEST_DICOM_4);
        Assert.assertEquals(do4.getString(Tag.StudyInstanceUID), do4_new_uid.getString(Tag.StudyInstanceUID));
        Assert.assertFalse(do4.getString(Tag.SeriesInstanceUID).equals(do4_new_uid.getString(Tag.SeriesInstanceUID)));

        final ScriptApplicator s_init_var = new ScriptApplicator(bytes(S_INIT_VAR));
        final DicomObject do6_init_var = s_init_var.apply(TEST_DICOM_6);
        Assert.assertEquals("var init", do6_init_var.getString(Tag.SeriesDescription));

        final ScriptApplicator s_use_format = new ScriptApplicator(bytes(S_USE_FORMAT));
        final DicomObject do4_use_format = s_use_format.apply(TEST_DICOM_4);
        Assert.assertEquals("t1_mpr_1mm_p2_pos50_extended", do4_use_format.getString(Tag.SeriesDescription));

        final ScriptApplicator s_use_replace = new ScriptApplicator(bytes(S_USE_REPLACE));
        final DicomObject do4_use_replace = s_use_replace.apply(TEST_DICOM_4);
        Assert.assertEquals("t1:mpr:1mm:p2:pos50", do4_use_replace.getString(Tag.SeriesDescription));

        final ScriptApplicator s_use_hashUID = new ScriptApplicator(bytes(S_USE_HASHUID));
        final DicomObject do4_use_hashUID = s_use_hashUID.apply(TEST_DICOM_4);
        Assert.assertTrue(UIDUtils.isValidUID(do4_use_hashUID.getString(Tag.StudyInstanceUID)));
        Assert.assertFalse(do4.getString(Tag.StudyInstanceUID).equals(do4_use_hashUID.getString(Tag.StudyInstanceUID)));
    }

    @Test
    public void testGetSortedVariables() throws Exception {
        final String script = "a := \"foo\"\nb := format[\"{}_{}\", a, c]\nc := \"baz\"\n";
        final ScriptApplicator applicator = new ScriptApplicator(bytes(script));
        Assert.assertEquals(3, applicator.getSortedVariables().size());
        Assert.assertEquals("b", ((Variable) applicator.getSortedVariables().get(2)).getName());
        Assert.assertEquals(2, applicator.getSortedVariables(new String[]{"b"}).size());
        Assert.assertEquals(1, applicator.getSortedVariables(Arrays.asList(new String[]{"a", "b"})).size());
        Assert.assertEquals("c", ((Variable) applicator.getSortedVariables(Arrays.asList(new String[]{"a", "b"})).get(0)).getName());
    }

    @Test
    public void testDescription() throws Exception {
        final ScriptApplicator applicator = new ScriptApplicator(bytes(S_DESCRIPTION));
        final Variable foo = applicator.getVariable("foo");
        Assert.assertEquals("Description", foo.getDescription());
        final Variable bar = applicator.getVariable("bar");
        Assert.assertNull(bar.getDescription());
    }

    @Test
    public void testExportField() throws Exception {
        final ScriptApplicator applicator = new ScriptApplicator(bytes(S_EXPORT_FIELD));
        final Variable foo = applicator.getVariable("foo");
        Assert.assertEquals("baz:/my/export/path", foo.getExportField());
        final Variable bar = applicator.getVariable("bar");
        Assert.assertNull(bar.getExportField());
    }

    @Test
    public void testHidden() throws Exception {
        final ScriptApplicator applicator = new ScriptApplicator(bytes(S_HIDDEN));
        final Variable foo = applicator.getVariable("foo");
        Assert.assertTrue(foo.isHidden());
        final ScriptApplicator a2 = new ScriptApplicator(bytes(S_DESCRIPTION));
        final Variable f2 = a2.getVariable("foo");
        Assert.assertFalse(f2.isHidden());
    }
}
