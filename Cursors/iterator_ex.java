package Cursors;

import java.util.ArrayList;
import java.util.Iterator;

public class iterator_ex {
    public static void main(String[] args) {
        ArrayList ll = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            ll.add(i);
        }
        System.out.println(ll);
        Iterator itr = ll.iterator();
        while (itr.hasNext()) {
            Integer i = (Integer) itr.next();
            if (i % 3 == 0) {
                System.out.print(i + " ");
            } else {
                itr.remove();
            }
        }

    }
}
