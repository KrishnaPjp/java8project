package BiConsumer;

import java.util.function.BiPredicate;

public class BiPredicateExample1 {
    public static void main(String[] args) {
        BiPredicate<Integer, Integer> isGreater = (a, b) -> a > b;

        System.out.println(isGreater.test(10, 5));
        System.out.println(isGreater.test(3, 8));

    }
}
