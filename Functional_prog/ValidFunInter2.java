package Functional_prog;

@FunctionalInterface
public interface ValidFunInter2 {
    
    public void method1();

    //default method
    default void method2(){
        System.out.println("Default method");
    }

    //static method
    static void method3(){
        System.out.println("Static method");
    }

}
