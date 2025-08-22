package Generic;

public class GenricMethod2 {
    public static <T> void get( T data){
        System.out.println(data);

    }

    public static void main(String[] args) {
        get("kr");
        get(452);
        get(452.25);
    }
}
