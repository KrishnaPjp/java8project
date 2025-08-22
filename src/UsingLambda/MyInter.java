package UsingLambda;
@FunctionalInterface
public interface MyInter {
    public abstract void sayHello();

    default void show(){
        System.out.println("Hi I am in bluethink ");
    }
static  void display(){
    System.out.println("Hi deepak");
}

}
