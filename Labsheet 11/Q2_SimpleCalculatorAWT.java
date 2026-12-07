import java.awt.*;
import java.awt.event.*;

public class Q2_SimpleCalculatorAWT extends Frame implements ActionListener {
    TextField first, second, result;
    Button add, subtract, multiply, divide;

    Q2_SimpleCalculatorAWT() {
        setTitle("Simple Calculator");
        setSize(380, 230);
        setLayout(new GridLayout(4, 2, 8, 8));

        add(new Label("First Number:")); first = new TextField(); add(first);
        add(new Label("Second Number:")); second = new TextField(); add(second);
        add(new Label("Result:")); result = new TextField(); result.setEditable(false); add(result);

        add = new Button("Addition");
        subtract = new Button("Subtraction");
        multiply = new Button("Multiplication");
        divide = new Button("Division");
        for (Button b : new Button[]{add, subtract, multiply, divide}) {
            b.addActionListener(this); add(b);
        }
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(first.getText().trim());
            double b = Double.parseDouble(second.getText().trim());
            double answer;
            if (e.getSource() == add) answer = a + b;
            else if (e.getSource() == subtract) answer = a - b;
            else if (e.getSource() == multiply) answer = a * b;
            else {
                if (b == 0) { result.setText("Cannot divide by zero"); return; }
                answer = a / b;
            }
            result.setText(String.valueOf(answer));
        } catch (NumberFormatException ex) {
            result.setText("Enter valid numbers");
        }
    }

    public static void main(String[] args) { new Q2_SimpleCalculatorAWT(); }
}
