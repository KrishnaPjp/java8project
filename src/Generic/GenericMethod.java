package Generic;

public class GenericMethod {
public static <T> void getData(T data){
    System.out.println(data);
}

    public static void main(String[] args) {
        getData("Krishna");
        getData(123);
        getData(123.35);
    }

}
