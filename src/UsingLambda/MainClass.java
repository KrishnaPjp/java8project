package UsingLambda;

public class MainClass {
    public static void main(String[] args) {
        System.out.println("My System is start..");
//        MyInterImpl m = new MyInterImpl();
//        m.sayHello();

        MyInter m =new MyInter() {


            @Override
            public void sayHello() {
                System.out.println("This is first anonymous");

            }
        };

        MyInter m2 =new MyInter() {


            @Override
            public void sayHello() {
                System.out.println("Hello Everyone");

            }
        };
        m.show();
        MyInter.display();
        m2.sayHello();
        m.sayHello();
    }
}
