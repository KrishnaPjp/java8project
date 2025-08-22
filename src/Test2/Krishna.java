package Test2;

import java.util.Arrays;
import java.util.List;

public class Krishna {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1,6,8,12,6,9);
       num.stream().filter(n->n%2==0).sorted()
               .forEach(System.out::println);

    }
}
