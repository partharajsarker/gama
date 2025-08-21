import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {
    JTextField userField;
    JPasswordField passField;
    JButton loginBtn;

    public LoginPage() {
        setTitle("Login Page");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        // Username
        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        // Password
        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        // Empty space
        add(new JLabel(""));

        // Login button
        loginBtn = new JButton("Login");
        loginBtn.addActionListener(this);
        add(loginBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = userField.getText();
        String password = new String(passField.getPassword());

        if (username.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(this, "✅ Login successful!");
        } else {
            JOptionPane.showMessageDialog(this, "❌ Invalid credentials");
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
