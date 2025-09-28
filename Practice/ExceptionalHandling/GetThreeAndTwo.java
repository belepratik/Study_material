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
        return "Student: " + this.name + " (ID: " + this.id + ")";
    }
}

public class GetThreeAndTwo {
    public static void main(String[] args) {
        
        System.out.println("=== HOW TO GET OUTPUT: 3 and 2 ===\n");
        
        // Method 1: ArrayList with manual duplicate removal
        System.out.println("Method 1: ArrayList with manual duplicate removal");
        testArrayListWithManualRemoval();
        System.out.println();
        
        // Method 2: HashSet with proper removal/re-addition
        System.out.println("Method 2: HashSet with proper removal/re-addition");
        testHashSetWithProperUpdate();
        System.out.println();
        
        // Method 3: Using Stream to filter duplicates
        System.out.println("Method 3: Using Stream to filter duplicates");
        testWithStreamFiltering();
    }
    
    static void testArrayListWithManualRemoval() {
        ArrayList<Student> studentList = new ArrayList<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);

        studentList.add(st1);
        studentList.add(st2);
        studentList.add(st3);

        System.out.println("Before change: " + studentList.size());
        
        st1.id = 2; // Now st1 equals st3
        System.out.println("After change (no removal): " + studentList.size());
        
        // Manual duplicate removal
        removeDuplicates(studentList);
        System.out.println("After removing duplicates: " + studentList.size());
    }
    
    static void testHashSetWithProperUpdate() {
        HashSet<Student> studentList = new HashSet<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);

        studentList.add(st1);
        studentList.add(st2);
        studentList.add(st3);

        System.out.println("Before change: " + studentList.size());
        
        // Proper way: remove, modify, re-add
        studentList.remove(st1);
        st1.id = 2; // Now st1 equals st3
        studentList.add(st1); // Won't add because st3 is already there with id=2
        
        System.out.println("After proper update: " + studentList.size());
    }
    
    static void testWithStreamFiltering() {
        ArrayList<Student> originalList = new ArrayList<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);

        originalList.add(st1);
        originalList.add(st2);
        originalList.add(st3);

        System.out.println("Before change: " + originalList.size());
        
        st1.id = 2; // Now st1 equals st3
        
        // Use Stream to get unique students
        Set<Student> uniqueStudents = new HashSet<>(originalList);
        System.out.println("After Stream filtering: " + uniqueStudents.size());
    }
    
    static void removeDuplicates(ArrayList<Student> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    list.remove(j);
                    j--; // Adjust index after removal
                }
            }
        }
    }
}
