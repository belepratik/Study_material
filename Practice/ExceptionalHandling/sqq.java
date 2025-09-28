package ExceptionalHandling;

class CookingTask extends Thread {
    private String task;

    CookingTask(String task) {
        this.task = task;
    }

    public void run() {
        System.out.println(task + " is being prepared by " +
            Thread.currentThread().getName());
    }
}

public class sqq {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new CookingTask("Pasta");
        Thread t2 = new CookingTask("Salad");
        Thread t3 = new CookingTask("Dessert");
        Thread t4 = new CookingTask("Rice");

        t1.start();
        t1.join(); // Wait for t1 to finish

        t2.start();
        t2.join(); // Wait for t2 to finish

        t3.start();
        t3.join(); // Wait for t3 to finish

        t4.start();
        t4.join(); // Wait for t4 to finish
    }
}
