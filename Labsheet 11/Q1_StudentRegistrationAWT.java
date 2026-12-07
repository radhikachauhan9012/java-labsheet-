import java.awt.*;
import java.awt.event.*;

public class Q1_StudentRegistrationAWT extends Frame implements ActionListener {
    TextField nameField, rollField;
    Checkbox male, female, other;
    CheckboxGroup genderGroup;
    Choice semester;
    Button submit, reset;

    Q1_StudentRegistrationAWT() {
        setTitle("Student Registration Form");
        setSize(420, 330);
        setLayout(new GridLayout(6, 2, 8, 8));

        add(new Label("Student Name:"));
        nameField = new TextField(); add(nameField);

        add(new Label("Roll Number:"));
        rollField = new TextField(); add(rollField);

        add(new Label("Gender:"));
        Panel genderPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        genderGroup = new CheckboxGroup();
        male = new Checkbox("Male", genderGroup, false);
        female = new Checkbox("Female", genderGroup, false);
        other = new Checkbox("Other", genderGroup, false);
        genderPanel.add(male); genderPanel.add(female); genderPanel.add(other);
        add(genderPanel);

        add(new Label("Semester:"));
        semester = new Choice();
        for (int i = 1; i <= 8; i++) semester.add("Semester " + i);
        add(semester);

        submit = new Button("Submit");
        reset = new Button("Reset");
        submit.addActionListener(this); reset.addActionListener(this);
        add(submit); add(reset);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            Checkbox selected = genderGroup.getSelectedCheckbox();
            String gender = selected == null ? "Not selected" : selected.getLabel();
            String message = "Name: " + nameField.getText()
                    + "\nRoll Number: " + rollField.getText()
                    + "\nGender: " + gender
                    + "\nSemester: " + semester.getSelectedItem();
            Dialog d = new Dialog(this, "Submitted Details", true);
            d.setLayout(new BorderLayout());
            TextArea area = new TextArea(message, 6, 35, TextArea.SCROLLBARS_NONE);
            area.setEditable(false); d.add(area, BorderLayout.CENTER);
            Button ok = new Button("OK");
            ok.addActionListener(ev -> d.dispose());
            d.add(ok, BorderLayout.SOUTH);
            d.setSize(330, 190); d.setLocationRelativeTo(this); d.setVisible(true);
        } else {
            nameField.setText(""); rollField.setText("");
            genderGroup.setSelectedCheckbox(null); semester.select(0);
        }
    }

    public static void main(String[] args) { new Q1_StudentRegistrationAWT(); }
}
