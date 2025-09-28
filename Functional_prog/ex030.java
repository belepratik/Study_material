package Functional_prog;

interface myinter2{
    public int findLength(String s); //abstract method
} 

//old method
// class CallMyinter2 implements myinter2{
//     @Override
//     public int findLength(String s){
//         return s.length();
//     }
// }

public class ex030 {
    public static void main(String[] args) {
        myinter2 obj = (s) -> s.length();
        System.out.println(obj.findLength("Hello"));
        // myinter2 obj = new CallMyinter2();
        // System.out.println(obj.findLength("Hello"));
    }
    
}
