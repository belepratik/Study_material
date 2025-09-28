package HashSet;

import java.util.SortedSet;
import java.util.TreeSet;

public class sortedsetdemo {
    public static void main(String[] args) {
        // Your code here
        SortedSet<String> sortedSet = new TreeSet<>();

        sortedSet.add("Banana");
        sortedSet.add("Apple");
        sortedSet.add("Orange");

        for (String element : sortedSet) {
            System.out.println(element);
        }
        System.out.println("First element: " + sortedSet.first());
        System.out.println("Last element: " + sortedSet.last());

        SortedSet<String> headSet = sortedSet.headSet("Orange");
        System.out.println("HeadSet (elements before 'Orange'): " + headSet);

        SortedSet<String> tailSet = sortedSet.tailSet("Banana");
        System.out.println("TailSet (elements from 'Banana' inclusive): " + tailSet);

        SortedSet<String> subSet = sortedSet.subSet("Apple", "Orange");
        System.out.println("SubSet (elements from 'Apple' inclusive to 'Orange' exclusive): " + subSet);
    }
}
