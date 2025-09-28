package misc;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        // HashMap example
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(new String("key1"), "value1");
        hashMap.put(new String("key1"), "value2");
        System.out.println("HashMap: " + hashMap);

        // IdentityHashMap example
        Map<String, String> identityHashMap = new IdentityHashMap<>();
        identityHashMap.put(new String("key1"), "value1");
        identityHashMap.put(new String("key1"), "value2");
        System.out.println("IdentityHashMap: " + identityHashMap);
    }
}
