package misc;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class ConHashMapDemo extends Thread {
    static ConcurrentHashMap<Integer, String> l = new ConcurrentHashMap();
    public static void main(String[] args) {
        ConHashMapDemo t = new ConHashMapDemo();

        l.put(1000, "A");
        l.put(1001, "B");
        l.put(1002, "C");
        l.put(1003, "D");
        l.put(1004, "E");
        t.start();

        Iterator<Entry<Integer, String>> itr = l.entrySet().iterator();
        while(itr.hasNext()){
            Entry<Integer, String> entry = itr.next();
            System.out.println("Key = " + entry.getKey() + " Value is " + entry.getValue());
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // ConHashMapDemo t = new ConHashMapDemo();
        // t.start();
        // for (Object o : l.entrySet()) {
        //     Object s = o;
        //     System.out.println(s);
        //     try {
        //         Thread.sleep(1000);
        //     } catch (Exception e) {
        //     }
        // }
        // System.out.println(l);
    }
    public void run() {
        try {
            Thread.sleep(100);
        } catch (Exception e) {
            e.printStackTrace();
        }
        l.put(1005, "F");
    }
}
