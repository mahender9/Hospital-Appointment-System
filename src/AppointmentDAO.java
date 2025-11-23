import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AppointmentDAO {

    static final String[][] DOCTOR_HOURS = {
            {"Dr. Ramesh - Cardio", "09:00", "17:00"},
            {"Dr. Kavya - Dental", "10:00", "15:00"},
            {"Dr. Arun - General", "08:00", "12:00"}
    };

    public static boolean isWithinDoctorHours(String doctor, String time) {
        for (String[] d : DOCTOR_HOURS) {
            if (d[0].equals(doctor)) {
                return time.compareTo(d[1]) >= 0 && time.compareTo(d[2]) <= 0;
            }
        }
        return false;
    }

    public static void addAppointment(String patient, String phone, String doctor, String date, String time) {

        try {
            Connection conn = DBConnection.getConnection();

            if (!isWithinDoctorHours(doctor, time)) {
                JOptionPane.showMessageDialog(null, doctor + " is not available at " + time);
                return;
            }

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO appointments(patient_name, phone, doctor_name, date, time) VALUES (?, ?, ?, ?, ?)"
            );
            ps.setString(1, patient);
            ps.setString(2, phone);
            ps.setString(3, doctor);
            ps.setString(4, date);
            ps.setString(5, time);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Appointment Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static DefaultTableModel getAppointments(String role, String phone) {

        DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Patient", "Phone", "Doctor", "Date", "Time"}, 0
        );

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps;

            if (role.equals("admin")) {
                ps = conn.prepareStatement("SELECT * FROM appointments");
            } else {
                ps = conn.prepareStatement("SELECT * FROM appointments WHERE phone=?");
                ps.setString(1, phone);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getString("phone"),
                        rs.getString("doctor_name"),
                        rs.getString("date"),
                        rs.getString("time")
                });
            }

        } catch (Exception e) { e.printStackTrace(); }

        return model;
    }

    public static void deleteAppointment(int id, String role, String phone) {

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps;

            if (role.equals("admin")) {
                ps = conn.prepareStatement("DELETE FROM appointments WHERE id=?");
                ps.setInt(1, id);
            } else {
                ps = conn.prepareStatement("DELETE FROM appointments WHERE id=? AND phone=?");
                ps.setInt(1, id);
                ps.setString(2, phone);
            }

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Appointment Deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
