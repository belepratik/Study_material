package Functional_prog;

import java.util.LinkedList;

public class LAmda01 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("chirag");
        list.add("pirag");
        list.add("kurag");
        list.add("hurag");

        // Using lambda expression to print all elements of list
        list.forEach(n -> System.out.println(n));

        myName();

        () -> System.out.println("Hello World");
        
       
    }
     //normal function
     public static void myName(){
        System.out.println("Pratik");
    }
    
}
