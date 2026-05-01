package com.paremal.randomaccessfile;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

public class MappedBufferExample {
    public static void main(String[] args) throws Exception {
        // 1. Open the file in Read/Write mode
        try (RandomAccessFile file = new RandomAccessFile("input10000.txt", "rw");
             FileChannel channel = file.getChannel()) {

            // 2. Map 1 KB of the file into memory
            long position = 0;
            long size = 1024;
            MappedByteBuffer buffer = channel.map(FileChannel.MapMode.READ_WRITE, position, size);

            // 3. Write data to the buffer (this updates the file on disk via the OS)
            buffer.put(0, (byte) 65); // Put 'A' at index 0
            buffer.put(10, (byte) 66); // Put 'B' at index 10

            // 4. Read data from the buffer
            System.out.println("Value at 0: " + (char) buffer.get(0));
            System.out.println("Value at 10: " + (char) buffer.get(10));

            // 5. Ensure changes are flushed to physical storage
            buffer.force();
        }
    }
}
