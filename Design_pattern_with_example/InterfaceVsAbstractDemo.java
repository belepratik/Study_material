/**
 * INTERFACE vs ABSTRACT CLASS - SIMPLIFIED EXPLANATION
 * 
 * This shows the difference between Interface and Abstract Class
 * with simple examples and when to use what!
 */

// ============================================
// INTERFACE - Contract/Agreement
// ============================================

// Interface = "What you MUST do" (Contract)
interface Animal {
    // All methods are public and abstract by default
    void eat();     // You MUST implement this
    void sleep();   // You MUST implement this
    void makeSound(); // You MUST implement this
    void walk(){
        System.out.println("Animal is walking");
    }
    
    // Can have constants (public static final by default)
    int LEGS = 4;
}

// Classes implementing interface MUST provide all methods
class Dog implements Animal {
    public void eat() {
        System.out.println("[DOG] Eating dog food... Woof!");
    }
    
    public void sleep() {
        System.out.println("[DOG] Sleeping on the couch... Zzz");
    }
    
    public void makeSound() {
        System.out.println("[DOG] Woof! Woof!");
    }
    
    // Dog can have its own methods too
    public void wagTail() {
        System.out.println("[DOG] Tail wagging happily!");
    }
}

class Cat implements Animal {
    public void eat() {
        System.out.println("[CAT] Eating cat food... Meow!");
    }
    
    public void sleep() {
        System.out.println("[CAT] Sleeping in sunlight... Purr");
    }
    
    public void makeSound() {
        System.out.println("[CAT] Meow! Meow!");
    }
}

// ============================================
// ABSTRACT CLASS - Partial Implementation
// ============================================

// Abstract Class = "Some things are done, some you must do"
abstract class Vehicle {
    
    // CONCRETE method - already implemented
    public void startEngine() {
        System.out.println("[VEHICLE] Engine starting... Vroom!");
    }
    
    // CONCRETE method - already implemented  
    public void stopEngine() {
        System.out.println("[VEHICLE] Engine stopped.");
    }
    
    // ABSTRACT method - child classes MUST implement
    public abstract void accelerate();
    public abstract void brake();
    
    // Can have instance variables
    protected String brand;
    protected int speed = 0;
    
    // Can have constructor
    public Vehicle(String brand) {
        this.brand = brand;
        System.out.println("[VEHICLE] " + brand + " vehicle created!");
    }
}

class Car extends Vehicle {
    
    public Car(String brand) {
        super(brand); // Call parent constructor
    }
    
    // MUST implement abstract methods
    public void accelerate() {
        speed += 10;
        System.out.println("[CAR] " + brand + " accelerating! Speed: " + speed + " km/h");
    }
    
    public void brake() {
        speed = Math.max(0, speed - 15);
        System.out.println("[CAR] " + brand + " braking! Speed: " + speed + " km/h");
    }
}

class Motorcycle extends Vehicle {
    
    public Motorcycle(String brand) {
        super(brand);
    }
    
    // MUST implement abstract methods
    public void accelerate() {
        speed += 20; // Motorcycles accelerate faster!
        System.out.println("[BIKE] " + brand + " accelerating fast! Speed: " + speed + " km/h");
    }
    
    public void brake() {
        speed = Math.max(0, speed - 25);
        System.out.println("[BIKE] " + brand + " braking hard! Speed: " + speed + " km/h");
    }
}

// ============================================
// DEMONSTRATION CLASS
// ============================================
public class InterfaceVsAbstractDemo {
    
    public static void demonstrateInterface() {
        System.out.println("=== INTERFACE DEMONSTRATION ===");
        System.out.println("Interface = Contract that says 'You MUST implement these methods'\n");
        
        // Create animals using interface
        Animal dog = new Dog();
        Animal cat = new Cat();
        
        System.out.println("1. Dog activities:");
        dog.eat();
        dog.sleep();
        dog.makeSound();
        
        System.out.println("\n2. Cat activities:");
        cat.eat();
        cat.sleep(); 
        cat.makeSound();
        
        System.out.println("\n✅ Both Dog and Cat MUST implement all Animal methods!");
    }
    
    public static void demonstrateAbstractClass() {
        System.out.println("\n=== ABSTRACT CLASS DEMONSTRATION ===");
        System.out.println("Abstract Class = Gives you some ready methods + some you must implement\n");
        
        // Create vehicles using abstract class
        Vehicle car = new Car("Toyota");
        Vehicle bike = new Motorcycle("Honda");
        
        System.out.println("1. Car operations:");
        car.startEngine();    // Inherited from Vehicle
        car.accelerate();     // Implemented by Car
        car.accelerate();
        car.brake();          // Implemented by Car
        car.stopEngine();     // Inherited from Vehicle
        
        System.out.println("\n2. Motorcycle operations:");
        bike.startEngine();   // Inherited from Vehicle
        bike.accelerate();    // Implemented by Motorcycle
        bike.brake();         // Implemented by Motorcycle  
        bike.stopEngine();    // Inherited from Vehicle
        
        System.out.println("\n✅ Both get startEngine() & stopEngine() for free!");
        System.out.println("✅ But they MUST implement accelerate() & brake()!");
    }
    
    public static void showKeyDifferences() {
        System.out.println("\n=== KEY DIFFERENCES ===");
        System.out.println("\nINTERFACE:");
        System.out.println("- Contract only (what you MUST do)");
        System.out.println("- No implementation (all methods abstract)");
        System.out.println("- Multiple inheritance allowed (implements A, B, C)");
        System.out.println("- Can't have constructors");
        System.out.println("- All methods public by default");
        
        System.out.println("\nABSTRACT CLASS:");
        System.out.println("- Partial implementation (some done, some not)");
        System.out.println("- Can have concrete + abstract methods");
        System.out.println("- Single inheritance only (extends A)");
        System.out.println("- Can have constructors");
        System.out.println("- Can have any access modifier");
    }
    
    public static void main(String[] args) {
        System.out.println("INTERFACE vs ABSTRACT CLASS - COMPLETE GUIDE");
        System.out.println("===========================================\n");
        
        demonstrateInterface();
        demonstrateAbstractClass();
        showKeyDifferences();
        
        System.out.println("\n=== WHEN TO USE WHAT? ===");
        System.out.println("\nUSE INTERFACE when:");
        System.out.println("- You want to define a contract (what methods must exist)");
        System.out.println("- Multiple unrelated classes need same methods");  
        System.out.println("- You want multiple inheritance");
        System.out.println("- Example: Drawable, Clickable, Serializable");
        
        System.out.println("\nUSE ABSTRACT CLASS when:");
        System.out.println("- Classes share common code + have some differences");
        System.out.println("- You want to provide default implementation");
        System.out.println("- Related classes with similar behavior");
        System.out.println("- Example: Vehicle, Shape, Employee");
        
        System.out.println("\n🎯 INTERVIEW READY!");
        System.out.println("You now understand Interface vs Abstract Class!");
    }
}
