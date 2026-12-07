class Result<T> {
    private T marks;

    Result(T marks) {
        this.marks = marks;
    }

    void display() {
        System.out.println("Marks: " + marks);
    }
}

public class Q2_GenericResult {
    public static void main(String[] args) {
        Result<Integer> result1 = new Result<>(85);
        Result<Double> result2 = new Result<>(92.5);

        System.out.println("Integer Result:");
        result1.display();

        System.out.println("Double Result:");
        result2.display();
    }
}
