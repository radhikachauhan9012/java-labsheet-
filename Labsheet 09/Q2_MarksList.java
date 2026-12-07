import java.util.ArrayList;

public class Q2_MarksList {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(90);
        marks.add(78);
        marks.add(88);
        marks.add(92);

        System.out.println("Marks: " + marks);
        System.out.println("First Mark: " + marks.get(0));
        System.out.println("Last Mark: " + marks.get(marks.size() - 1));
        System.out.println("Middle Mark: " + marks.get(marks.size() / 2));
    }
}
