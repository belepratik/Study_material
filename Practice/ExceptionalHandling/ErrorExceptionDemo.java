package ExceptionalHandling;

/**
 * Demonstrating different types of Errors and Exceptions in Java
 */
public class ErrorExceptionDemo {
    
    public static void main(String[] args) {
        System.out.println("=== JAVA ERROR AND EXCEPTION EXAMPLES ===\n");
        
        // 1. COMPILATION ERROR EXAMPLE (Your original issue)
        System.out.println("1. COMPILATION ERROR:");
        System.out.println("   - 'a cannot be resolved to a variable'");
        System.out.println("   - This prevents compilation, so try-catch can't help");
        System.out.println("   - Must be fixed in source code\n");
        
        // 2. UNCHECKED EXCEPTION EXAMPLES
        System.out.println("2. UNCHECKED EXCEPTIONS (RuntimeException):");
        
        // ArithmeticException
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("   - ArithmeticException caught: " + e.getMessage());
        }
        
        // NullPointerException
        try {
            String str = null;
            int length = str.length();
        } catch (NullPointerException e) {
            System.out.println("   - NullPointerException caught: " + e.getMessage());
        }
        
        // ArrayIndexOutOfBoundsException
        try {
            int[] arr = {1, 2, 3};
            int value = arr[10];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   - ArrayIndexOutOfBoundsException caught: " + e.getMessage());
        }
        
        System.out.println();
        
        // 3. CHECKED EXCEPTION EXAMPLE
        System.out.println("3. CHECKED EXCEPTION:");
        try {
            // This would normally require handling or declaring throws
            Class.forName("NonExistentClass");
        } catch (ClassNotFoundException e) {
            System.out.println("   - ClassNotFoundException caught: " + e.getMessage());
        }
        
        System.out.println();
        
        // 4. ERROR EXAMPLES (Usually shouldn't be caught)
        System.out.println("4. ERROR EXAMPLES:");
        
        // StackOverflowError example
        try {
            causeStackOverflow();
        } catch (StackOverflowError e) {
            System.out.println("   - StackOverflowError caught: " + e.getMessage());
            System.out.println("     (Note: Generally shouldn't catch Error types)");
        }
        
        // OutOfMemoryError example (commented out as it can crash the JVM)
        System.out.println("   - OutOfMemoryError: (Example commented out)");
        System.out.println("     try { int[] huge = new int[Integer.MAX_VALUE]; }");
        System.out.println("     This would exhaust heap memory");
        
        /*
        try {
            // This will cause OutOfMemoryError
            int[] huge = new int[Integer.MAX_VALUE];
        } catch (OutOfMemoryError e) {
            System.out.println("   - OutOfMemoryError caught: " + e.getMessage());
        }
        */
        
        System.out.println("\n=== SUMMARY ===");
        System.out.println("• Compilation Errors: Fixed in source code, can't be caught");
        System.out.println("• Unchecked Exceptions: Can be caught, handling optional");
        System.out.println("• Checked Exceptions: Must be caught or declared");
        System.out.println("• Errors: Serious problems, usually shouldn't be caught");
    }
    
    // Method to demonstrate StackOverflowError
    public static void causeStackOverflow() {
        // Infinite recursion will cause StackOverflowError
        causeStackOverflow();
    }
}
