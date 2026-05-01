package com.paremal.randomaccessfile;

import java.io.File;

public interface FileMergeUtility {

	void mergeFiles(File[] files, File mergedFile);

	void mergeFiles1(String[] files, File mergedFile);

}