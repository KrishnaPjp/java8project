package Project;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class EmployeeManagement {
    private static List<Employee> employees = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {


        while (true) {


            System.out.println("1. Add Employee ");
            System.out.println("2. Show All Employees ");
            System.out.println("3. Filter by Salary ");
            System.out.println("4. Filter by Department ");
            System.out.println("5. Increase Salary ");
            System.out.println("6. Show Highest and Lowest Salary ");
            System.out.println("7. Search Employee by Name ");
            System.out.println("8. Sort Employees ");
            System.out.println("9. Exit ");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    showEmployees();
                    break;
                case 3:
                    filterBySalary();
                    break;
                case 4:
                    filterByDepartment();
                    break;
                case 5:
                    increaseSalary();
                    break;
                case 6:
                    showHighLowSalary();
                    break;
                case 7:
                    searchEmployee();
                    break;
                case 8:
                    sortEmployees();
                    break;
                case 9:
                    System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // Add Employee
    private static void addEmployee() {
        System.out.print("Enter ID ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name ");
        String name = sc.nextLine();
        System.out.print("Enter Department ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary ");
        double sal = sc.nextDouble();

        employees.add(new Employee(id, name, dept, sal));
        System.out.println("Employee added successfully!");
    }

    // Show All Employees Consumer
    private static void showEmployees() {
        Consumer<Employee> display = emp -> System.out.println(emp);
        employees.forEach(display);
    }

    // Predicate
    private static void filterBySalary() {
        System.out.print("Enter minimum salary ");
        double minSalary = sc.nextDouble();
        Predicate<Employee> highSalary = emp -> emp.getSalary() >= minSalary;

        employees.stream().filter(highSalary).forEach(System.out::println);
    }

    // Predicate
    private static void filterByDepartment() {
        System.out.print("Enter department ");
        String dept = sc.nextLine();
        Predicate<Employee> byDept = emp -> emp.getDepartment().equalsIgnoreCase(dept);

        employees.stream().filter(byDept).forEach(System.out::println);
    }

    // Function + Consumer
    private static void increaseSalary() {
        System.out.print("Enter percentage increase ");
        double percent = sc.nextDouble();

        Function<Employee, Double> increment = emp -> emp.getSalary() + (emp.getSalary() * percent / 100);
        Consumer<Employee> updateSalary = emp -> emp.setSalary(increment.apply(emp));

        employees.forEach(updateSalary);
        System.out.println("Salary updated!");
        System.out.println("Enter salary");
    }

    //Highest & Lowest Salary - Stream API
    private static void showHighLowSalary() {
        employees.stream().max(Comparator.comparing(Employee::getSalary))
                .ifPresent(emp -> System.out.println("Highest Salary: " + emp));

        employees.stream().min(Comparator.comparing(Employee::getSalary))
                .ifPresent(emp -> System.out.println("Lowest Salary: " + emp));
    }

    //Search Employee - Optional
    private static void searchEmployee() {
        System.out.print("Enter name to search ");
        String name = sc.nextLine();

        Optional<Employee> emp = employees.stream()
                .filter(e -> e.getName().equalsIgnoreCase(name))
                .findFirst();

        emp.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Employee not found ")
        );
    }

    //Sort Employees - Lambda & Method Reference
    private static void sortEmployees() {
        System.out.println("Sort by: 1. Name  2. Salary");
        int option = sc.nextInt();

        if (option == 1) {
            employees.sort(Comparator.comparing(Employee::getName));
        } else if (option == 2) {
            employees.sort(Comparator.comparing(Employee::getSalary));
        } else {
            System.out.println("Invalid option ");
            return;
        }
        showEmployees();
    }
}
