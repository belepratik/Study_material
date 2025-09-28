package ExceptionalHandling;

/**
 * Program to print sequence of numbers up to N using 3 threads
 * Each thread prints numbers in a round-robin fashion
 */
public class Thread2 {
    private static int counter = 1;
    private static int N = 10;
    private static int turn = 1; // Which thread's turn (1, 2, or 3)
    private static final Object lock = new Object();
    
    static class NumberPrinter implements Runnable {
        private int threadId;
        
        public NumberPrinter(int threadId) {
            this.threadId = threadId;
        }
        
        @Override
        public void run() {
            while (counter <= N) {
                synchronized (lock) {
                    // Wait until it's this thread's turn
                    while (turn != threadId && counter <= N) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    
                    // If counter exceeds N, exit
                    if (counter > N) {
                        lock.notifyAll();
                        break;
                    }
                    
                    // Print the number with thread name
                    System.out.println("THREAD-" + threadId + " : " + counter);
                    counter++;
                    
                    // Move to next thread's turn (circular: 1->2->3->1)
                    turn = (turn % 3) + 1;
                    
                    // Notify all waiting threads
                    lock.notifyAll();
                }
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Printing numbers 1 to " + N + " using 3 threads:");
        System.out.println();
        
        // Create 3 threads
        Thread thread1 = new Thread(new NumberPrinter(1), "Thread-1");
        Thread thread2 = new Thread(new NumberPrinter(2), "Thread-2");
        Thread thread3 = new Thread(new NumberPrinter(3), "Thread-3");
        
        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();
        
        // Wait for all threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("\nAll threads completed!");
    }
}
