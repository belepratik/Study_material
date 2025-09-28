package Functional_prog;

import Functional_prog.LamdaIntro.MyInterface;

public class LamdaIntro {
    public static void main(String[] args) {
        CallfunInterface obj = new CallfunInterface();
        obj.method1();
        
    }
    
    interface MyInterface{
        public void method1();
    }
}

class CallfunInterface implements MyInterface{
    @Override
    public void method1(){
        System.out.println("Method 1");
    }
}

