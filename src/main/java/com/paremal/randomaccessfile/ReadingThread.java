package com.paremal.randomaccessfile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.RandomAccessFile;

public class ReadingThread implements Runnable  {
	RandomAccessFile reader;
	StringBuilder str = new StringBuilder();
	String tmpStr = "";
	String[] data;
	long start;
	long end;
	String name;
	int index;
	int lineCount=1;

	long length= end-start;
	

	@Override
	public void run() {
		// TODO Auto-generated method stub

		System.out.println(this.name + "starting :"+ start+"-end:"+end);


		try {
			while((tmpStr = reader.readLine())!=null) {

				str.append( tmpStr);
				lineCount++;
				start=start+str.length()+2 ;
				str.append("\n");
				if(start>=end) 	break;

				
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		data[index]=str.toString();
		System.out.println(this.name + "completed");
		try {
			//writer.close();
			reader.close();;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}


	public ReadingThread(RandomAccessFile reader, String[] data, long start, long end, String str, int index) {
		super();
		this.reader = reader;
		//this.writer = writer;
		this.start = start;
		this.end = end;
		this.name= str;
		this.data = data;
		this.index = index;
	}
	


	

}
