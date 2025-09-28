

/**
 * This is our playground to test our swimming pool (Database Connection Pool)!
 */
public class SingletonDemo {
    public static void main(String[] args) {
        System.out.println("=== Testing Singleton Pattern with Connection Pool ===");
        
        // Create three threads trying to use the same pool
        Thread[] users = {
            new Thread(() -> simulateConnections("User-1")),
            new Thread(() -> simulateConnections("User-2")),
            new Thread(() -> simulateConnections("User-3"))
        };

        // Start all threads
        for (Thread user : users) {
            user.start();
        }
    }

    private static void simulateConnections(String userName) {
        DatabaseConnectionPool pool = DatabaseConnectionPool.getInstance();
        
        // Each user tries to get 3 connections
        for (int i = 0; i < 3; i++) {
            System.out.println(userName + ": Requesting connection");
            
            if (pool.getConnection()) {
                try {
                    Thread.sleep(1000); // Simulate some work
                    pool.releaseConnection();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            try {
                Thread.sleep(500); // Small pause between attempts
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
            
            // Take a little break before trying again
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
