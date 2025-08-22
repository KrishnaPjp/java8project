package Test2;

import Project.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class TestMain {
    public static void main(String[] args) {
        try {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many student add you want to add....");
        int a = sc.nextInt();
        for (int  i =1;i<=a;i++){
            System.out.println("Entered "+i);

            System.out.println("Enter id ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Name");
            String name = sc.nextLine();

            System.out.println("Address");
            String address = sc.nextLine();

            System.out.println("Marks");
             double marks = sc.nextDouble();

            students.add(new Student(id,name,address,marks));

        }

      //  System.out.println("All Student "+students);

        //students.add(new Student(1,"Krishna","Noida",452.2));
        Consumer<Student> printEmployee = e -> System.out.println(e);
       students.forEach(printEmployee);

        System.out.println("Greater than 25");
        Predicate<Student>highSalary = e->e.getMarks()>25;
        students.stream().filter(highSalary).forEach(printEmployee);


        Student maxi = students.stream().max(Comparator.comparing(Student::getMarks)).orElse(null);
        System.out.println("Maxi "+maxi);


        } catch (Exception e) {
            System.out.println("Entered the correct...");
        }
    }

}
