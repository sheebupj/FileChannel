package com.paremal;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.RandomAccessFile;

public class ReadingThread implements Runnable  {
	BufferedReader reader;
	BufferedWriter writer;
	String str;
	long start;
	long end;
	String name;

	long length= end-start;
	

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println(this.name + "starting :"+ start+"-end:"+end);
		int i=0;
		boolean t=false;
		try {
			while((str = reader.readLine())!=null){
				i++;
				//str = reader.readLine();
				writer.write(str);
				start=start+str.length() +2;
				writer.write('\n');
				if(start>=end){ break;}
				
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(this.name + "completed");
		try {
			writer.close();
			reader.close();;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}


	public ReadingThread(BufferedReader reader, BufferedWriter writer, long start, long end, String str) {
		super();
		this.reader = reader;
		this.writer = writer;
		this.start = start;
		this.end = end;
		this.name= str;
	}
	


	

}
