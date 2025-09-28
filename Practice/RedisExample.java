import java.util.HashMap;
import java.util.Map;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

/**
 * Redis Examples and Use Cases
 * 
 * This file demonstrates common Redis operations and explains where Redis is used in modern applications
 */
public class RedisExample {

    public static void main(String[] args) {
        System.out.println("Redis Example - Common Operations and Use Cases");
        
        // Normally, you would connect to an actual Redis server
        // For this example, we'll show the code but comment it out
        
        /*
        // Creating a connection pool
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(10);
        poolConfig.setMaxIdle(5);
        poolConfig.setMinIdle(1);
        
        try (JedisPool jedisPool = new JedisPool(poolConfig, "localhost", 6379);
             Jedis jedis = jedisPool.getResource()) {
            
            // Basic Key-Value Operations
            jedis.set("user:1000", "John Doe");
            String userName = jedis.get("user:1000");
            System.out.println("Retrieved user: " + userName);
            
            // Setting with expiration (TTL - Time To Live)
            jedis.setex("session:123456", 3600, "user:1000"); // Expires in 1 hour
            
            // Hash operations (storing object fields)
            jedis.hset("user:1000:details", "email", "john@example.com");
            jedis.hset("user:1000:details", "phone", "123-456-7890");
            jedis.hset("user:1000:details", "country", "USA");
            
            Map<String, String> userDetails = jedis.hgetAll("user:1000:details");
            System.out.println("User details: " + userDetails);
            
            // List operations
            jedis.lpush("notifications:1000", "New friend request");
            jedis.lpush("notifications:1000", "New message");
            jedis.lpush("notifications:1000", "Payment received");
            
            // Get all notifications
            System.out.println("Notifications: " + jedis.lrange("notifications:1000", 0, -1));
            
            // Increment counter (useful for views, likes, etc.)
            jedis.incr("product:5678:views");
            System.out.println("Product view count: " + jedis.get("product:5678:views"));
            
            // Pub/Sub messaging
            // In a real scenario, this would be in separate applications
            // Publisher
            jedis.publish("user-activity", "User 1000 logged in");
            
            // Subscriber would be in a separate thread/application:
            // jedisSubscriber.subscribe(new JedisPubSub() {
            //     @Override
            //     public void onMessage(String channel, String message) {
            //         System.out.println("Received message: " + message);
            //     }
            // }, "user-activity");
            
        } catch (Exception e) {
            System.out.println("Redis connection failed: " + e.getMessage());
        }
        */
        
        // For demonstration, we'll simulate Redis with a HashMap
        demonstrateRedisConcepts();
    }
    
    private static void demonstrateRedisConcepts() {
        // Simulating Redis with a HashMap for demonstration
        Map<String, Object> redisSimulator = new HashMap<>();
        
        System.out.println("\n===== REDIS COMMON USE CASES =====");
        
        // 1. Caching
        System.out.println("\n--- Caching Example ---");
        String cacheKey = "user:profile:1000";
        
        // Check if data exists in cache
        if (!redisSimulator.containsKey(cacheKey)) {
            System.out.println("Cache miss! Fetching data from database...");
            
            // Simulate expensive database operation
            Map<String, String> userProfile = fetchUserProfileFromDB(1000);
            
            // Store in cache
            redisSimulator.put(cacheKey, userProfile);
            System.out.println("Data stored in cache");
        } else {
            System.out.println("Cache hit! Using data from Redis");
        }
        
        System.out.println("User profile: " + redisSimulator.get(cacheKey));
        
        // 2. Session Storage
        System.out.println("\n--- Session Storage Example ---");
        String sessionKey = "session:ABCDEF123456";
        Map<String, String> sessionData = new HashMap<>();
        sessionData.put("userId", "1000");
        sessionData.put("loginTime", "2023-09-22T10:30:00Z");
        sessionData.put("permissions", "read,write,admin");
        
        redisSimulator.put(sessionKey, sessionData);
        System.out.println("Session stored: " + sessionKey);
        System.out.println("Session data: " + redisSimulator.get(sessionKey));
        
        // 3. Rate Limiting
        System.out.println("\n--- Rate Limiting Example ---");
        String rateLimitKey = "ratelimit:api:user:1000";
        Integer requestCount = (Integer) redisSimulator.getOrDefault(rateLimitKey, 0);
        
        // Increment request count
        requestCount++;
        redisSimulator.put(rateLimitKey, requestCount);
        
        System.out.println("API request count: " + requestCount);
        System.out.println(requestCount > 5 ? "Rate limit exceeded!" : "Request allowed");
        
        // 4. Leaderboard
        System.out.println("\n--- Leaderboard Example ---");
        Map<String, Integer> leaderboard = new HashMap<>();
        leaderboard.put("player:1001", 2500);
        leaderboard.put("player:1002", 3200);
        leaderboard.put("player:1003", 1800);
        leaderboard.put("player:1004", 4100);
        
        redisSimulator.put("game:leaderboard", leaderboard);
        
        // In Redis, this would be implemented using Sorted Sets
        System.out.println("Game leaderboard: " + leaderboard);
    }
    
    // Simulate database operation
    private static Map<String, String> fetchUserProfileFromDB(int userId) {
        // In real world, this would query a database
        Map<String, String> profile = new HashMap<>();
        profile.put("name", "John Doe");
        profile.put("email", "john@example.com");
        profile.put("country", "USA");
        return profile;
    }
}

/* 
 * ===== WHERE REDIS IS USED =====
 * 
 * 1. Caching Layer
 *    - Database query results
 *    - API responses
 *    - Computed values
 *    - Page rendering data
 * 
 * 2. Session Management
 *    - Web application sessions
 *    - Authentication tokens
 *    - Single sign-on solutions
 * 
 * 3. Real-time Analytics
 *    - Counters and statistics
 *    - Leaderboards
 *    - Real-time dashboards
 * 
 * 4. Message Broker / Pub-Sub
 *    - Chat applications
 *    - Notification systems
 *    - Event distribution
 * 
 * 5. Rate Limiting
 *    - API throttling
 *    - Prevent brute force attacks
 *    - Limit resource consumption
 * 
 * 6. Job Queues
 *    - Task scheduling
 *    - Distributed work management
 *    - Background processing
 * 
 * 7. Geospatial Data
 *    - Location-based apps
 *    - Nearby places search
 *    - Ride-sharing services
 * 
 * 8. Gaming Applications
 *    - Leaderboards
 *    - Real-time player data
 *    - Game state management
 * 
 * 9. E-commerce
 *    - Shopping carts
 *    - Product inventories
 *    - Flash sales management
 * 
 * 10. Social Media
 *     - Feed aggregation
 *     - Trending topics
 *     - Like/view counters
 */
