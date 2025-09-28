package misc;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;

public class ConcurrentDemo extends Thread {
    private static CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
    
    public static void main(String[] args) {
        ConcurrentDemo t1 = new ConcurrentDemo();
        // ConcurrentDemo t2 = new ConcurrentDemo();
        // t1.start();
        // t2.start();

        list.add("chirag");
        list.add("pirag");
        list.add("kurag");
        list.add("hurag");
        list.add("lurag");
        list.add("murag");
        System.out.println(list);

        Iterator<String> itr = list.iterator();
        t1.start();
        while (itr.hasNext()) {
            String name = itr.next();
            System.out.println("Main Thread iterating list: " + name);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Wait for the other thread to finish
        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the final list
        System.out.println("Final list: " + list);
    }

    public void run() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        list.add("PP");
    }
}
