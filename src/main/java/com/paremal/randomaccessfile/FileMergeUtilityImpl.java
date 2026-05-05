
package com.paremal.randomaccessfile;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;

public class FileMergeUtilityImpl implements FileMergeUtility {


    //merge files to mergeFile
    private long position = 0;

    /* (non-Javadoc)
     * @see com.paremal.sheebu.spring.FileMergeUtility#mergeFiles(java.io.File[], java.io.File)
     */
    @Override
    public void mergeFiles(File[] files, File mergedFile) {

        FileWriter fstream = null;
        BufferedWriter out = null;
        try {
            fstream = new FileWriter(mergedFile, true);
            out = new BufferedWriter(fstream);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        long t = System.nanoTime();
        for (File f : files) {
            //	LOG.info("merging: " + f.getName());
            FileInputStream fis;
            try {
                fis = new FileInputStream(f);
                BufferedReader in = new BufferedReader(new InputStreamReader(fis));

                String aLine;
                while ((aLine = in.readLine()) != null) {
                    out.write(aLine);
                    out.newLine();
                }

                in.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            //IOUtils.closeSilently(out);
        }

        try {
            out.close();
        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    /* (non-Javadoc)
     * @see com.paremal.sheebu.spring.FileMergeUtility#mergeFiles1(java.io.File[], java.io.File)
     */
    @Override
    public void mergeFiles1(String[] files, File mergedFile) {

        RandomAccessFile writer = null;
        RandomAccessFile out = null;
        FileChannel writeChannel = null;
        try {
            System.out.println("merging: " + mergedFile.getName());
            out = new RandomAccessFile(mergedFile, "rws");
            writeChannel = out.getChannel();
            //	 out = new BufferedWriter(writer);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        long t = System.nanoTime();
        for (String f : files) {

            ByteBuffer fis;
            try {
                fis = ByteBuffer.wrap(f.getBytes(StandardCharsets.UTF_8));

                //FileChannel readChannel =fis.getChannel();
                if (writeChannel != null) {
                    writeChannel.write(fis);
                }


            } catch (IOException e) {
                e.printStackTrace();
            }
            //IOUtils.closeSilently(out);
        }
        IOUtils.closeSilently(writeChannel);
        IOUtils.closeSilently(out);
        System.out.println("merging completed");


    }

}
