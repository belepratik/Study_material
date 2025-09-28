import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class demo1 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("hello", "world","Java", "is", "awesome","is", "aws", "Witt");
        // Using Java 8 Stream API to filter words containing 'o'
        List<String> result = words.stream()
            .filter(word -> word.contains("o"))
            .collect(Collectors.toList());

        System.out.println("Answer 1");    
        System.out.println(result);    

         Map<Integer, List<String>> GrpByLength = words.stream()
                                                .distinct()     
											   .collect(Collectors.groupingBy(String::length));

         System.out.println("Answer 2");                                          
         System.out.println(GrpByLength);          
         
         Map<Character, List<String>> GrpBychar = words.stream().collect(Collectors.groupingBy(name -> name.charAt(0)));	
         System.out.println("Answer 3");    
         System.out.println(GrpBychar);	

         //frequency
         Map<Character,Long> grpByFre = words.stream()
                                             .flatMap(word -> word.chars().mapToObj(c-> (char)c))
                                             .collect(Collectors.groupingBy(c->c, Collectors.counting()));
         System.out.println("Answer 4");    
         System.out.println(grpByFre);

         List<Integer> num = Arrays.asList(12,23,54,1,24,56,67,87,11);
         //return 2nd highest number using stream
         Integer secondHighest = num.stream()
                                     .sorted(Comparator.reverseOrder())
                                     .distinct()
                                     .skip(1)
                                     .findFirst()
                                     .orElse(null);
         System.out.println("Answer 5");
         System.out.println(secondHighest);

         List<Integer> evenOdd = num.stream()
                                    .filter(a -> {
                                        if (a % 2 == 0) {
                                            System.out.print(" even = " + a);
                                            return true;
                                        } else {
                                            System.out.print(" odd = " + a);
                                            return true;
                                        }
                                    }).toList();

            System.out.println("Answer 7");                        
            System.out.println(evenOdd);



         //i want output like  
         //List<String> words = Arrays.asList("hello", "world","Java", "is", "awesome","is", "aws", "Witt");
         //h=5, w=5, j=4 and so on

        Map<Character, Integer> firstLetterToLength = words.stream()
                                                            .collect(Collectors.toMap(
                                                            word -> Character.toLowerCase(word.charAt(0)), // Key: first letter (lowercase)
                                                            String::length,                                // Value: word length
                                                            (existing, replacement) -> existing            // If duplicate keys, keep the first one
                                                            ));
    System.out.println("Answer 6");
    System.out.println(firstLetterToLength);

    }
}
