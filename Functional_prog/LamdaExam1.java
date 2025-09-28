package Functional_prog;

interface funExamp3 {
    public void funMethodAdd(int a, int b);
}

//old method
// class CallMyFunInter implements funExamp3{
//     @Override
//     public void funMethodAdd(int a, int b){
//         System.out.println("Sum of a and b is: "+(a+b));
//     }
// }

public class LamdaExam1 {
    public static void main(String[] args) {
        funExamp3 obj = (a, b) -> System.out.println("Sum of a and b is: "+(10+20));
        obj.funMethodAdd(10, 20);
    }
    
}
