package Project;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class EmployeeMain {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee(1, "Amit", "IT", 50000),
                new Employee(2, "Ravi", "HR", 40000),
                new Employee(3, "Neha", "IT", 60000),
                new Employee(4, "Priya", "Finance", 55000),
                new Employee(5, "Vikas", "HR", 45000)
        ));

        // Consumer -> Print employee
        Consumer<Employee> printEmployee = e -> System.out.println(e);

        // Predicate -> Salary > 45000
        Predicate<Employee> highSalary = e -> e.getSalary() > 45000;

        // Function -> Increment Salary by 10%
        Function<Employee, Employee> incrementSalary = e -> {
            e.setSalary(e.getSalary() * 1.10);
            return e;
        };

        System.out.println("\n--- Employees with High Salary ---");
        employees.stream()
                .filter(highSalary)
                .forEach(printEmployee);

        System.out.println("\n--- After Salary Increment ---");
        employees.stream()
                .map(incrementSalary)
                .forEach(printEmployee);

        // Highest Salary
        Employee maxSalaryEmp = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
        System.out.println("\nHighest Salary: " + maxSalaryEmp);

        // Lowest Salary
        Employee minSalaryEmp = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
        System.out.println("\nLowest Salary: " + minSalaryEmp);



        // Optional -> Search Employee
        System.out.println("\n--- Search Employee by Name 'Neha' ---");
        Optional<Employee> search = employees.stream()
                .filter(e -> e.getName().equalsIgnoreCase("Neha"))
                .findFirst();
        search.ifPresentOrElse(printEmployee, () -> System.out.println("Employee not found"));

        // Sorting -> Lambda
        System.out.println("\n--- Sorting by Name (Lambda) ---");
        employees.stream()
                .sorted((e1, e2) -> e1.getName().compareTo(e2.getName()))
                .forEach(printEmployee);

        // Sorting -> Method Reference
        System.out.println("\n--- Sorting by Salary (Method Reference) ---");
        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(System.out::println);
    }
}
