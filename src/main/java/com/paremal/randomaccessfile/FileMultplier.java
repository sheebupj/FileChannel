package com.paremal.randomaccessfile;

import java.io.File;

public class FileMultplier {
	File file;
	int no;
	String filename;

	public FileMultplier(File file, int no,String filename) {
		super();
		this.file = file;
		this.no = no;
		this.filename = filename;
	}

	void multiply() {
		File[] files = new File[no];
		for (int i = 0; i < no; i++) {
			files[i] = file;

		}
		FileUtility.mergeFiles(files, new File(filename));
	}
	public static void main(String[] args) {
		long t= System.nanoTime();
		FileMultplier fileMultplier= new FileMultplier(new File("inputMillion.txt"), 1000,"inputBillion.txt");
		fileMultplier.multiply();
		System.out.println(System.nanoTime()-t);
	}

}
