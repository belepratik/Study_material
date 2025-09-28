package misc;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        
        // Adding elements to the queue
        queue.add(10);
        queue.add(20);
        queue.add(30);
        
        System.out.println("Queue: " + queue);
        
        // Removing elements from the queue
        int firstElement = queue.remove();
        System.out.println("Removed Element: " + firstElement);
        System.out.println("Queue after remove: " + queue);
        
        // Peeking the front element
        int peekElement = queue.peek();
        System.out.println("Front Element: " + peekElement);
        
        // Checking if the queue is empty
        boolean isEmpty = queue.isEmpty();
        System.out.println("Is queue empty? " + isEmpty);
    }
}
