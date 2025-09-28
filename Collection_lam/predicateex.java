package Collection_lam;

import java.util.function.Predicate;

public class predicateex {
    public static void main(String[] args) {
        int salary = 3000;
        //now using predicate

        Predicate<Integer> p = (sal) -> sal > 2000;
        System.out.println(p.test(salary));

        boolean result = salaryCheck(salary);
        System.out.println(result);        
}
        
     private static boolean salaryCheck(int salary) {
        if(salary > 2000) {
            return true;
        } else {
            return false;
        }
    }
}


