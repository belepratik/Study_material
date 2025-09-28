package HashSet;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        // Initializing the LinkedHashSet
        LinkedHashSet<String> lhs = new LinkedHashSet<>();

        // Adding elements to the LinkedHashSet
        lhs.add("Apple");
        lhs.add("Banana");
        lhs.add("Orange");
        lhs.add("Mango");
        lhs.add("Grapes");
        lhs.add("Banana");

        // Displaying the LinkedHashSet
        System.out.println("LinkedHashSet: " + lhs);

        // Checking if an element exists
        System.out.println("Contains 'Banana': " + lhs.contains("Banana"));

        // Removing an element
        lhs.remove("Banana");

        // Displaying the LinkedHashSet after removal
        System.out.println("LinkedHashSet after removing 'Banana': " + lhs);
    }
}
