class Box<T> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value: " + value);
    }
}

public class Q1_GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>(100);
        Box<String> strBox = new Box<>("Java");
        Box<Double> doubleBox = new Box<>(25.5);

        intBox.display();
        strBox.display();
        doubleBox.display();
    }
}
