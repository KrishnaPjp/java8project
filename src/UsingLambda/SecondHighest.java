package UsingLambda;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighest {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(2,4,5,9,7,8,10);
       // int second = num.stream().sorted(Comparator.reverseOrder()).limit(2).skip(1).findFirst().orElseThrow();
//        num.stream().filter(n->n%2==0).forEach(System.out::println);
//        System.out.println("Second Higest "+second);
        int higest = num.stream().sorted(Comparator.reverseOrder()).limit(2).findFirst().orElseThrow();
        System.out.println("Second Higest "+higest);
        int second = num.stream().distinct().sorted(Comparator.reverseOrder()).limit(3).skip(1).findFirst().orElseThrow();
        System.out.println("Second Higest "+second);

    }
}
