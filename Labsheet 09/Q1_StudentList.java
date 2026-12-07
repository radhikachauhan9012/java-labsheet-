import java.util.ArrayList;

public class Q1_StudentList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Aarav");
        students.add("Riya");
        students.add("Rahul");
        students.add("Priya");
        students.add("Aman");
        students.add("Neha");
        students.add("Karan");
        students.add("Simran");
        students.add("Arjun");
        students.add("Anjali");

        System.out.println("Student Names: " + students);
        System.out.println("Total Students: " + students.size());
    }
}
