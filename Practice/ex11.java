
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ex11 {

    static class Student {
        private Integer id;
        private String name;
        public Student(Integer id, String name) {
            this.id = id;
            this.name = name;
        }
        
        public Integer getId() {
            return id;
        }
        
        public String getName() {
            return name;
        }
    }
    
    public static void main(String args[]) {
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1, "Krisha"));
        studentList.add(new Student(2, "Aarya"));
        studentList.add(new Student(3, "Tisha"));
        studentList.add(new Student(3, "Ishana"));
        
        // Initialize the map and populate it from the list
        Map<Integer, String> studentMap = new HashMap<>();
        for (Student student : studentList) {
            studentMap.put(student.getId(), student.getName());
        }
        
        System.out.println("=== Starting Stream Operations ===");
        
        // Print the original list for reference
        System.out.println("\nOriginal Student List:");
        studentList.forEach(s -> System.out.println("ID: " + s.getId() + ", Name: " + s.getName()));
        
        // Create map with stream, breaking it down with peek() to see each step
        Map<Integer, String> StudentMap = studentList.stream()
            .peek(s -> System.out.println("\nProcessing: ID=" + s.getId() + ", Name=" + s.getName()))
            .peek(s -> System.out.println("  → Key will be: " + s.getId()))
            .peek(s -> System.out.println("  → Value will be: " + s.getName()))
            .collect(Collectors.toMap(
                Student::getId,
                Student::getName,
                (name1, name2) -> {
                    System.out.println("  → DUPLICATE KEY FOUND! Keeping: " + name2 + " (replacing: " + name1 + ")");
                    return name2;
                },
                LinkedHashMap::new
            ));
            
        // Print the resulting map
        System.out.println("\n=== Final LinkedHashMap Result ===");
        StudentMap.forEach((x, y) -> System.out.println("Student ID: " + x + ", Student Name: " + y));
        
        // Print the original map too (created with the for loop)
        System.out.println("\n=== Original HashMap (without stream) ===");
        studentMap.forEach((x, y) -> System.out.println("Student ID: " + x + ", Student Name: " + y));
    }
}
