package Collection_lam;

import java.util.function.Predicate;

public class Predicate_ex01 {
    public static void main(String[] args) {
        Predicate<Integer> p = (sal) -> sal > 2000;
        System.out.println(p.test(3000));
    }
    
}
