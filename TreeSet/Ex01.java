package TreeSet;

import java.util.HashSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Ex01 {
    public static void main(String[] args) {
        TreeSet ts = new TreeSet();
        SortedSet ss = new TreeSet();
        TreeSet ts2 = new TreeSet(ss);
        HashSet hs = new HashSet();
        TreeSet ts3 = new TreeSet(hs);

        TreeSet<Employee> ts4 = new TreeSet<Employee>();
        ts4.add(new Employee("John", 30000));

    }

}
