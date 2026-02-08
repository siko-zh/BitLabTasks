package Module_3.Week_3.Generics.Task1;


public class Printer<T>{
    T value;

    public Printer() {
    }

    public Printer(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    void setValue(T value) {
        this.value = value;
    }

    void printValue() {
        System.out.println("Value is " + value);
    }

    void refresh() {
        this.value = null;
    }
}
