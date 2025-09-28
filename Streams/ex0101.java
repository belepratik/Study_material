package Streams;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ex0101 {
    private static final String URL = "https://api.example.com/data";
    private static final HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        Runnable task = () -> {
            try {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new URI(URL))
                        .GET()
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200) {
                    System.out.println("Data: " + response.body());
                } else {
                    System.out.println("Failed to fetch data. Status code: " + response.statusCode());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        // Schedule the task to run every 10 seconds
        scheduler.scheduleAtFixedRate(task, 0, 10, TimeUnit.SECONDS);
    }
}
