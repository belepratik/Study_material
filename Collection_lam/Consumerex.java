package Collection_lam;

import java.util.function.Consumer;

public class Consumerex {
    public static void main(String[] args) {
        Consumer<String> c = (name) -> System.out.println("Hello " + name);
        c.accept("Pratik");
    }
    
}
