package Streams;

import java.util.ArrayList;
import java.util.List;

import TreeSet.Employee;

public class ParallelStreamsDemo2 {
    public static void main(String[] args) {
        long time1, time2;
        List<Employee> eList = new ArrayList<Employee>();
        // Populate list with 10,000 employees
        for (int i = 0; i < 10000; i++) {
            eList.add(new Employee("John", 20000));
            eList.add(new Employee("Ace", 120000));
            eList.add(new Employee("Keith", 30000));
            eList.add(new Employee("Tom", 240000));
            eList.add(new Employee("Laurie", 70000));
            eList.add(new Employee("Abby", 50000));
            eList.add(new Employee("Derek", 45000));
        }

        // Print the list of employees
        // eList.forEach(employee -> System.out.println(employee));

        
        // Time before parallel stream
        time1 = System.currentTimeMillis();
        System.out.println("Time before parallel stream: " + eList.stream().filter(e -> e.getSalary() > 30000).count());
        time2 = System.currentTimeMillis();
        System.out.println("Time taken with sequential stream: " + (time2 - time1) + "ms");
        System.out.println("Time taken with sequential stream: " + (time2 - time1) / 1000.0 + " seconds");

        // now using parallel stream
        time1 = System.currentTimeMillis();
        System.out.println("Time with parallel stream: " + eList.parallelStream().filter(e -> e.getSalary() > 30000).count());
        time2 = System.currentTimeMillis();
        System.out.println("Time taken with Parallel stream: " + (time2 - time1) + "ms");
        System.out.println("Time taken with Parallel stream: " + (time2 - time1) / 1000.0 + " seconds");
    }
    
}
