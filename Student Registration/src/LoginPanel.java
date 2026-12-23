package src;
import javax.swing.*;
public class LoginPanel extends JFrame {
    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanel() {
        setTitle("Student Registration");
        setSize(400, 300);
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            // admin admin
            String usernameInput = username.getText();
            String passwordInput = password.getText();

            if(usernameInput.equals("admin") && passwordInput.equals("admin")) {
                this.dispose();
                new StudentsPanel();
            }
            else if(usernameInput.equals("") && passwordInput.equals("")) {
                JOptionPane.showMessageDialog(mainPanel, "Please enter your username and password");
            }
            else if(usernameInput.equals("")) {
                JOptionPane.showMessageDialog(mainPanel, "Please enter your username");
            }
            else if(passwordInput.equals("")) {
                JOptionPane.showMessageDialog(mainPanel, "Please enter your password");
            }
            else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));



        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
