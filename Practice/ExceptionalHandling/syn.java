package ExceptionalHandling;

/**
 * Demonstrating Thread execution order and synchronization
 */

// First, let's show the original code that has unpredictable order
class CookingTask extends Thread {
    private String task;

    CookingTask(String task) {
        this.task = task;
    }

    // Original run method - NO GUARANTEED ORDER
    public void run() {
        System.out.println(task + " is being prepared by " + Thread.currentThread().getName());
    }
}

// Now let's create a synchronized version
class SynchronizedCookingTask extends Thread {
    private String task;
    // Static object to synchronize on - shared by all instances
    private static final Object lock = new Object();

    SynchronizedCookingTask(String task) {
        this.task = task;
    }

    // Synchronized run method - but this WON'T guarantee start order
    public synchronized void run() {
        System.out.println("[Synchronized] " + task + " is being prepared by " + Thread.currentThread().getName());
    }
}

// Better approach - Synchronize on a shared object
class OrderedCookingTask extends Thread {
    private String task;
    private static final Object lock = new Object();

    OrderedCookingTask(String task) {
        this.task = task;
    }

    public void run() {
        // Synchronize on shared object
        synchronized(lock) {
            System.out.println("[Ordered] " + task + " is being prepared by " + Thread.currentThread().getName());
            
            // Add some work to see the effect better
            try {
                Thread.sleep(100); // Simulate cooking time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class syn {
    public static void main(String[] args) {
        System.out.println("=== THREAD EXECUTION ORDER DEMO ===\n");
        
        // 1. Original code - UNPREDICTABLE ORDER
        System.out.println("1. Original Code (Unpredictable Order):");
        Thread t1 = new CookingTask("Pasta");
        Thread t2 = new CookingTask("Salad");
        Thread t3 = new CookingTask("Dessert");
        Thread t4 = new CookingTask("Rice");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        
        // Wait for all threads to complete
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // 2. Synchronized run() method - STILL WON'T GUARANTEE START ORDER
        System.out.println("2. Synchronized run() method (Still unpredictable start order):");
        Thread st1 = new SynchronizedCookingTask("Pasta");
        Thread st2 = new SynchronizedCookingTask("Salad");
        Thread st3 = new SynchronizedCookingTask("Dessert");
        Thread st4 = new SynchronizedCookingTask("Rice");

        st1.start();
        st2.start();
        st3.start();
        st4.start();
        
        try {
            st1.join();
            st2.join();
            st3.join();
            st4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // 3. Better approach - Synchronize on shared object
        System.out.println("3. Synchronized on shared object (Execution order controlled):");
        Thread ot1 = new OrderedCookingTask("Pasta");
        Thread ot2 = new OrderedCookingTask("Salad");
        Thread ot3 = new OrderedCookingTask("Dessert");
        Thread ot4 = new OrderedCookingTask("Rice");

        ot1.start();
        ot2.start();
        ot3.start();
        ot4.start();
        
        try {
            ot1.join();
            ot2.join();
            ot3.join();
            ot4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("\n=== EXPLANATION ===");
        System.out.println("• Original code: Thread execution order depends on OS scheduler");
        System.out.println("• synchronized run(): Each thread synchronizes on its OWN instance - no shared lock");
        System.out.println("• Shared object sync: All threads wait for the same lock - ensures sequential execution");
        System.out.println("• NOTE: Even with synchronization, START order may vary, but EXECUTION becomes sequential");
    }
}
