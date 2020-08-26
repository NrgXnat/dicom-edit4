/*
 * DicomBrowser: org.nrg.dcm.edit.DicomUtilsTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2005-2020, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */
package org.nrg.dcm.edit;

import org.dcm4che2.data.*;
import org.junit.Assert;
import org.junit.Test;

import java.util.Calendar;

/**
 * @author Kevin A. Archie <karchie@wustl.edu>
 *
 */
public class DicomUtilsTest {
	/**
	 * Test method for {@link org.nrg.dcm.edit.DicomUtils#getString(org.dcm4che2.data.DicomObject, int)}.
	 */
	@Test
	public void testGetString() throws Exception {
		final DicomObject d = new BasicDicomObject();
		Assert.assertNull(DicomUtils.getString(d, Tag.ImageType));
		
		d.putStrings(Tag.ImageType, VR.CS, new String[]{"A", "B", "C"});
		Assert.assertEquals("A\\B\\C", DicomUtils.getString(d, Tag.ImageType));
		
		d.putSequence(Tag.InstitutionCodeSequence);
		try {
			DicomUtils.getString(d, Tag.InstitutionCodeSequence);
			Assert.fail("Missed expected AttributeVRMismatchException for element type SQ");
		} catch (AttributeVRMismatchException ok) {}
		
		d.putBytes(0x00170001, VR.UN, "foo".getBytes());
		Assert.assertEquals("foo", DicomUtils.getString(d, 0x00170001));
		
		d.putInts(0x00170002, VR.AT, new int[]{0x01, 0x10, 0x1f, 0xff});
		Assert.assertEquals("1\\16\\31\\255", DicomUtils.getString(d, 0x00170002));
		
		d.putBytes(0x00170003, VR.OB, new byte[]{(byte)0x0d, (byte)0xe1, (byte)0xfe, (byte)0x1f});
		Assert.assertEquals("0D\\E1\\FE\\1F", DicomUtils.getString(d, 0x00170003));
	}

	/**
	 * Test method for {@link org.nrg.dcm.edit.DicomUtils#isValidUID(java.lang.CharSequence)}.
	 */
	@Test
	public void testIsValidUID() {
		Assert.assertFalse(DicomUtils.isValidUID(null));
		Assert.assertFalse(DicomUtils.isValidUID(""));
		Assert.assertFalse(DicomUtils.isValidUID("a"));
		Assert.assertTrue(DicomUtils.isValidUID("0"));
		Assert.assertTrue(DicomUtils.isValidUID("1"));
		Assert.assertFalse(DicomUtils.isValidUID("01"));
		Assert.assertTrue(DicomUtils.isValidUID("10"));
		Assert.assertTrue(DicomUtils.isValidUID("0.1"));
		Assert.assertTrue(DicomUtils.isValidUID("0.12"));
		Assert.assertFalse(DicomUtils.isValidUID("0.x2"));
		Assert.assertTrue(DicomUtils.isValidUID("0.1234567890"));
		Assert.assertTrue(DicomUtils.isValidUID("0.1.2.3.4.5.6.7.8.9.10"));
		Assert.assertTrue(DicomUtils.isValidUID("0.1234567890.1234567890.1234567890.1234567890.1234567890.1234567"));
		Assert.assertFalse(DicomUtils.isValidUID("0.1234567890.1234567890.1234567890.1234567890.1234567890.12345678")); // too long
	}

	/**
	 * Test method for {@link org.nrg.dcm.edit.DicomUtils#getTransferSyntaxUID(org.dcm4che2.data.DicomObject)}.
	 */
	@Test
	public void testGetTransferSyntaxUID() {
		final DicomObject o1 = new BasicDicomObject();
		o1.putString(Tag.TransferSyntaxUID, VR.UI, UID.ExplicitVRBigEndian);
		Assert.assertEquals(UID.ExplicitVRBigEndian, DicomUtils.getTransferSyntaxUID(o1));
		
		final DicomObject o2 = new BasicDicomObject();
		Assert.assertEquals(UID.ImplicitVRLittleEndian, DicomUtils.getTransferSyntaxUID(o2));
	}

	/*
	 * TODO: tests for all the read methods
	 */
	
	/**
	 * Test method for {@link org.nrg.dcm.edit.DicomUtils#getDateTime(org.dcm4che2.data.DicomObject, int, int)}.
	 */
	@Test
	public void testGetDateTime() {
		final Calendar calendar = Calendar.getInstance();
		calendar.set(Calendar.MILLISECOND, 0);

		final DicomObject o = new BasicDicomObject();
		
		o.putString(Tag.StudyDate, VR.DA, "20110121");
		calendar.set(2011, Calendar.JANUARY, 21, 0, 0, 0);
		Assert.assertEquals(calendar.getTime(), DicomUtils.getDateTime(o, Tag.StudyDate, Tag.StudyTime));
		
		o.putString(Tag.StudyTime, VR.TM, "151415");
		calendar.set(2011, Calendar.JANUARY, 21, 15, 14, 15);
		Assert.assertEquals(calendar.getTime(), DicomUtils.getDateTime(o, Tag.StudyDate, Tag.StudyTime));
		
		calendar.set(Calendar.MILLISECOND, 927);
		o.putString(Tag.StudyTime, VR.TM, "151415.927");
		Assert.assertEquals(calendar.getTime(), DicomUtils.getDateTime(o, Tag.StudyDate, Tag.StudyTime));
		
		o.remove(Tag.StudyDate);
		calendar.set(1970, Calendar.JANUARY, 1);
		Assert.assertEquals(calendar.getTime(), DicomUtils.getDateTime(o, Tag.StudyDate, Tag.StudyTime));
	}
}
