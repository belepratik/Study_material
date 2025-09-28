package HashSet;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class demo2 {
    public static void main(String[] args) {
        LinkedHashMap m = new LinkedHashMap();
       // HashMap<Integer,String> m = new HashMap<>();
        m.put(10, "First");
        m.put(20, "Second");
        m.put(30, "Third");
        m.put(40, "Fourth");
        System.out.println(m);

    }
}
