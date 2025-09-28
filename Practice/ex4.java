import java.util.*;
import java.util.stream.Collectors;

public class ex4 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("hello", "world");

        List<String> result = words.stream()
            .map(word -> word.split(""))  // Stream<String[]>
            .flatMap(Arrays::stream)      // Stream<String>
            .distinct()                   // Remove duplicates
            .collect(Collectors.toList());

        // Print the result
        System.out.println("Original words: " + words);
        System.out.println("Unique letters: " + result);
    }
}
