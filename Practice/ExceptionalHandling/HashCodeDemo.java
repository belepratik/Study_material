package ExceptionalHandling;

import java.util.*;

class Student {
    public int id;
    public String name;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean equals(Object o) {
        if (o instanceof Student) {
            Student s = (Student) o;
            return s.id == this.id;
        }
        return false;
    }

    public String toString() {
        return "Student: " + this.name + "(ID:" + this.id + ")";
    }
}

public class HashCodeDemo {
    public static void main(String[] args) {
        System.out.println("=== HashSet Example ===");
        HashSet<Student> studentSet = new HashSet<>();
        
        Student st1 = new Student("Alice", 1);
        Student st2 = new Student("Bob", 2);
        Student st3 = new Student("Charlie", 3);

        studentSet.add(st1);
        studentSet.add(st2);
        studentSet.add(st3);

        System.out.println("Initial size: " + studentSet.size()); // 3
        System.out.println("Students: " + studentSet);
        
        // Method 1: Remove and re-add to get proper behavior
        studentSet.remove(st1);  // Remove Alice(ID:1)
        st1.id = 2;             // Change Alice's ID to 2 (same as Bob)
        studentSet.add(st1);    // Try to add Alice(ID:2) - won't add because Bob(ID:2) exists!
        
        System.out.println("After remove/modify/add: " + studentSet.size()); // 2
        System.out.println("Students: " + studentSet);
        
        System.out.println("\n=== HashMap merge() Example ===");
        // When you want to combine/merge data
        HashMap<Integer, List<String>> studentsByGrade = new HashMap<>();
        
        // Adding students to grades
        studentsByGrade.put(90, new ArrayList<>(Arrays.asList("Alice")));
        studentsByGrade.put(85, new ArrayList<>(Arrays.asList("Bob")));
        
        System.out.println("Initial: " + studentsByGrade);
        
        // Use merge() to add more students to existing grades
        studentsByGrade.merge(90, Arrays.asList("Charlie"), (existing, newList) -> {
            List<String> combined = new ArrayList<>(existing);
            combined.addAll(newList);
            return combined;
        });
        
        studentsByGrade.merge(85, Arrays.asList("David", "Eve"), (existing, newList) -> {
            List<String> combined = new ArrayList<>(existing);
            combined.addAll(newList);
            return combined;
        });
        
        System.out.println("After merge: " + studentsByGrade);
    }
}
