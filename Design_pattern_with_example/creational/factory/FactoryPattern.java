/**
 * FACTORY PATTERN - SIMPLIFIED VERSION
 * 
 * This ONE file shows everything about Factory Pattern!
 * 
 * INTERVIEW KEY POINTS:
 * 1. Creates objects WITHOUT specifying exact class
 * 2. Uses a factory method to decide which object to create
 * 3. Client doesn't know which concrete class is created
 * 4. Easy to add new types without changing existing code
 */

// STEP 1: Create a common interface/base class
interface Vehicle {
    void start();
    void stop();
}

// STEP 2: Create concrete classes that implement the interface
class Car implements Vehicle {
    public void start() {
        System.out.println("[CAR] Car engine started! Vroom vroom!");
    }
    
    public void stop() {
        System.out.println("[CAR] Car stopped.");
    }
}

class Bike implements Vehicle {
    public void start() {
        System.out.println("[BIKE] Bike started! Ring ring!");
    }
    
    public void stop() {
        System.out.println("[BIKE] Bike stopped.");
    }
}

class Truck implements Vehicle {
    public void start() {
        System.out.println("[TRUCK] Truck engine roaring! HONK HONK!");
    }
    
    public void stop() {
        System.out.println("[TRUCK] Truck stopped.");
    }
}

// STEP 3: Create the Factory class - THIS IS THE KEY!
class VehicleFactory {
    
    // FACTORY METHOD - Creates objects based on input
    public static Vehicle createVehicle(String type) {
        System.out.println("[FACTORY] Creating vehicle of type: " + type);
        
        // Factory decides which object to create
        if (type.equalsIgnoreCase("car")) {
            return new Car();
        } else if (type.equalsIgnoreCase("bike")) {
            return new Bike();
        } else if (type.equalsIgnoreCase("truck")) {
            return new Truck();
        } else {
            System.out.println("[ERROR] Unknown vehicle type: " + type);
            return null;
        }
    }
    
    // Alternative factory method with enum for better practice
    public enum VehicleType { CAR, BIKE, TRUCK }
    
    public static Vehicle createVehicle(VehicleType type) {
        System.out.println("[FACTORY] Creating vehicle: " + type);
        
        switch (type) {
            case CAR:
                return new Car();
            case BIKE:
                return new Bike();
            case TRUCK:
                return new Truck();
            default:
                return null;
        }
    }
}

// STEP 4: Demo class to show how Factory works
public class FactoryPattern {
    
    public static void demonstrateFactory() {
        System.out.println("\n=== FACTORY PATTERN DEMONSTRATION ===");
        
        // Client doesn't use 'new Car()' or 'new Bike()'
        // Client asks Factory to create objects!
        
        System.out.println("\n1. Creating vehicles using Factory:");
        
        // Factory creates Car
        Vehicle car = VehicleFactory.createVehicle("car");
        if (car != null) {
            car.start();
            car.stop();
        }
        
        System.out.println();
        
        // Factory creates Bike
        Vehicle bike = VehicleFactory.createVehicle("bike");
        if (bike != null) {
            bike.start();
            bike.stop();
        }
        
        System.out.println();
        
        // Factory creates Truck using enum method
        Vehicle truck = VehicleFactory.createVehicle(VehicleFactory.VehicleType.TRUCK);
        if (truck != null) {
            truck.start();
            truck.stop();
        }
        
        System.out.println();
        
        // Try to create unknown vehicle
        Vehicle unknown = VehicleFactory.createVehicle("airplane");
        
        System.out.println("\n=== KEY INSIGHT ===");
        System.out.println("Client code doesn't know if it got Car, Bike, or Truck!");
        System.out.println("It just knows it got a 'Vehicle' that can start() and stop()!");
        
        System.out.println("\n=== REAL WORLD EXAMPLE ===");
        simulateRealWorld();
    }
    
    // Real-world scenario
    public static void simulateRealWorld() {
        System.out.println("Imagine you're building a transportation app...");
        
        String[] customerRequests = {"car", "bike", "truck", "car", "bike"};
        
        for (String request : customerRequests) {
            System.out.println("\nCustomer wants: " + request);
            Vehicle vehicle = VehicleFactory.createVehicle(request);
            
            if (vehicle != null) {
                System.out.println("Delivering to customer...");
                vehicle.start();
                System.out.println("Customer is using the vehicle!");
                vehicle.stop();
                System.out.println("Service completed!");
            }
        }
    }
    
    // Main method to run the demo
    public static void main(String[] args) {
        System.out.println("FACTORY PATTERN - COMPLETE EXAMPLE");
        System.out.println("===================================");
        
        demonstrateFactory();
        
        System.out.println("\n=== WHAT YOU LEARNED ===");
        System.out.println("- Factory creates objects without specifying exact class");
        System.out.println("- Client asks Factory, doesn't use 'new' directly");
        System.out.println("- Easy to add new vehicle types");
        System.out.println("- Code is flexible and maintainable");
        
        System.out.println("\n=== FACTORY PATTERN IDENTIFICATION ===");
        System.out.println("HOW TO RECOGNIZE FACTORY PATTERN:");
        System.out.println("1. A method that returns interface/base class type");
        System.out.println("2. Method decides which concrete class to create");
        System.out.println("3. Usually named createXXX() or getXXX()");
        System.out.println("4. Takes parameter to decide what to create");
        
        System.out.println("\nINTERVIEW READY!");
        System.out.println("You can now explain and code Factory pattern!");
    }
}
