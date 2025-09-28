package ExceptionalHandling;

// Class that handles the printing logic with thread synchronization
class Printer {
    // Counter to track current number to be printed (starts at 1)
    private int number = 1;
    
    // Maximum number to print (constant set to 10)
    private final int max = 10;

    // Synchronized method ensures only one thread can execute this method at a time
    // threadId: 0 for Thread-1, 1 for Thread-2, 2 for Thread-3
    public synchronized void print(int threadId) {
        
        // Continue loop while we haven't reached the maximum number
        while (number <= max) {
            
            // Check if it's this thread's turn to print
            // Formula: (number-1) % 3 gives 0,1,2,0,1,2... pattern
            // For number=1: (1-1)%3 = 0 → Thread-1's turn (threadId=0)
            // For number=2: (2-1)%3 = 1 → Thread-2's turn (threadId=1)
            // For number=3: (3-1)%3 = 2 → Thread-3's turn (threadId=2)
            // For number=4: (4-1)%3 = 0 → Thread-1's turn again, and so on...
            if ((number - 1) % 3 == threadId) {
                
                // It's this thread's turn - print the number
                // threadId+1 converts 0→1, 1→2, 2→3 for display
                System.out.println("THREAD-" + (threadId + 1) + " : " + number);
                
                // Increment to next number for next iteration
                number++;
                
                // Wake up all waiting threads so they can check if it's their turn
                notifyAll();
                
            } else {
                // It's not this thread's turn
                try {
                    // Put this thread to sleep until notified by another thread
                    // This prevents busy waiting and saves CPU cycles
                    wait();
                } catch (InterruptedException e) {
                    // If thread is interrupted while waiting, restore interrupt status
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}

// Main class containing the application entry point
public class Thread1 {
    
    // Main method - program execution starts here
    public static void main(String[] args) {
        
        // Create a shared Printer object that all threads will use
        Printer printer = new Printer();

        // Create lambda expressions (Runnable tasks) for each thread
        // Each task calls printer.print() with different threadId
        Runnable task1 = () -> printer.print(0);  // Thread-1 task (threadId = 0)
        Runnable task2 = () -> printer.print(1);  // Thread-2 task (threadId = 1) 
        Runnable task3 = () -> printer.print(2);  // Thread-3 task (threadId = 2)

        // Create and start three threads, each executing their respective task
        new Thread(task1).start();  // Start Thread-1
        new Thread(task2).start();  // Start Thread-2
        new Thread(task3).start();  // Start Thread-3
        
        // Note: No join() calls here, so main thread may exit before worker threads finish
        // Worker threads will continue running until they complete their tasks
    }
}
