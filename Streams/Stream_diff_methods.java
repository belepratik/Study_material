package Streams;

import java.util.ArrayList;

public class Stream_diff_methods {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(22);
        list.add(3);
        list.add(11);
        list.add(18);
        list.add(4);
        list.add(11);

        // Using Stream.filter() method
        list.stream()
            .filter(i -> i %2 ==0)
            .forEach(i -> System.out.print(i + " "));
        
        System.out.println();    

        // Using Stream.map() method
        list.stream()
            .map(i -> i*2)
            .forEach(i -> System.out.print(i + " "));    
            
        System.out.println();

        // Using Stream.sorted() method
        list.stream()
            .sorted((o1, o2) -> o2.compareTo(o1))  // reverse order and for normal we use .sorted()
            .forEach(i -> System.out.print(i + " "));

        System.out.println();

        //using Stream.count() method
        long cnt = list.stream()
                      .filter(i -> i %2 ==0)
                      .count();
                      
         System.out.print(cnt);      
         
         System.out.println();

         //using Stream.min() method
            int min = list.stream()
                        .min((o1, o2) -> o1.compareTo(o2))
                        .orElse(0);
            System.out.print(min);

            System.out.println();
            
        //using Stream.reduce() method
            int sum = list.stream()
                        .reduce(0, (a, b) -> a+b);
            System.out.print(sum);

            System.out.println();
            
        //using Stream.max() method
            int max = list.stream()
                        .max((o1, o2) -> o1.compareTo(o2))
                        .orElse(0);
            System.out.print(max);

            System.out.println();

        //using Stream.distinct() method
            list.stream()
                .distinct()
                .forEach(i -> System.out.print(i + " "));

            System.out.println();
    
        
    }
    
}
