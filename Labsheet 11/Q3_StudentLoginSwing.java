import javax.swing.*;
import java.awt.*;

public class Q3_StudentLoginSwing extends JFrame {
    JTextField username;
    JPasswordField password;

    Q3_StudentLoginSwing() {
        setTitle("Student Login");
        setSize(350, 190);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 8, 8));

        add(new JLabel("Username:"));
        username = new JTextField(); add(username);
        add(new JLabel("Password:"));
        password = new JPasswordField(); add(password);

        JButton login = new JButton("Login");
        JButton reset = new JButton("Reset");
        add(login); add(reset);

        login.addActionListener(e -> {
            String user = username.getText().trim();
            String pass = new String(password.getPassword());
            if (user.equals("student") && pass.equals("12345"))
                JOptionPane.showMessageDialog(this, "Login Successful");
            else
                JOptionPane.showMessageDialog(this, "Invalid username or password",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
        });
        reset.addActionListener(e -> { username.setText(""); password.setText(""); });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Q3_StudentLoginSwing::new);
    }
}
