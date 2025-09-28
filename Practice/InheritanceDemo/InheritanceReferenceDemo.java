/**
 * This file demonstrates the different cases of reference types and object instantiation in Java inheritance
 * It explains the four possible combinations of reference type and object type:
 * 1. A a = new A();  // Parent reference, Parent object
 * 2. A a = new B();  // Parent reference, Child object
 * 3. B b = new A();  // Child reference, Parent object (invalid, requires explicit casting)
 * 4. B b = new B();  // Child reference, Child object
 */
public class InheritanceReferenceDemo {

    public static void main(String[] args) {
        System.out.println("=== UNDERSTANDING REFERENCE TYPES IN INHERITANCE ===\n");
        
        // CASE 1: Parent reference, Parent object
        System.out.println("CASE 1: Parent a = new Parent();");
        Parent parent1 = new Parent();
        System.out.println("Reference Type: Parent");
        System.out.println("Object Type: Parent");
        System.out.println("Method called: parent1.display()");
        parent1.display();  // Calls Parent's display
        System.out.println("Method called: parent1.commonMethod()");
        parent1.commonMethod(); // Calls Parent's commonMethod
        // parent1.childSpecificMethod(); // Error: method not available in Parent class
        System.out.println("Variable access: parent1.parentVar = " + parent1.parentVar);
        // System.out.println(parent1.childVar); // Error: variable not available in Parent class
        
        System.out.println("\n-----------------------------------------\n");
        
        // CASE 2: Parent reference, Child object
        System.out.println("CASE 2: Parent a = new Child();");
        Parent parent2 = new Child();
        System.out.println("Reference Type: Parent");
        System.out.println("Object Type: Child");
        System.out.println("Method called: parent2.display()");
        parent2.display();  // Calls Child's display (polymorphism)
        System.out.println("Method called: parent2.commonMethod()");
        parent2.commonMethod(); // Calls Child's commonMethod (polymorphism)
        // parent2.childSpecificMethod(); // Error: method not available in Parent reference type
        System.out.println("Variable access: parent2.parentVar = " + parent2.parentVar); // Access Parent variable
        // System.out.println(parent2.childVar); // Error: variable not available in Parent reference
        
        System.out.println("\n-----------------------------------------\n");
        
        // CASE 3: Child reference, Parent object (invalid without casting)
        System.out.println("CASE 3: Child b = new Parent(); // Invalid without explicit casting");
        // Child child1 = new Parent(); // Compilation error
        System.out.println("This case causes a compilation error: 'incompatible types'");
        System.out.println("You could force it with casting, but it would cause runtime errors:");
        try {
            System.out.println("Child child1 = (Child)new Parent(); // Runtime error");
            Child child1 = (Child)new Parent(); // This will compile but fail at runtime
        } catch (ClassCastException e) {
            System.out.println("Exception caught: " + e.getClass().getSimpleName());
            System.out.println("Message: A Parent cannot be cast to a Child type");
            System.out.println("This is because a Parent doesn't have all the properties of a Child");
        }
        
        System.out.println("\n-----------------------------------------\n");
        
        // CASE 4: Child reference, Child object
        System.out.println("CASE 4: Child b = new Child();");
        Child child2 = new Child();
        System.out.println("Reference Type: Child");
        System.out.println("Object Type: Child");
        System.out.println("Method called: child2.display()");
        child2.display(); // Calls Child's display
        System.out.println("Method called: child2.commonMethod()");
        child2.commonMethod(); // Calls Child's commonMethod
        System.out.println("Method called: child2.childSpecificMethod()");
        child2.childSpecificMethod(); // Calls Child's specific method
        System.out.println("Variable access: child2.parentVar = " + child2.parentVar); // Inherited from Parent
        System.out.println("Variable access: child2.childVar = " + child2.childVar); // Child's own variable
        
        System.out.println("\n-----------------------------------------\n");
        
        // SPECIAL CASE: Casting a Parent reference that points to Child object
        System.out.println("SPECIAL CASE: Casting Parent reference to Child reference");
        Parent parent3 = new Child(); // Similar to Case 2
        System.out.println("Object is Child, Reference is Parent");
        // We can safely cast to Child because the actual object is a Child
        Child child3 = (Child)parent3;
        System.out.println("After casting: Child child3 = (Child)parent3;");
        System.out.println("Now child3 can access Child-specific methods:");
        child3.childSpecificMethod();
        System.out.println("Variable access: child3.childVar = " + child3.childVar);
        
        System.out.println("\n=== CONCLUSION ===");
        System.out.println("1. The reference type determines what methods and variables you can ACCESS");
        System.out.println("2. The actual object type determines which method IMPLEMENTATION is executed");
        System.out.println("3. For overridden methods, the object's implementation is called (polymorphism)");
        System.out.println("4. For variables, the reference type determines which variable is accessed (no polymorphism for variables)");
    }
}

// Parent class
class Parent {
    public String parentVar = "Parent Variable";
    
    public void display() {
        System.out.println("  Parent display() method");
    }
    
    public void commonMethod() {
        System.out.println("  Parent commonMethod() implementation");
    }
}

// Child class inherits from Parent
class Child extends Parent {
    public String childVar = "Child Variable";
    
    // Override parent's method
    @Override
    public void display() {
        System.out.println("  Child display() method");
    }
    
    // Override parent's method
    @Override
    public void commonMethod() {
        System.out.println("  Child commonMethod() implementation");
    }
    
    // Child-specific method
    public void childSpecificMethod() {
        System.out.println("  Child-specific method (not in Parent)");
    }
}
