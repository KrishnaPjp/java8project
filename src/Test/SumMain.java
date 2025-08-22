package Test;

public class SumMain {
    public static void main(String[] args) {
        SumInter sumInter = (int a ,int b)->{
            return a+b;
        };
        System.out.println(sumInter.sum(5,5));
    }
}
