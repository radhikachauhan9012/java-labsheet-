import javax.swing.*;
import java.awt.*;

public class Q4_StudentMarksheetSwing extends JFrame {
    JTextField[] marks = new JTextField[5];
    String[] subjects = {"English", "Mathematics", "Java", "DBMS", "Computer Networks"};

    Q4_StudentMarksheetSwing() {
        setTitle("Student Marksheet");
        setSize(420, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 8, 8));

        for (int i = 0; i < subjects.length; i++) {
            add(new JLabel(subjects[i] + " Marks (0-100):"));
            marks[i] = new JTextField(); add(marks[i]);
        }

        JButton calculate = new JButton("Calculate Result");
        add(calculate);
        JButton reset = new JButton("Reset");
        add(reset);

        calculate.addActionListener(e -> calculateResult());
        reset.addActionListener(e -> {
            for (JTextField field : marks) field.setText("");
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void calculateResult() {
        try {
            int total = 0;
            for (JTextField field : marks) {
                int value = Integer.parseInt(field.getText().trim());
                if (value < 0 || value > 100) throw new IllegalArgumentException();
                total += value;
            }
            double percentage = total / 5.0;
            String grade = percentage >= 90 ? "A+" : percentage >= 80 ? "A"
                    : percentage >= 70 ? "B" : percentage >= 60 ? "C"
                    : percentage >= 40 ? "D" : "F";
            boolean pass = true;
            for (JTextField field : marks)
                if (Integer.parseInt(field.getText().trim()) < 33) pass = false;

            JOptionPane.showMessageDialog(this,
                    "Total: " + total + " / 500\nPercentage: " + percentage + "%"
                    + "\nGrade: " + grade + "\nStatus: " + (pass ? "PASS" : "FAIL"));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid integer marks.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Q4_StudentMarksheetSwing::new);
    }
}
