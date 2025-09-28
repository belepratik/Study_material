package Vector_ex;

import java.util.Vector;

public class Ex_01 {
    public static void main(String[] args) {
        Vector v = new Vector();
        v.add("Apple");
        v.add("Banana");
        v.add("Cherry");
        v.add("Dates");
        System.out.println(v);
        System.out.println(v.firstElement());
        System.out.println(v.lastElement());
        System.out.println(v.get(2));
        v.remove(1);
        System.out.println(v);
    }
}
