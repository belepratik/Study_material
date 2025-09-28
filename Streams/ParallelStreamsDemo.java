package Streams;

import java.util.stream.LongStream;

public class ParallelStreamsDemo {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        long count = LongStream.range(1, 10000000000L).sum();
        System.out.println("Count: " + count);
        long end = System.currentTimeMillis();
        System.out.println("Time taken: " + (end - start) + "ms");
        
        long start1 = System.currentTimeMillis();
        long count1 = LongStream.range(1, 10000000000L).parallel().sum();
        System.out.println("Count: " + count1);
        long end1 = System.currentTimeMillis();
        System.out.println("Time taken: " + (end1 - start1) + "ms");
    
    }
    
}
