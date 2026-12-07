import java.awt.*;
import java.awt.event.*;

public class Q6_EmployeeRegistrationAWT extends Frame implements ActionListener {
    TextField id, name, designation, salary;
    Choice department;
    CheckboxGroup genderGroup;
    Checkbox male, female, other;
    TextArea output;
    Button submit, clear;

    Q6_EmployeeRegistrationAWT() {
        setTitle("Employee Registration Form");
        setSize(500, 430);
        setLayout(new GridLayout(8, 2, 6, 6));

        add(new Label("Employee ID:")); id = new TextField(); add(id);
        add(new Label("Name:")); name = new TextField(); add(name);
        add(new Label("Department:"));
        department = new Choice();
        for (String d : new String[]{"HR", "IT", "Finance", "Sales", "Marketing"})
            department.add(d);
        add(department);
        add(new Label("Designation:")); designation = new TextField(); add(designation);
        add(new Label("Salary:")); salary = new TextField(); add(salary);

        add(new Label("Gender:"));
        Panel genderPanel = new Panel();
        genderGroup = new CheckboxGroup();
        male = new Checkbox("Male", genderGroup, false);
        female = new Checkbox("Female", genderGroup, false);
        other = new Checkbox("Other", genderGroup, false);
        genderPanel.add(male); genderPanel.add(female); genderPanel.add(other);
        add(genderPanel);

        submit = new Button("Submit"); clear = new Button("Clear");
        submit.addActionListener(this); clear.addActionListener(this);
        add(submit); add(clear);

        add(new Label("Submitted Information:"));
        output = new TextArea(4, 30); output.setEditable(false); add(output);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            Checkbox selected = genderGroup.getSelectedCheckbox();
            String gender = selected == null ? "Not selected" : selected.getLabel();
            output.setText("Employee ID: " + id.getText()
                    + "\nName: " + name.getText()
                    + "\nDepartment: " + department.getSelectedItem()
                    + "\nDesignation: " + designation.getText()
                    + "\nSalary: " + salary.getText()
                    + "\nGender: " + gender);
        } else {
            id.setText(""); name.setText(""); designation.setText("");
            salary.setText(""); department.select(0);
            genderGroup.setSelectedCheckbox(null); output.setText("");
        }
    }

    public static void main(String[] args) { new Q6_EmployeeRegistrationAWT(); }
}
