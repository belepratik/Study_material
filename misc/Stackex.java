package misc;

import java.util.LinkedList;
import java.util.Queue;

public class Stackex {
    public static void main(String[] args) {
        Queue q = new LinkedList();
        q.add(10);
        q.add(22);
        q.add(45);
        q.add(33);

        System.out.println(q);
        System.out.println(q.peek());
        q.remove();
        System.out.println(q);

        Queue qq = new Queue(); 
        qq.add(10);
        qq.add(22);
        qq.add(45);
        qq.add(33);
        

    }
}
