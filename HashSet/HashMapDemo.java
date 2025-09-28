package HashSet;

import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String,Integer> m = new HashMap<>();
        m.put("chirag1", 10);
        m.put("chirag2", 20);
        m.put("chirag3", 30);
        m.put("chirag4", 10);

        System.out.println(m.get("chirag1"));
        System.out.println(m);
    }
}
