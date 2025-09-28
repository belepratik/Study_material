package STRUCTURAL_PATTERN.Facade;

public class NetworkAccessFacade {
    
    private Comm comm = new Comm();
    private Cache cache = new Cache();
    private Convertor convertor = new Convertor();
    private Interceptor interceptor = new Interceptor();

    public void communicate(){
        // Sending data
        comm.send("Hello, World!");
        
        // Receiving data
        comm.receive("Hello from the other side!");

        // Caching data
        cache.cache();

        // Converting data to JSON
        convertor.convert();

        // Intercepting messages
        interceptor.intercept();

    }
}
