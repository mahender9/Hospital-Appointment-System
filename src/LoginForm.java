import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    JTextField nameField, phoneField, adminUserField;
    JPasswordField adminPassField;
    JButton loginPatientBtn, loginAdminBtn;

    public interface LoginListener {
        void onLogin(String role, String name, String phone);
    }

    public LoginForm(LoginListener listener) {

        setTitle("Login");
        setSize(420, 350);
        setLayout(null);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(25, 30, 50));
        panel.setBounds(0, 0, 420, 350);
        add(panel);

        JLabel title = new JLabel("Login");
        title.setBounds(150, 20, 200, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        panel.add(title);

        // ---------------- PATIENT LOGIN ----------------

        JLabel pLabel = new JLabel("Patient Login");
        pLabel.setBounds(30, 70, 200, 30);
        pLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        pLabel.setForeground(Color.CYAN);
        panel.add(pLabel);

        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setForeground(Color.WHITE);
        nameLbl.setBounds(30, 110, 150, 20);
        panel.add(nameLbl);

        nameField = new JTextField();
        nameField.setBounds(120, 110, 250, 28);
        panel.add(nameField);

        JLabel phoneLbl = new JLabel("Phone:");
        phoneLbl.setForeground(Color.WHITE);
        phoneLbl.setBounds(30, 150, 150, 20);
        panel.add(phoneLbl);

        phoneField = new JTextField();
        phoneField.setBounds(120, 150, 250, 28);
        panel.add(phoneField);

        loginPatientBtn = new JButton("Login as Patient");
        loginPatientBtn.setBounds(120, 190, 250, 35);
        loginPatientBtn.setBackground(new Color(50, 120, 200));
        loginPatientBtn.setForeground(Color.WHITE);
        panel.add(loginPatientBtn);

        loginPatientBtn.addActionListener(e -> {
            listener.onLogin("patient", nameField.getText(), phoneField.getText());
            dispose();
        });

        // ---------------- ADMIN LOGIN ----------------

        JLabel aLabel = new JLabel("Admin Login");
        aLabel.setBounds(30, 230, 200, 30);
        aLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        aLabel.setForeground(Color.CYAN);
        panel.add(aLabel);

        adminUserField = new JTextField();
        adminUserField.setBounds(120, 235, 110, 30);
        adminUserField.setToolTipText("Username: admin");
        panel.add(adminUserField);

        adminPassField = new JPasswordField();
        adminPassField.setBounds(240, 235, 130, 30);
        adminPassField.setToolTipText("Password: admin123");
        panel.add(adminPassField);

        loginAdminBtn = new JButton("Admin Login");
        loginAdminBtn.setBounds(120, 275, 250, 35);
        loginAdminBtn.setBackground(new Color(200, 80, 80));
        loginAdminBtn.setForeground(Color.WHITE);
        panel.add(loginAdminBtn);

        loginAdminBtn.addActionListener(e -> {
            String user = adminUserField.getText();
            String pass = new String(adminPassField.getPassword());

            if (user.equals("admin") && pass.equals("admin123")) {
                listener.onLogin("admin", "admin", "");
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Admin Credentials!");
            }
        });

        setVisible(true);
    }
}
