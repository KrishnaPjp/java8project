package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamExample {
    public static void main(String[] args) {
    List<Integer> num = Arrays.asList(2,4,8,6,4,8,6,10,13,15);
        System.out.println("Even Number");
        num.stream()
                .filter(n->n%2==0)
//                .sorted()

                .forEach(System.out::println);

        List<Integer> num1 = Arrays.asList(2,4,8,6,4,8,6,10,13,15);
        System.out.println("Greater then 8  Number");
        num1.stream()
                .filter(n->n>8)
                .forEach(System.out::println);
        System.out.println("Maximum");
       int max= num1.stream()
                .max(Integer::compare).get();
        System.out.println(max);

        List<Integer> num2 = Arrays.asList(2,4,8,6,4,8,6,10,13,15);
        System.out.println("Squre of all   Number");
        num2.stream()
                .map(n->n*n)
                .forEach(System.out::println);

        List<String> name = Arrays.asList("Deepak","Krishan","Ratan");
        System.out.println("Upper Case ");
       List<String> upper= name.stream()
                .map(n->n.toUpperCase())
                .toList();
        System.out.println(upper);




    }
}
