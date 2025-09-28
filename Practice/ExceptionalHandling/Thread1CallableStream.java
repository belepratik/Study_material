package ExceptionalHandling;

import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Printer {
    private int number = 1;
    private final int max = 10;

    public synchronized String print(int threadId) {
        StringBuilder result = new StringBuilder();
        while (number <= max) {
            if ((number - 1) % 3 == threadId) {
                String output = "THREAD-" + (threadId + 1) + " : " + number;
                System.out.println(output);
                result.append(output).append("\n");
                number++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        return result.toString();
    }
}

public class Thread1CallableStream {
    public static void main(String[] args) {
        Printer printer = new Printer();
        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            // Using streams to create and execute Callable tasks
            List<Future<String>> futures = IntStream.range(0, 3)
                .mapToObj(threadId -> (Callable<String>) () -> printer.print(threadId))
                .map(executor::submit)
                .collect(Collectors.toList());

            // Get all results using streams
            List<String> results = futures.stream()
                .map(future -> {
                    try {
                        return future.get();
                    } catch (InterruptedException | ExecutionException e) {
                        e.printStackTrace();
                        return "";
                    }
                })
                .collect(Collectors.toList());

            System.out.println("All tasks completed with streams!");
            
        } finally {
            executor.shutdown();
        }
    }
}