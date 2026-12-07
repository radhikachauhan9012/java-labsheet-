class Student<T> {
    private T studentId;

    Student(T studentId) {
        this.studentId = studentId;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
    }
}

public class Q3_GenericStudent {
    public static void main(String[] args) {
        Student<Integer> student = new Student<>(253026182);
        student.display();
    }
}
