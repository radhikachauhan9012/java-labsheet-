import java.util.ArrayList;

public class Q3_UpdateStudentName {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Aarav");
        students.add("Riya");
        students.add("Rahul");
        students.add("Priya");
        students.add("Aman");

        System.out.println("Original List: " + students);

        students.set(1, "Meera");
        students.remove(3);

        System.out.println("Updated List: " + students);
    }
}
