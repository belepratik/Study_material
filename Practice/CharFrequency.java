import java.util.*;
import java.util.stream.*;

public class CharFrequency {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("My Name is pratik Bele");

        List<String> words1 = Arrays.asList("Pratik", "Bele", "is", "my", "Name");

        Map<Character, Long> charCount = words.stream()
            .flatMap(word -> word.chars().mapToObj(c -> (char) c)) // break words into characters
            .filter(c-> c!=' ')
            .collect(Collectors.groupingBy(c -> c, Collectors.counting())); // count each character

        System.out.println(charCount);    

         charCount.forEach((k, v) -> System.out.println(k + ":" + v));
    }
}
