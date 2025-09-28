package ExceptionalHandling;

public class ex1 {

    public static void foo(int a) {
        try {
            System.out.println("Now in try");
            int div = 10 / a;
            System.out.println("end of try");
        } catch (Exception e) {
            System.out.println("Now in catch");
            System.out.println(e.getMessage());
            // e.printStackTrace();
        }
        finally{
            System.out.println("Now in finally");
        }
    }
    public static void main(String[] args) {
        // ex1 obj = new ex1();
        foo(0);
    }
    
}
