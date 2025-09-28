package ExceptionalHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Comprehensive example showing Checked vs Unchecked Exceptions
 */
public class simple {
    public static void main(String[] args) {
        
        System.out.println("=== CHECKED vs UNCHECKED EXCEPTIONS DEMO ===\n");
        
        // ===============================================
        // UNCHECKED EXCEPTIONS (RuntimeException)
        // ===============================================
        System.out.println("1. UNCHECKED EXCEPTIONS:");
        System.out.println("   - Extend RuntimeException");
        System.out.println("   - Optional to catch (compiler doesn't force you)");
        System.out.println("   - Usually indicate programming errors\n");
        
        // Example 1: ArithmeticException (Unchecked)
        System.out.println("Example 1: ArithmeticException");
        try {
            int result = 10 / 0;  // Division by zero - causes ArithmeticException
            System.out.println("Result: " + result); // This line won't execute
        } catch (ArithmeticException e) {
            // Catching unchecked exception is OPTIONAL but recommended
            System.out.println("   Caught ArithmeticException: " + e.getMessage());
        }
        System.out.println();
        
        // Example 2: NullPointerException (Unchecked)
        System.out.println("Example 2: NullPointerException");
        try {
            String text = null;  // Null reference
            int length = text.length();  // Trying to call method on null - causes NullPointerException
            System.out.println("Length: " + length); // This line won't execute
        } catch (NullPointerException e) {
            // Catching unchecked exception is OPTIONAL
            System.out.println("   Caught NullPointerException: " + e.getMessage());
        }
        System.out.println();
        
        // Example 3: ArrayIndexOutOfBoundsException (Unchecked)
        System.out.println("Example 3: ArrayIndexOutOfBoundsException");
        try {
            int[] numbers = {1, 2, 3};  // Array with 3 elements (indices 0, 1, 2)
            int value = numbers[5];     // Accessing index 5 - causes ArrayIndexOutOfBoundsException
            System.out.println("Value: " + value); // This line won't execute
        } catch (ArrayIndexOutOfBoundsException e) {
            // Catching unchecked exception is OPTIONAL
            System.out.println("   Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        System.out.println();
        
        // ===============================================
        // CHECKED EXCEPTIONS
        // ===============================================
        System.out.println("2. CHECKED EXCEPTIONS:");
        System.out.println("   - Do NOT extend RuntimeException");
        System.out.println("   - MUST be caught or declared in method signature");
        System.out.println("   - Compiler forces you to handle them");
        System.out.println("   - Usually indicate recoverable conditions\n");
        
        // Example 4: FileNotFoundException (Checked)
        System.out.println("Example 4: FileNotFoundException");
        try {
            // Trying to read a file that doesn't exist - causes FileNotFoundException
            FileReader file = new FileReader("nonexistent.txt");
            System.out.println("File opened successfully"); // This line won't execute
        } catch (FileNotFoundException e) {
            // Catching checked exception is MANDATORY (compiler forces this)
            System.out.println("   Caught FileNotFoundException: " + e.getMessage());
        }
        System.out.println();
        
        // Example 5: IOException (Checked)
        System.out.println("Example 5: IOException");
        FileReader file = null;
        try {
            file = new FileReader("simple.java"); // This file might exist
            int data = file.read(); // Reading from file - might cause IOException
            System.out.println("   First character code: " + data);
        } catch (FileNotFoundException e) {
            // More specific checked exception
            System.out.println("   Caught FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            // General IOException (checked exception)
            System.out.println("   Caught IOException: " + e.getMessage());
        } finally {
            // Always execute cleanup code
            if (file != null) {
                try {
                    file.close(); // close() also throws IOException (checked)
                } catch (IOException e) {
                    System.out.println("   Error closing file: " + e.getMessage());
                }
            }
        }
        System.out.println();
        
        // Example 6: ClassNotFoundException (Checked)
        System.out.println("Example 6: ClassNotFoundException");
        try {
            // Trying to load a class that doesn't exist - causes ClassNotFoundException
            Class.forName("com.nonexistent.ClassName");
            System.out.println("Class loaded successfully"); // This line won't execute
        } catch (ClassNotFoundException e) {
            // Catching checked exception is MANDATORY
            System.out.println("   Caught ClassNotFoundException: " + e.getMessage());
        }
        System.out.println();
        
        // Example 7: SQLException (Checked)
        System.out.println("Example 7: SQLException");
        try {
            // Trying to connect to database with invalid URL - causes SQLException
            Connection conn = DriverManager.getConnection("jdbc:invalid:url");
            System.out.println("Database connected"); // This line won't execute
        } catch (SQLException e) {
            // Catching checked exception is MANDATORY
            System.out.println("   Caught SQLException: " + e.getMessage());
        }
        System.out.println();
        
        // ===============================================
        // METHOD WITH CHECKED EXCEPTION
        // ===============================================
        System.out.println("3. METHOD HANDLING:");
        try {
            // Calling method that throws checked exception
            methodWithCheckedException();
        } catch (IOException e) {
            // Must catch the declared checked exception
            System.out.println("   Caught IOException from method: " + e.getMessage());
        }
        
        // Calling method that throws unchecked exception (no try-catch required)
        methodWithUncheckedException(); // This may throw RuntimeException but it's optional to catch
        
        System.out.println("\n=== SUMMARY ===");
        System.out.println("✓ Unchecked: Optional to catch, usually programming errors");
        System.out.println("✓ Checked: Must catch or declare, usually recoverable conditions");
        System.out.println("✓ Use appropriate exception handling for better code quality");
    }
    
    // Method that declares it throws a checked exception
    // Anyone calling this method MUST handle IOException or declare throws IOException
    public static void methodWithCheckedException() throws IOException {
        // Simulate an IOException
        throw new IOException("Simulated IO problem from method");
    }
    
    // Method that throws unchecked exception
    // Callers are NOT required to catch this (but they can if they want)
    public static void methodWithUncheckedException() {
        try {
            // This might throw RuntimeException but method doesn't declare it
            int result = 100 / 0;  // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("   Handled unchecked exception in method: " + e.getMessage());
        }
    }
}
