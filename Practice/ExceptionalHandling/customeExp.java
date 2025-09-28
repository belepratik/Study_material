package ExceptionalHandling;

// Simple custom exception class
class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

class NewException extends Exception{
    public NewException(String Message){
        super(Message);
    }
}
 
public class customeExp {
    
    // Method that uses our custom exception
    public static void validateAge(int age) throws AgeException, NewException {
        if (age < 0) {
            throw new AgeException("Age cannot be negative");
        }
        if (age < 18) {
            throw new AgeException("Person is underage");
        }
        if(age>100){
            throw new NewException("Is he Imortal");
        }
        System.out.println("Age validation successful: " + age);
    }
    
    public static void main(String[] args) {
        int age;
        // Test with invalid age
        try {
            age = 130;
            System.out.println("Checking age: " + age);
            validateAge(age);
        } catch (AgeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NewException p){
            System.out.println("Error: " + p.getMessage());
        }

        // try {
        //     age = 130;
        //     System.out.println("Checking age: " + age);
        //     validateAge(age);
        // } catch (AgeException e) {
        //     System.out.println("Error: " + e.getMessage());
        // }
    }
}