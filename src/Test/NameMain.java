package Test;

public class NameMain {
    public static void main(String[] args) {
        Name n = ()->
                            System.out.println("Hi my name is ratan");


        Name n2 = new Name() {
            public void your() {
                System.out.println("Hi i am krishna");
            }
        };
        n2.your();
        n.your();
    }
}
