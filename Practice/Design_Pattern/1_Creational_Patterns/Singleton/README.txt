==========================================================
SINGLETON DESIGN PATTERN - Swimming Pool Example
==========================================================

What is Singleton Pattern?
-------------------------
The Singleton pattern ensures that a class has only ONE instance and provides a global point of access to that instance. It's like having only one swimming pool that everyone in the neighborhood must share!

Real-World Use Cases:
--------------------
1. Database Connection Pools
2. Configuration Managers
3. Logging Systems
4. Print Spoolers
5. Cache Managers

Our Example Explained:
---------------------
We created a "Swimming Pool" (DatabaseConnectionPool) to demonstrate how Singleton works:
- Only ONE pool can exist
- Maximum 10 people can swim at once
- People must get permission before entering
- People must notify when leaving
- Everyone shares the same pool

Key Components in Our Code:
-------------------------
1. DatabaseConnectionPool.java:
   - private static instance (our one and only pool)
   - private constructor (no one can create new pools)
   - public getInstance() method (the only way to access the pool)
   - getConnection() (asking to enter the pool)
   - releaseConnection() (leaving the pool)

2. SingletonDemo.java:
   - Creates three friends (Alice, Bob, Charlie)
   - Each friend tries to swim 4 times
   - Shows how they share the same pool

How to Run the Code:
-------------------
1. Open terminal in the Singleton folder
2. Compile both files:
   javac DatabaseConnectionPool.java
   javac SingletonDemo.java
3. Run the demo:
   java SingletonDemo

Expected Output Pattern:
----------------------
>> Person wants to jump in the pool    (Trying to enter)
YAY! You got a spot!                   (Successfully entered)
~~ Person is swimming                  (Using the pool)
<< Person is done swimming             (Finished using)
GOODBYE! Someone left the pool         (Released the connection)

Key Points to Remember:
---------------------
1. Singleton Pattern is used when you need EXACTLY ONE instance
2. The constructor must be private
3. getInstance() is the only way to get the instance
4. Must handle thread safety (our example uses synchronized)
5. No one can create new instances from outside the class

Common Interview Questions:
-------------------------
1. What is Singleton Pattern?
   Answer: Design pattern that ensures a class has only one instance and provides global access to it.

2. Why use Singleton?
   Answer: When exactly one object needs to coordinate actions across the system (like a connection pool).

3. How to make Singleton thread-safe?
   Answer: Use synchronized methods or double-checked locking (like in our example).

4. Disadvantages of Singleton?
   Answer: Can make code tightly coupled, harder to test, and might hide dependencies.

Best Practices:
--------------
1. Use Singleton sparingly - only when you truly need one instance
2. Consider using dependency injection instead
3. Make sure to handle thread safety
4. Consider using enum for simple Singletons
5. Document why you chose to use Singleton

Next Steps:
----------
Try modifying the code:
1. Change MAX_CONNECTIONS to see how it affects the program
2. Add more friends to see how the pool handles more users
3. Add methods to check if the pool is full
4. Add a timeout feature for waiting for connections

==========================================================

Coming Up Next:
--------------
- Factory Pattern (Creating objects without specifying exact class)
- Observer Pattern (Event handling and notifications)
- Builder Pattern (Building complex objects step by step)
- Strategy Pattern (Defining family of algorithms)

Stay tuned for more design pattern examples!


Output:

=== Testing Singleton Pattern with Connection Pool ===
*** Creating our one and only swimming pool (Database Connection Pool)! ***
User-2: Requesting connection
User-1: Requesting connection
User-3: Requesting connection
[POOL STATUS] Active connections: 1/10
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
*** Creating our one and only swimming pool (Database Connection Pool)! ***
User-2: Requesting connection
User-1: Requesting connection
User-3: Requesting connection
[POOL STATUS] Active connections: 1/10
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
User-3: Requesting connection
[POOL STATUS] Active connections: 1/10
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
User-2: Requesting connection
[POOL STATUS] Active connections: 1/10
User-1: Requesting connection
User-3: Requesting connection
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
[POOL STATUS] Active connections: 1/10
User-3: Requesting connection
[POOL STATUS] Active connections: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
[POOL STATUS] Active connections: 1/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10
User-2: Requesting connection
[POOL STATUS] Active connections: 1/10
User-3: Requesting connection
[POOL STATUS] Active connections: 2/10
User-1: Requesting connection
[POOL STATUS] Active connections: 3/10
[POOL STATUS] Connections after release: 2/10
[POOL STATUS] Connections after release: 1/10
[POOL STATUS] Connections after release: 0/10