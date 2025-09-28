package ArrayList_ex;

import java.util.ArrayList;
import java.util.Collections;

public class Ex01 {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();

        ArrayList<Integer> al = new ArrayList<>();

        al.add(12);
        al.add(11);
        al.add(14);
        al.add(9);
        al.add(10);

        System.out.println(al);

        Collections.sort(al);

        System.out.println(al);

        // Add elements to the ArrayList
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        // Traverse the ArrayList
        System.out.println("Traversing the ArrayList:");
        for (String fruit : list) {
            System.out.println(fruit);
        }

        // Find an element in the ArrayList
        String searchElement = "Banana";
        if (list.contains(searchElement)) {
            System.out.println(searchElement + " is found in the list.");
        } else {
            System.out.println(searchElement + " is not found in the list.");
        }

        // Get an element at a specific index
        int index = 1;
        if (index < list.size()) {
            System.out.println("Element at index " + index + ": " + list.get(index));
        } else {
            System.out.println("Index " + index + " is out of bounds.");
        }
    }
}