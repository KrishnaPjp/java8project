package streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstElement {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1,5,8,13,2,9);
        Optional<Integer> n =num.stream()
                .findFirst();
        if(n.isPresent()){
            System.out.println("Number is presnt "+n.get());
        }else {
            System.out.println("List is empty");
        }

      //  System.out.println(n);
        List<String> str = Arrays.asList("Krishna","Aman","Raju");
        Optional<String> str1 = str.stream()
                .findFirst();
        if(str1.isPresent()){
            System.out.println("Name is present :"+str1.get());

        }else {
            System.out.println("List is empty");
        }
    }
}
