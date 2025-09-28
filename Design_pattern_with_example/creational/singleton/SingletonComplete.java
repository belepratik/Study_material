/**
 * COMPLETE SINGLETON PATTERN - SIMPLIFIED VERSION
 * 
 * This ONE file contains everything you need to know about Singleton!
 * 
 * INTERVIEW KEY POINTS:
 * 1. Only ONE instance can exist
 * 2. Private constructor (no 'new' allowed)
 * 3. Static getInstance() method
 * 4. Thread-safe implementation
 */
public class SingletonComplete {
    
    // STEP 1: Single instance variable (volatile for thread safety)
    private static volatile SingletonComplete instance = null;
    
    // STEP 2: Private constructor - prevents creating objects with 'new'
    private SingletonComplete() {
        System.out.println("[CREATE] Singleton instance created!");
        System.out.println("Hash code: " + this.hashCode());
    }
    
    // STEP 3: Public method to get the instance (Thread-Safe)
    public static SingletonComplete getInstance() {
        if (instance == null) { // First check
            synchronized (SingletonComplete.class) { // Lock for thread safety
                if (instance == null) { // Second check inside lock
                    System.out.println("[NEW] Creating first instance...");
                    instance = new SingletonComplete();
                } else {
                    System.out.println("[EXISTS] Instance already created inside lock");
                }
            }
        } else {
            System.out.println("[REUSE] Using existing instance");
        }
        return instance;
    }
    
    // Business methods
    public void doWork() {
        System.out.println("[WORK] Singleton doing work! Hash: " + this.hashCode());
    }
    
    public void showInfo() {
        System.out.println("[INFO] I am the ONE and ONLY instance!");
        System.out.println("       My hash code is: " + this.hashCode());
    }
    
    // DEMO METHOD - Shows how singleton works
    public static void demonstrateSingleton() {
        System.out.println("\n=== SINGLETON DEMONSTRATION ===");
        
        // Try to get instance multiple times
        System.out.println("\n1. Getting first instance:");
        SingletonComplete obj1 = SingletonComplete.getInstance();
        obj1.showInfo();
        
        System.out.println("\n2. Getting second instance:");
        SingletonComplete obj2 = SingletonComplete.getInstance();
        obj2.showInfo();
        
        System.out.println("\n3. Getting third instance:");
        SingletonComplete obj3 = SingletonComplete.getInstance();
        obj3.showInfo();
        
        // Proof they are all the same object
        System.out.println("\n=== PROOF THEY ARE SAME ===");
        System.out.println("obj1 == obj2? " + (obj1 == obj2));
        System.out.println("obj2 == obj3? " + (obj2 == obj3));
        System.out.println("obj1 == obj3? " + (obj1 == obj3));
        
        System.out.println("\n=== ALL DOING WORK ===");
        obj1.doWork();
        obj2.doWork();
        obj3.doWork();
        
        System.out.println("\nRESULT: Only ONE object was created, but we have 3 references to it!");
    }
    
    // Main method to run the demo
    public static void main(String[] args) {
        System.out.println("SINGLETON PATTERN - COMPLETE EXAMPLE");
        System.out.println("=======================================");
        
        demonstrateSingleton();
        
        System.out.println("\nWHAT YOU LEARNED:");
        System.out.println("- Private constructor prevents 'new' keyword");
        System.out.println("- getInstance() is the ONLY way to get object");
        System.out.println("- Same instance returned every time");
        System.out.println("- Thread-safe with synchronized block");
        System.out.println("- Memory efficient - only one object exists");
        
        System.out.println("\nINTERVIEW READY!");
        System.out.println("You can now explain and code Singleton pattern!");
    }
}
