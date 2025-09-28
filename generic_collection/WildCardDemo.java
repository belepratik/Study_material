package generic_collection;

import java.util.List;

public class WildCardDemo {
    
    public static void displayData(List<?> l){
        for(Object i : l){
            System.out.print(" " + i + " ");
        }
    }

    public static void main(String[] args) {
        List<Integer> intList = List.of(1, 2, 3, 4, 5);
        List<Double> doubleList = List.of(1.1, 2.2, 3.3, 4.4, 5.5);
        List<String> stringList = List.of("Apple", "Banana", "Cherry");
        
        displayData(intList);
        displayData(doubleList);
        displayData(stringList);
    }
}
