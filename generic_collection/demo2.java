package generic_collection;

import java.util.List;

public class demo2 {
    public static void main(String[] args) {
        Box<Integer> box = new Box<>(List.of(1,2,3));
        for(Integer i : box.get()){
            System.out.println(i);
        }
    }
}
