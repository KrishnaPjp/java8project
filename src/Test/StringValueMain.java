package Test;

public class StringValueMain {
    public static void main(String[] args) {
        StringValue stringValue = (String str)->{
          return str;

        };
        System.out.println(stringValue.hi("Hello Every one"));
    }
}
