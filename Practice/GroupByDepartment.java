// import java.util.*;
// import java.util.stream.Collectors;

// class Employee {
//     String name;
//     String department;

//     Employee(String name, String department) {
//         this.name = name;
//         this.department = department;
//     }

//     public String getDepartment() {
//         return department;
//     }

//     public String getName() {
//         return name;
//     }
// }

// public class GroupByDepartment {
//     public static void main(String[] args) {
//         List<Employee> employees = List.of(
//             new Employee("Pratik", "IT"),
//             new Employee("Amit", "HR"),
//             new Employee("Sagar", "IT"),
//             new Employee("Neha", "Finance")
//         );

//         Map<String, List<Employee>> groupedByDept = employees.stream()
//             .collect(Collectors.groupingBy(Employee::getDepartment));

//         groupedByDept.forEach((dept, empList) -> {
//             System.out.println(dept + ": " + empList.stream()
//                 .map(Employee::getName)
//                 .collect(Collectors.joining(", ")));
//         });
//     }
// }
