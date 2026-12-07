import javax.swing.*;
import java.awt.*;

public class Q5_CourseSelectionSwing extends JFrame {
    JTextField studentName;
    JComboBox<String> course;
    JRadioButton male, female, other;
    JCheckBox java, dbms, networking, python;

    Q5_CourseSelectionSwing() {
        setTitle("Course Selection Form");
        setSize(430, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 8, 8));

        add(new JLabel("Student Name:"));
        studentName = new JTextField(); add(studentName);

        add(new JLabel("Course:"));
        course = new JComboBox<>(new String[]{"BCA", "BBA", "B.Tech", "MCA"});
        add(course);

        add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");
        ButtonGroup group = new ButtonGroup();
        group.add(male); group.add(female); group.add(other);
        genderPanel.add(male); genderPanel.add(female); genderPanel.add(other);
        add(genderPanel);

        add(new JLabel("Subjects:"));
        JPanel subjectPanel = new JPanel();
        java = new JCheckBox("Java");
        dbms = new JCheckBox("DBMS");
        networking = new JCheckBox("Networking");
        python = new JCheckBox("Python");
        subjectPanel.add(java); subjectPanel.add(dbms);
        subjectPanel.add(networking); subjectPanel.add(python);
        add(subjectPanel);

        JButton submit = new JButton("Submit");
        JButton reset = new JButton("Reset");
        add(submit); add(reset);

        submit.addActionListener(e -> {
            String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female"
                    : other.isSelected() ? "Other" : "Not selected";
            StringBuilder selected = new StringBuilder();
            for (JCheckBox box : new JCheckBox[]{java, dbms, networking, python})
                if (box.isSelected()) selected.append(box.getText()).append(", ");
            String subjects = selected.length() == 0 ? "None"
                    : selected.substring(0, selected.length() - 2);
            JOptionPane.showMessageDialog(this, "Name: " + studentName.getText()
                    + "\nCourse: " + course.getSelectedItem()
                    + "\nGender: " + gender + "\nSubjects: " + subjects);
        });
        reset.addActionListener(e -> {
            studentName.setText(""); course.setSelectedIndex(0);
            group.clearSelection();
            for (JCheckBox box : new JCheckBox[]{java, dbms, networking, python})
                box.setSelected(false);
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Q5_CourseSelectionSwing::new);
    }
}
