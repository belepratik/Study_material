package ExceptionalHandling;

public class ExceptionBasics {
    
    public static void main(String[] args) {
        System.out.println("Exception handling practice");
        
        // Try-catch block example
        // try {
        //     System.out.println("Attempting division by zero...");
        //     int result = 10 / 0;
        //     System.out.println("This line won't execute");
        // } catch (ArithmeticException e) {
        //     System.out.println("Caught exception: " + e.getMessage());
        // } finally {
        //     System.out.println("Pratik Finally block always executes");
        // }
        
        // Multiple catch blocks
        try {
            Object[] array = new Object[5];
            array[10] = "Test"; // ArrayIndexOutOfBoundsException
        } catch (NullPointerException e) {
            System.out.println("Null pointer: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index problem: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Generic exception: " + e.getMessage());
        }
        
        // Try with resources example
        System.out.println("\nTry-with-resources example will go here");
        
        // Custom exceptions example can be added later
    }
}