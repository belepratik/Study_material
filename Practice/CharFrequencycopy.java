import java.util.*;
import java.util.stream.*;

public class CharFrequencycopy {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("My Name is pratik Bele");

// Simple approach using String.join() first
Map<Character, Long> charCount = words.stream()
    .collect(Collectors.joining())  // Join all strings
    .chars()                        // Convert to char stream
    .mapToObj(ch -> (char)ch)      // Convert int to Character
    .collect(Collectors.groupingBy(
        ch -> ch,                   // Key is the character
        Collectors.counting()       // Value is the count
    ));

// Print in a more readable format
charCount.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}
