import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String name;
    String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }
}

public class ex2 {
    public static void main(String[] args) {
            List<Employee> employees = Arrays.asList(
                new Employee("Alice", "HR"),
                new Employee("Bob", "IT"),
                new Employee("Charlie", "IT"),
                new Employee("Diana", "Finance"),
                new Employee("Eve", "HR"),
                new Employee("Eve2", "HR")
            );

            // Group by department using streams
            Map<String, List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

            // Print the map directly
            System.out.println(groupedByDept);

            // Print result in a simple way
            groupedByDept.forEach((dept, empList) -> {
                System.out.println(dept + ": " + empList.stream()
                    .map(Employee::getName)
                    .collect(Collectors.joining(", ")));
            });
    }
}
