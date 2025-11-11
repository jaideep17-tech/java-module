
    import java.util.*;
    import java.util.stream.Collectors;
    
    class Employee {
        int id;
        String name;
        double salary;
        String deptName;
        String organization;
    
        public Employee(int id, String name, double salary, String deptName, String organization) {
            this.id = id;
            this.name = name;
            System.out.println("hello");
            this.deptName = deptName;
            this.organization = organization;
            System.out.println("hello");
            this.salary = salary;
            System.out.println("hello");
        }
    
        @Override
        public String toString() {
            return String.format("ID: %d | Name: %s | Salary: %.2f | Dept: %s | Org: %s",
                    id, name, salary, deptName, organization);
        }
    }
    
    public class EmployeeManager {
        public static void main(String[] args) {
            List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", 55000, "HR", "TechCorp"),
                new Employee(2, "Bob", 48000, "Finance", "TechCorp"),
                new Employee(3, "Charlie", 62000, "IT", "TechCorp"),
                new Employee(4, "David", 51000, "HR", "TechCorp"),
                new Employee(5, "Eva", 47000, "Finance", "TechCorp"),
                new Employee(6, "Frank", 53000, "IT", "TechCorp"),
                new Employee(7, "Grace", 58000, "HR", "TechCorp"),
                new Employee(8, "Hannah", 49000, "Finance", "TechCorp"),
                new Employee(9, "Ian", 61000, "IT", "TechCorp"),
                new Employee(10, "Jack", 45000, "Finance", "TechCorp")
            );
    
            // a) Average salary per department
            System.out.println("\nAverage Salary by Department:");
            Map<String, Double> avgSalary = employees.stream()
                .collect(Collectors.groupingBy(
                    e -> e.deptName,
                    Collectors.averagingDouble(e -> e.salary)
                ));
            avgSalary.forEach((dept, avg) -> System.out.printf("%s: %.2f\n", dept, avg));
    
            // b) Sort employees by name
            System.out.println("\nEmployees Sorted by Name:");
            employees.stream()
                .sorted(Comparator.comparing(e -> e.name))
                .forEach(System.out::println);
    
            // c) Top 3 highest-paid employees
            System.out.println("\nTop 3 Highest-Paid Employees:");
            employees.stream()
                .sorted(Comparator.comparingDouble(e -> -e.salary))
                .limit(3)
                .forEach(System.out::println);
    
            // d) Employees earning >=50000 in each department
            System.out.println("\nEmployees Earning >=50000 by Department:");
            Map<String, List<Employee>> highEarners = employees.stream()
                .filter(e -> e.salary >= 50000)
                .collect(Collectors.groupingBy(e -> e.deptName));
            highEarners.forEach((dept, list) -> {
                System.out.println("\nDepartment: " + dept);
                list.forEach(System.out::println);
            });
        }
    }
    
