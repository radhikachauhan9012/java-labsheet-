import java.util.HashSet;

public class Q4_UniqueDepartments {
    public static void main(String[] args) {
        HashSet<String> departments = new HashSet<>();

        departments.add("Computer Science");
        departments.add("Commerce");
        departments.add("Management");
        departments.add("Computer Science");
        departments.add("Arts");
        departments.add("Commerce");

        System.out.println("Unique Departments: " + departments);
    }
}
