package Misc;

import java.util.Arrays;
import java.util.List;

public class Stream1 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> nn = numbers.stream()
                                      .map(n -> n * n) // Square each number
                                      .toList();
        System.out.println(nn); // Output: [1, 4, 9, 16, 25]

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eva");
        //Use Stream API to find the length of the longest name in the list
        int maxLength = names.stream()
                             .mapToInt(String::length)
                             .max()
                             .orElse(0);    
                               System.out.println("Longest name: " + maxLength); // Output: 7

        List<String> sentences = Arrays.asList(
            "Java Stream API provides a fluent interface for processing sequences of elements.",
                "It supports functional-style operations on streams of elements, such as map-reduce transformations.",
                "In this exercise, you need to count the total number of words in all sentences."
        );
        // Write your code here
        //Use Stream API to count the total number of distinct words (case-insensitive) in all the sentences output here is 37
        long totalDistinctWords = sentences.stream()
                                           .flatMap(sentence -> Arrays.stream(sentence.toLowerCase()
                                            .replaceAll("[.,;:]", "")  // Remove punctuation
                                            .split("\\s+")))           // Split by whitespace
                                            .distinct()                    // Keep only distinct words
                                            .count();                      // Count them

        // Use Stream API to count the total number of distinct words (case-insensitive) in all the sentences
long totalDistinctWords1 = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.toLowerCase()
        .replaceAll("[^a-zA-Z0-9\\s-]", "") // Remove all punctuation except hyphens
        .split("\\s+")))                    // Split by whitespace
    .distinct()                             // Keep only distinct words
    .peek(System.out::println)              // Optional: print each distinct word to verify
    .count();                               // Count them

System.out.println("Total distinct words: " + totalDistinctWords);                                    

System.out.println("Total distinct words: " + totalDistinctWords1);
    }

}
