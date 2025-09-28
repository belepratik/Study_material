package ExceptionalHandling;

public class ex2 {

    // Method now declares that it throws ArithmeticException
    public static void foo(int a) throws ArithmeticException {
        try {
            System.out.println("Now in try");
            if (a == 0) {
                // Explicitly throwing an exception
                throw new ArithmeticException("Pratik Divide by zero not allowed");
            }
            int div = 10 / a; // This line won't execute if a is 0
            System.out.println("end of try");
        } catch (Exception e) {
            System.out.println("Now in catch");
            System.out.println(e.getMessage());
            // Re-throwing the exception after handling
            throw e;
        }
        finally {
            System.out.println("Now in finally");
        }
    }
    
    public static void main(String[] args) {
        try {
            foo(0);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }
    }
}