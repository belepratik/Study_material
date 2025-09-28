package ExceptionalHandling;

public class myattm {
     static synchronized class Addition1 {
        static int i =0;
        public void print1(int ID){
            while(i<10){
                if(i%3==ID-1){
                    System.out.println("THREAD-"+ID+" : "+(i+1) + " " + Thread.currentThread().getName());
                    i++;
                    // notifyAll();
                }
                else{
                    try {
                        Thread.sleep(100);
                        // wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }       
        }
    }
    public static void main(String[] args) {
        Addition1 a = new Addition1();
        Runnable task1 = () -> a.print1(1);  // ✅ CORRECT
        Runnable task2 = () -> a.print1(2); 
        Runnable task3 = () -> a.print1(3); 

        // Runnable task2 = a::print1(2);
        // Runnable task3 = a::print1(3);
        // task1.run();
        // task2.run();
        // task3.run();
        new Thread(task1).start();
        new Thread(task2).start();
        new Thread(task3).start();
    }
    
}
