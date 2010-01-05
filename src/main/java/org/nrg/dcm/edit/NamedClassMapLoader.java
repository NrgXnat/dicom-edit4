/**
 * Copyright (c) 2010 Washington University
 */
package org.nrg.dcm.edit;

import java.io.File;
import java.io.FilenameFilter;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.Map;
import java.util.TreeMap;

import org.apache.log4j.Logger;

/**
 * @author Kevin A. Archie <karchie@npg.wustl.edu>
 *
 */
final class NamedClassMapLoader {
	private static final String CLASS_SUFFIX = ".class";
	
	private static String removeSuffix(final String s, final String suffix) {
		return s.substring(0, s.length() - suffix.length());
	}
	
	static Map load(final String pkg, final boolean loadInstances) {
		final Logger logger = Logger.getLogger(NamedClassMapLoader.class);
		
		final StringBuffer path = new StringBuffer(pkg);
		if ('/' != path.charAt(0)) {
			path.insert(0, '/');
		}
		for (int i = 0; i < path.length(); i++) {
			if ('.' == path.charAt(i)) {
				path.setCharAt(i, '/');
			}
		}
		final URL url = NamedClassMapLoader.class.getResource(path.toString());
		final File dir = new File(url.getFile());
		final String[] classes = dir.list(new FilenameFilter() {		
			public boolean accept(File dir, String name) {
				return name.endsWith(CLASS_SUFFIX) && !name.contains("$");
			}
		});
		final Map functions = new TreeMap();
		for (int i = 0; i < classes.length; i++) {
			final String name = removeSuffix(pkg + "." + classes[i], CLASS_SUFFIX);
			try {
				logger.trace("loading plugin " + name);
				final Class clazz = Class.forName(name);
				final Field nameField = clazz.getField("name");
				final String fname = (String)nameField.get(null);
				functions.put(fname, loadInstances ? clazz.newInstance() : clazz);
			} catch (InstantiationException e) {
				throw new RuntimeException(e);
			} catch (SecurityException e) {
				throw new RuntimeException(e);
			} catch (IllegalArgumentException e) {
				throw new RuntimeException(e);
			} catch (ClassNotFoundException e) {
				throw new RuntimeException(e);
			} catch (NoSuchFieldException e) {
				throw new RuntimeException(e);
			} catch (IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
		return functions;
	}
}
