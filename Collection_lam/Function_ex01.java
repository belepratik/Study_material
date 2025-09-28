package Collection_lam;

import java.util.function.Function;

public class Function_ex01 {
    public static void main(String[] args) {
        Function<Integer, Integer> f = i -> i*i;
        System.out.println(f.apply(4));
    }
    
}
