package misc;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapExample {
    public static void main(String[] args) {
        SortedMap<Integer, String> sortedMap = new TreeMap<>();
        
        // Adding elements to the sorted map
        sortedMap.put(3, "Three");
        sortedMap.put(1, "One");
        sortedMap.put(2, "Two");
        
        System.out.println("SortedMap: " + sortedMap);
        
        // Accessing the first and last keys
        System.out.println("First Key: " + sortedMap.firstKey());
        System.out.println("Last Key: " + sortedMap.lastKey());
        
        // Getting a submap
        SortedMap<Integer, String> subMap = sortedMap.subMap(1, 3);
        System.out.println("SubMap: " + subMap);
    }
}
