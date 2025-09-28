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

public class CollectionComparison {
    public static void main(String[] args) {
        
        System.out.println("=== TESTING DIFFERENT COLLECTIONS ===\n");
        
        // 1. ArrayList (allows duplicates)
        System.out.println("1. ArrayList:");
        testWithArrayList();
        System.out.println();
        
        // 2. HashSet (no duplicates based on equals/hashCode)
        System.out.println("2. HashSet:");
        testWithHashSet();
        System.out.println();
        
        // 3. LinkedHashSet (no duplicates + maintains insertion order)
        System.out.println("3. LinkedHashSet:");
        testWithLinkedHashSet();
        System.out.println();
        
        // 4. TreeSet (no duplicates + natural ordering)
        System.out.println("4. TreeSet (will fail without Comparable):");
        testWithTreeSet();
    }
    
    static void testWithArrayList() {
        ArrayList<Student> studentList = new ArrayList<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);

        studentList.add(st1);
        studentList.add(st2);
        studentList.add(st3);

        System.out.println("Before change: " + studentList.size());
        printStudents(studentList);
        
        st1.id = 2; // Now st1 has same id as st3
        System.out.println("After change: " + studentList.size());
        printStudents(studentList);
    }
    
    static void testWithHashSet() {
        HashSet<Student> studentList = new HashSet<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);

        studentList.add(st1);
        studentList.add(st2);
        studentList.add(st3);

        System.out.println("Before change: " + studentList.size());
        printStudents(studentList);
        
        st1.id = 2; // Now st1 has same id as st3 (but HashSet doesn't know!)
        System.out.println("After change: " + studentList.size());
        printStudents(studentList);
    }
    
    static void testWithLinkedHashSet() {
        LinkedHashSet<Student> studentList = new LinkedHashSet<>();
        Student st1 = new Student("Nimit", 1);
        Student st2 = new Student("Rahul", 3);
        Student st3 = new Student("Alice", 2);

        studentList.add(st1);
        studentList.add(st2);
        studentList.add(st3);

        System.out.println("Before change: " + studentList.size());
        printStudents(studentList);
        
        st1.id = 2; // Same issue as HashSet
        System.out.println("After change: " + studentList.size());
        printStudents(studentList);
    }
    
    static void testWithTreeSet() {
        try {
            TreeSet<Student> studentList = new TreeSet<>();
            Student st1 = new Student("Nimit", 1);
            studentList.add(st1);
            System.out.println("TreeSet worked!");
        } catch (Exception e) {
            System.out.println("TreeSet failed: " + e.getMessage());
            System.out.println("TreeSet needs Comparable implementation!");
        }
    }
    
    static void printStudents(Collection<Student> students) {
        System.out.print("  Students: ");
        for (Student s : students) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}
