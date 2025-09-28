package Collection_lam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingListWithoutLamda {
    public static void main(String[] args) {
        List<Integer> list1 = List.of(12, 34, 56, 78, 90, 23, 45, 67, 89, 10); // this is immutable
        List<Integer> list = new ArrayList<>(List.of(12, 34, 56, 78, 90, 23, 45, 67, 89, 10));
        Collections.sort(list);
        System.out.println(list);

        //Collections.sort(list, new MyComp()); // normal method

        Collections.sort(list, (o1,o2) -> o2.compareTo(o1)); //lamda method


        System.out.println("------------------------------------");

        System.out.println(list);


        // list1.stream().sorted().forEach(System.out::println);
    }
}

class MyComp implements Comparator<Integer>{
    @Override
    public int compare(Integer o1, Integer o2) {
        return o2.compareTo(o1);
    }
}
