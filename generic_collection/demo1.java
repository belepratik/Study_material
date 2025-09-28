package generic_collection;

import java.util.ArrayList;

public class demo1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Hi");
        list.add("Hello");
        System.out.println(list);

        for(String object: list){
            System.out.println(object);
            String k = object;
            System.out.println(k);
        }
    }
}
