package ExceptionalHandling;

import java.util.*;

public class MergeExample {
    public static void main(String[] args) {
        // HashMap merge() example
        HashMap<String, Integer> scoreMap = new HashMap<>();
        
        // Initial scores
        scoreMap.put("Alice", 85);
        scoreMap.put("Bob", 90);
        scoreMap.put("Charlie", 78);
        
        System.out.println("Initial scores: " + scoreMap);
        
        // Using merge() to add bonus points
        // If key exists: merge(key, value, function) applies the function
        // If key doesn't exist: just puts the value
        
        scoreMap.merge("Alice", 10, (oldScore, bonus) -> oldScore + bonus);  // 85 + 10 = 95
        scoreMap.merge("Bob", 5, Integer::sum);                              // 90 + 5 = 95  
        scoreMap.merge("David", 88, Integer::sum);                           // New entry: 88
        
        System.out.println("After merge: " + scoreMap);
        
        // Another example: Counting occurrences
        HashMap<String, Integer> wordCount = new HashMap<>();
        String[] words = {"java", "python", "java", "javascript", "java", "python"};
        
        for (String word : words) {
            wordCount.merge(word, 1, Integer::sum);  // If exists: add 1, if new: set to 1
        }
        
        System.out.println("Word count: " + wordCount);
    }
}
