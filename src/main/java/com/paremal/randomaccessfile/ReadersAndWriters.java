package com.paremal.randomaccessfile;

import java.io.*;

public interface ReadersAndWriters {

	File[] getFiles();

	void setFiles(File[] files);

	RandomAccessFile[] getWriters();

	RandomAccessFile[] getReaders();

	long[][] getFileDivisionNumbers();

	void getFilePartPositionsAndCreateReaderAndWriter() throws IOException;

	void closeStreams();

	public String[] getData();

	public void setData(String[] data) ;


}