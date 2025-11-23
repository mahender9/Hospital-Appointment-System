import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppForm extends JFrame {

    JTextField patientField, phoneField, dateField, timeField;
    JComboBox<String> doctorBox;
    JTable table;
    JButton addBtn, viewBtn, deleteBtn, loginBtn;
    JLabel loginStatusLabel, hintsLabel;

    // Login state
    String currentRole = "guest";   // "guest", "admin", "patient"
    String currentPhone = null;
    String currentName = null;

    public AppForm() {

        setTitle("Hospital Appointment Manager");
        setSize(1080, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // -----------------------------------------
        // LEFT DARK SIDEBAR
        // -----------------------------------------
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 260, 650);
        sidebar.setBackground(new Color(25, 30, 50)); // dark blue/black
        sidebar.setLayout(null);
        add(sidebar);

        JLabel title = new JLabel("Hospital System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBounds(40, 30, 200, 40);
        sidebar.add(title);

        loginStatusLabel = new JLabel("Not logged in");
        loginStatusLabel.setForeground(new Color(180, 180, 180));
        loginStatusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginStatusLabel.setBounds(40, 70, 200, 20);
        sidebar.add(loginStatusLabel);

        JLabel sideHint = new JLabel("<html>Login is required<br>to VIEW or DELETE<br>appointments.</html>");
        sideHint.setForeground(new Color(200, 200, 200));
        sideHint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sideHint.setBounds(40, 100, 180, 50);
        sidebar.add(sideHint);

        loginBtn = new ModernButton("LOGIN");
        loginBtn.setBounds(40, 160, 170, 40);
        sidebar.add(loginBtn);

        viewBtn = new ModernButton("VIEW APPOINTMENTS");
        viewBtn.setBounds(40, 220, 170, 40);
        viewBtn.setEnabled(false);  // disabled until login
        sidebar.add(viewBtn);

        deleteBtn = new ModernButton("DELETE APPOINTMENT");
        deleteBtn.setBounds(40, 270, 170, 40);
        deleteBtn.setEnabled(false); // disabled until login
        sidebar.add(deleteBtn);

        // -----------------------------------------
        // FORM PANEL (white rounded card)
        // -----------------------------------------
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBounds(280, 30, 380, 320);
        formPanel.setBorder(new LineBorder(new Color(200, 200, 200), 2, true));
        add(formPanel);

        JLabel formTitle = new JLabel("Add Appointment");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        formTitle.setBounds(110, 10, 250, 30);
        formPanel.add(formTitle);

        // -----------------------------------------
        // TEXT FIELDS + DROPDOWN
        // -----------------------------------------

        JLabel pLabel = new JLabel("Patient Name:");
        pLabel.setBounds(20, 60, 120, 20);
        formPanel.add(pLabel);

        patientField = new RoundedTextField(12);
        patientField.setBounds(150, 60, 200, 28);
        formPanel.add(patientField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(20, 95, 120, 20);
        formPanel.add(phoneLabel);

        phoneField = new RoundedTextField(12);
        phoneField.setBounds(150, 95, 200, 28);
        phoneField.setToolTipText("Enter patient phone number");
        formPanel.add(phoneField);

        JLabel dLabel = new JLabel("Doctor:");
        dLabel.setBounds(20, 130, 120, 20);
        formPanel.add(dLabel);

        doctorBox = new JComboBox<>(new String[]{
                "Dr. Ramesh - Cardio",
                "Dr. Kavya - Dental",
                "Dr. Arun - General"
        });
        doctorBox.setBounds(150, 130, 200, 28);
        formPanel.add(doctorBox);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(20, 165, 150, 20);
        formPanel.add(dateLabel);

        dateField = new RoundedTextField(12);
        dateField.setBounds(150, 165, 200, 28);
        dateField.setToolTipText("Example: 2025-11-23");
        formPanel.add(dateField);

        JLabel timeLabel = new JLabel("Time (24-hr HH:MM):");
        timeLabel.setBounds(20, 200, 150, 20);
        formPanel.add(timeLabel);

        timeField = new RoundedTextField(12);
        timeField.setBounds(150, 200, 200, 28);
        timeField.setToolTipText("24-hour format e.g. 09:30, 14:45");
        formPanel.add(timeField);

        hintsLabel = new JLabel(
                "<html><span style='color:gray;font-size:11px;'>Date format: YYYY-MM-DD<br>" +
                "Time format: 24-hour (HH:MM). Example: 09:30 or 17:15.</span></html>");
        hintsLabel.setBounds(20, 230, 340, 40);
        formPanel.add(hintsLabel);

        // -----------------------------------------
        // BUTTONS WITH MODERN STYLE
        // -----------------------------------------
        addBtn = new ModernButton("ADD APPOINTMENT");
        addBtn.setBounds(20, 270, 330, 40);
        formPanel.add(addBtn);

        // -----------------------------------------
        // TABLE PANEL
        // -----------------------------------------
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(null);
        tablePanel.setBounds(680, 30, 370, 560);
        add(tablePanel);

        JLabel tableTitle = new JLabel("Appointments");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitle.setBounds(10, 0, 300, 30);
        tablePanel.add(tableTitle);

        table = new JTable();
        table.setRowHeight(26);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setBackground(new Color(30, 40, 70));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(10, 35, 350, 510);
        tablePanel.add(sp);

        // -----------------------------------------
        // ACTION LISTENERS
        // -----------------------------------------

        // Login button → open LoginForm
        loginBtn.addActionListener(e -> {
            new LoginForm((role, name, phone) -> {
                currentRole = role;
                currentName = name;
                currentPhone = phone;

                if ("admin".equals(role)) {
                    loginStatusLabel.setText("Logged in as ADMIN");
                } else if ("patient".equals(role)) {
                    loginStatusLabel.setText("Logged in as " + name + " (Patient)");
                }

                viewBtn.setEnabled(true);
                deleteBtn.setEnabled(true);

                JOptionPane.showMessageDialog(this,
                        "Login successful as " + role.toUpperCase(),
                        "Login", JOptionPane.INFORMATION_MESSAGE);
            });
        });

        // Add Appointment (no login required)
        addBtn.addActionListener(e -> {
            String name = patientField.getText().trim();
            String phone = phoneField.getText().trim();
            String date = dateField.getText().trim();
            String time = timeField.getText().trim();
            String doctor = doctorBox.getSelectedItem().toString();

            if (name.isEmpty() || phone.isEmpty() || date.isEmpty() || time.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            AppointmentDAO.addAppointment(name, phone, doctor, date, time);

            // clear fields after successful add
            patientField.setText("");
            phoneField.setText("");
            dateField.setText("");
            timeField.setText("");
        });

        // View Appointments (requires login)
        viewBtn.addActionListener(e -> {
            if ("guest".equals(currentRole)) {
                JOptionPane.showMessageDialog(this,
                        "Please login as Admin or Patient to view appointments.");
                return;
            }
            DefaultTableModel model = AppointmentDAO.getAppointments(currentRole, currentPhone);
            table.setModel(model);
        });

        // Delete Appointment (requires login)
        deleteBtn.addActionListener(e -> {
            if ("guest".equals(currentRole)) {
                JOptionPane.showMessageDialog(this,
                        "Please login as Admin or Patient to delete appointments.");
                return;
            }

            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select an appointment from the table to delete.");
                return;
            }

            int id = Integer.parseInt(table.getValueAt(row, 0).toString());

            AppointmentDAO.deleteAppointment(id, currentRole, currentPhone);

            DefaultTableModel model = AppointmentDAO.getAppointments(currentRole, currentPhone);
            table.setModel(model);
        });

        setVisible(true);
    }

    // ---------------------------
    // CUSTOM UI COMPONENTS
    // ---------------------------

    // Rounded text field
    class RoundedTextField extends JTextField {
        private int arc;

        public RoundedTextField(int arc) {
            this.arc = arc;
            setBorder(new EmptyBorder(5, 10, 5, 10));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
            g2.setColor(new Color(180, 180, 180));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);
            super.paintComponent(g);
            g2.dispose();
        }
    }

    // Modern Button
    class ModernButton extends JButton {

        public ModernButton(String text) {
            super(text);
            setFocusPainted(false);
            setFont(new Font("Segoe UI", Font.BOLD, 13));
            setBackground(new Color(40, 90, 180));
            setForeground(Color.WHITE);
            setBorder(new LineBorder(Color.WHITE, 1, true));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    setBackground(new Color(60, 110, 200));
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    setBackground(new Color(40, 90, 180));
                }
            });
        }
    }

    public static void main(String[] args) {
        new AppForm();
    }
}
