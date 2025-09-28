package Collection_lam;

public class DoubleColonMethodReference {
    public static void main(String[] args) {
        myInterface mi = () -> System.out.println("Hello I am Lamda");
        mi.method1();
        
    }

}

interface myInterface{
    public void method1();
   
}
