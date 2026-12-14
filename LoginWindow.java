import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginWindow extends JFrame {
    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JButton loginButton;

    public LoginWindow() {
        setTitle("Notebook - Login");
        setSize(340, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));
        getRootPane().setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        add(new JLabel("")); // Empty cell for spacing
        loginButton = new JButton("Login");
        add(loginButton);

        loginButton.addActionListener(e -> validateLogin());
    }

    private void validateLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        // Username: at least 5 characters and ends with ".com"
        boolean validUsername = username.length() >= 5 && username.endsWith(".com");

        // Password: exact 6 digits (0-9)
        boolean validPassword = password.matches("\\d{6}");
        if (!validUsername && !validPassword) {
            JOptionPane.showMessageDialog(
                this,"Invalid username (min 5 chars, ends with .com) and password (must be 6 digits).",
                "Login Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (!validUsername) {
            JOptionPane.showMessageDialog(
                this,
                "Username must be at least 5 characters long and end with .com.",
                "Invalid Username",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        if (!validPassword) {
            JOptionPane.showMessageDialog(
                this,
                "Password must contain exactly 6 digits.",
                "Invalid Password",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        dispose();
        new NotebookWindow().setVisible(true);
    }
}
