package misc;

import java.util.Collections;
import java.util.LinkedList;

public class new01 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(22);
        list.add(3);
        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);
    }
    
}
