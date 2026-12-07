import javax.swing.*;
import java.awt.*;

public class Q7_TemperatureConverterSwing extends JFrame {
    JTextField temperature;
    JRadioButton toCelsius, toFahrenheit;
    ButtonGroup group;
    JLabel result;

    Q7_TemperatureConverterSwing() {
        setTitle("Temperature Converter");
        setSize(380, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 8, 8));

        add(new JLabel("Temperature:"));
        temperature = new JTextField(); add(temperature);

        add(new JLabel("Convert to:"));
        JPanel choices = new JPanel();
        toCelsius = new JRadioButton("Celsius");
        toFahrenheit = new JRadioButton("Fahrenheit", true);
        group = new ButtonGroup();
        group.add(toCelsius); group.add(toFahrenheit);
        choices.add(toCelsius); choices.add(toFahrenheit);
        add(choices);

        JButton convert = new JButton("Convert");
        JButton clear = new JButton("Clear");
        add(convert); add(clear);

        result = new JLabel("Result will appear here");
        add(result); add(new JLabel(""));

        convert.addActionListener(e -> convertTemperature());
        clear.addActionListener(e -> {
            temperature.setText(""); result.setText("Result will appear here");
            toFahrenheit.setSelected(true);
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void convertTemperature() {
        try {
            double value = Double.parseDouble(temperature.getText().trim());
            if (toFahrenheit.isSelected()) {
                double f = (value * 9.0 / 5.0) + 32;
                result.setText(String.format("%.2f °F", f));
            } else {
                double c = (value - 32) * 5.0 / 9.0;
                result.setText(String.format("%.2f °C", c));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid temperature.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Q7_TemperatureConverterSwing::new);
    }
}
