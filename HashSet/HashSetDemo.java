package HashSet;

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        // Your code here
        HashSet<String> hs = new HashSet<>();
        hs.add("Apple");
        hs.add("Banana");
        hs.add("Cherry");

        System.out.println(hs);

        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        System.out.println("HashSet: " + numbers);

        // Check if a number is present in the HashSet
        if (numbers.contains(3)) {
            System.out.println("HashSet contains 3");
        } else {
            System.out.println("HashSet does not contain 3");
        }

        // Remove a number from the HashSet
        numbers.remove(4);
        System.out.println("HashSet after removing 4: " + numbers);
    }
}