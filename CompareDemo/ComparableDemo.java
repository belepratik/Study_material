package CompareDemo;

import java.util.TreeSet;

public class ComparableDemo {
    // This is comparable Demo
    public static void main(String[] args) {
        TreeSet data = new TreeSet(new Mysorting()); // here by new Mysorting() we are doing comparator demo
        data.add(152);
        data.add(185);
        data.add(122);
        data.add(11);
        data.add(185);
        data.add(2);
        System.out.println(data);

    }

}
