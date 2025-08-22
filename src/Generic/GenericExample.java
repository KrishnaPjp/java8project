package Generic;


    class GenericClass<T> {   // <T> = Type Parameter
        private T value;

        public void setValue(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }
    }


public class GenericExample {
    public static void main(String[] args) {
        // Integer type box
        GenericClass<Integer> intBox = new GenericClass<>();
        intBox.setValue(100);
        System.out.println("Integer Box: " + intBox.getValue());

        // String type box
        GenericClass<String> strBox = new GenericClass<>();
        strBox.setValue("Hello Generics");
        System.out.println("String Box: " + strBox.getValue());
    }
}
