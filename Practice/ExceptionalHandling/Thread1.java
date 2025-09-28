package ExceptionalHandling;

class Printer {
    private int number = 1;
    private final int max = 10;

    public synchronized void print(int threadId) {
        while (number <= max) {
            if ((number - 1) % 3 == threadId) {
                System.out.println("THREAD-" + (threadId + 1) + " : " + number);
                number++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}

public class Thread1 {
    public static void main(String[] args) {
        Printer printer = new Printer();

        Runnable task1 = () -> printer.print(0);
        Runnable task2 = () -> printer.print(1);
        Runnable task3 = () -> printer.print(2);

        // task1.run();
        // task2.run();
        // task3.run();
        new Thread(task1).start();
        new Thread(task2).start();
        new Thread(task3).start();
    }
}
