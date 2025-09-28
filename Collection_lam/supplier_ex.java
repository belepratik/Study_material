package Collection_lam;

import java.util.function.Supplier;

public class supplier_ex {
    public static void main(String[] args) {
        Supplier<Integer> rv = () -> (int)(Math.random()*100);
        System.out.println(rv.get());
}
}
