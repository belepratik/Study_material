package Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsIntroduction {
    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<Integer>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(8);
        l.add(22);
        l.add(11);
        l.add(16);
        l.add(7);
        l.add(9);
        System.out.println(l);

        ArrayList<Integer> l1 = new ArrayList<Integer>();
        for(Integer i : l) {
            if(i%2 == 0) {
                l1.add(i);
            }
        }

        System.out.println("Even numbers are " + l1);

        l.stream().forEach(i -> System.out.print(i + " "));

        //stream example to print odd numbers
        System.out.println();
        System.out.println("--------------------------");
        l.stream().filter(i -> i%2 != 0).forEach(i -> System.out.print(i + " "));
        System.out.println();

        //Streams are used to process collections of objects
        //A stream is not a data structure instead it takes input from the collections, arrays or I/O channels
        //Streams don't change the original data structure, they only provide the result as per the pipelined methods
        //Streams are lazy, they don't run until a terminal operation is called
        //Streams are composed of intermediate and terminal operations
        
        //Intermediate operations: map, filter, sorted, distinct
        //Terminal operations: forEach, collect, reduce, count, min, max
        
        //Example:
        //To get the sum of all even numbers in the list
        int sum = l.stream().filter(i -> i%2 == 0).mapToInt(Integer::intValue).sum();
        System.out.println("Sum of even numbers: " + sum);
        
        //To get the average of all numbers in the list
        double average = l.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("Average of numbers: " + average);
        
        //To get the maximum number in the list
        int max = l.stream().mapToInt(Integer::intValue).max().orElse(0);
        System.out.println("Maximum number: " + max);
        
        //To get the minimum number in the list
        int min = l.stream().mapToInt(Integer::intValue).min().orElse(0);
        System.out.println("Minimum number: " + min);

        //streams examples
        List<Integer> l2 = l1.stream().filter(i -> i%2 == 0).collect(Collectors.toList());
        System.out.println(l2);
        
    }
}
