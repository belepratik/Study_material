package Linkedlist_ex;

import java.util.LinkedList;
import java.util.List;

public class Ex01 {
    public static void main(String[] args) {
        // creating a linked list
        LinkedList<String> ll = new LinkedList<>();
        List l = new LinkedList();

        ll.add("Kela");
        ll.add("Jamun");
        ll.add("Pineapple");
        ll.add("Mango");
        ll.add("Apple");

        // traversing the linked list
        for (String e : ll) {
            System.out.println(e);
        }

        // finding an element in the linked list
        String searchElement = "Mango";
        int index = ll.indexOf(searchElement);
        if (index != -1) {
            System.out.println(searchElement + " is found in the list at index " + index);
        } else {
            System.out.println(searchElement + " is not found in the list.");
        }

        ll.forEach(e -> System.out.println(e));
        ll.stream().filter(e -> e.equals("Mango")).forEach(e -> System.out.println(e + " is found in the list."));

    }
}
