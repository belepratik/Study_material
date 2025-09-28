
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ex3 {
    public static void main(String[] args) {
        //given input List<Integer> num = Arrays.asList("1,2,3,2,4,5,1");
        //output i want the 2nd repetative number

        List<Integer> num = Arrays.asList(1,3,2,2,3,4,5,1);
        // Set<Integer> seen = new HashSet<>();
        // for (Integer n : num) {
        //     if (!seen.add(n)) {
        //         System.out.println(n);
        //         break;
        //     }
        // }


        Integer firstDuplicate = num.stream()
    .filter(new java.util.function.Predicate<Integer>() {
        Set<Integer> seen = new HashSet<>();
        public boolean test(Integer n) {
            return !seen.add(n);
        }
    })
    .findFirst()
    .orElse(null);

System.out.println(firstDuplicate);
    }
}
