package ExceptionalHandling;

import java.util.*;

class Student {
    private int id;        // ✅ Private fields - GOOD PRACTICE
    private String name;   // ✅ Private fields - GOOD PRACTICE

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // ✅ GETTER methods
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    // ✅ SETTER methods with validation and HashSet handling
    public void setId(int newId, HashSet<Student> studentSet) {
        if (studentSet != null && studentSet.contains(this)) {
            // Remove from set, change id, then add back
            studentSet.remove(this);
            this.id = newId;
            studentSet.add(this);
        } else {
            this.id = newId;
        }
    }

    public void setName(String name) {
        this.name = name;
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
        return "Student: " + this.name + "@" + Integer.toHexString(hashCode());
    }
}

public class hashcode {
    public static void main(String[] args) {
        HashSet<Student> studentList = new HashSet<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);  // Different name to avoid confusion

        studentList.add(st1);
        studentList.add(st2);
        studentList.add(st3);

        System.out.println("Initial size: " + studentList.size()); // Should be 3
        
        // ✅ Using setter method instead of direct field access
        st1.setId(2, studentList);  // This will properly handle HashSet update
        
        System.out.println("Size after changing st1 id to 2: " + studentList.size()); // Should be 2
        
        // Print all students to see what happened
        System.out.println("Students in set:");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}
