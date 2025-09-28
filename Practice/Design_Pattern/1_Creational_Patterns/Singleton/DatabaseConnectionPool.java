/**
 * This class represents a pool of database connections.
 * Singleton pattern ensures we only have ONE pool in our entire application!
 * Think of it like having only one swimming pool that everyone must share.
 */
public class DatabaseConnectionPool {
    // This is our single instance - like having just one swimming pool
    private static DatabaseConnectionPool instance;
    
    // This counts how many people are currently in our pool
    private int activeConnections;
    // This is the maximum number of people allowed in our pool at once
    private final int MAX_CONNECTIONS = 10;
    
    // Private constructor - this is like having a secret door that only we can use
    private DatabaseConnectionPool() {
        this.activeConnections = 0;
        System.out.println("*** Creating our one and only swimming pool (Database Connection Pool)! ***");
    }
    
    /**
     * This is how everyone gets access to our one pool
     * It's like having a special key that everyone must use to enter
     */
    public static DatabaseConnectionPool getInstance() {
        if (instance == null) {
            // This is like a lock on the door - only one person can enter at a time
            synchronized (DatabaseConnectionPool.class) {
                if (instance == null) {
                    instance = new DatabaseConnectionPool();
                }
            }
        }
        return instance;
    }
    
    /**
     * This is like asking permission to jump into the pool
     */
    public synchronized boolean getConnection() {
        if (activeConnections < MAX_CONNECTIONS) {
            activeConnections++;
            System.out.println("[POOL STATUS] Active connections: " + activeConnections + "/" + MAX_CONNECTIONS);
            return true;
        }
        System.out.println("[POOL STATUS] Pool is FULL! (" + MAX_CONNECTIONS + "/" + MAX_CONNECTIONS + ")");
        return false;
    }
    
    /**
     * This is like getting out of the pool when you're done swimming
     */
    public synchronized void releaseConnection() {
        if (activeConnections > 0) {
            activeConnections--;
            System.out.println("[POOL STATUS] Connections after release: " + activeConnections + "/" + MAX_CONNECTIONS);
        }
    }
    
    /**
     * This tells us how many people are currently in the pool
     */
    public int getActiveConnectionsCount() {
        return activeConnections;
    }
}
