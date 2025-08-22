package BiConsumer;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class BiConsumerMap {
    public static void main(String[] args) {
        Map<Integer ,String> map = new HashMap<>();
        map.put(1,"Krishna");
        map.put(2,"Ratan");
        map.put(3,"Ravi");

    BiConsumer<Integer,String> print = (id, name)->
            System.out.println("Id "+id +",Name "+name);

    map.forEach(print);

    }
}
