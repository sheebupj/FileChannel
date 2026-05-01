package com.paremal.randomaccessfile;

import java.io.*;
import java.nio.channels.FileChannel;

public class ReadersAndWrittersImpl implements ReadersAndWriters {

    private RandomAccessFile[] writers;
    private RandomAccessFile[] readers;
    private File[] files;
    private String[] data;
    private long fileDivisionNumbers[][];
    private int noOfthreads;
    private String fileName;
    private String folderName;
    private FileDivisionNumbersCalc fileDivisionNumbersObj;

    /* (non-Javadoc)
     * @see com.paremal.sheebu.ReadersAndWriters#getFiles()
     */
    @Override
    public File[] getFiles() {

        return files;
    }

    /* (non-Javadoc)
     * @see com.paremal.sheebu.ReadersAndWriters#setFiles(java.io.File[])
     */
    @Override
    public void setFiles(File[] files) {
        this.files = files;
    }


    @Override
    public RandomAccessFile[] getWriters() {
        return writers;
    }

    public void setWriters(RandomAccessFile[] writers) {
        this.writers = writers;
    }

    @Override
    public RandomAccessFile[] getReaders() {
        return readers;
    }

    public void setReaders(RandomAccessFile[] readers) {
        this.readers = readers;
    }

    public ReadersAndWrittersImpl(int noOfthreads, String fileName, String foldeName) {
        super();
        this.noOfthreads = noOfthreads;
        this.fileName = fileName;
        this.folderName = foldeName;
        this.files = new File[noOfthreads];
        this.data = new String[noOfthreads];
        this.fileDivisionNumbersObj = new FileDivisionNumbersCalcImpl(noOfthreads, fileName);
        for (int i = 0; i < noOfthreads; i++) {
            files[i] = new File(String.valueOf(i) + "temp.txt");
            data[i] = "";
        }
    }

    public String[] getData() {
        return data;
    }

    public void setData(String[] data) {
        this.data = data;
    }

    /* (non-Javadoc)
     * @see com.paremal.sheebu.ReadersAndWriters#getFileDivisionNumbers()
     */
    @Override
    public long[][] getFileDivisionNumbers() {
        return fileDivisionNumbers;
    }


    /* (non-Javadoc)
     * @see com.paremal.sheebu.ReadersAndWriters#getFilePartPositionsAndCreateReaderAndWriter()
     */
    @Override
    public void getFilePartPositionsAndCreateReaderAndWriter()
            throws IOException {
        fileDivisionNumbers = fileDivisionNumbersObj.getDivisionNumbers();
        readers = new RandomAccessFile[noOfthreads];
        writers = new RandomAccessFile[noOfthreads];
        for (int i = 0; i < noOfthreads; i++) {
            readers[i] = new RandomAccessFile(fileName, "r");
            readers[i].seek(fileDivisionNumbers[i][0]);

            writers[i] = new RandomAccessFile(files[i], "rw");
        }


    }

    /* (non-Javadoc)
     * @see com.paremal.sheebu.ReadersAndWriters#closeStreams()
     */
    @Override
    public void closeStreams() {
        for (int i = 0; i < noOfthreads; i++) {
            IOUtils.closeSilently(readers[i]);
            IOUtils.closeSilently(writers[i]);
        }

    }


}
