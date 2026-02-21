import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Booking {

    private JFrame frame;
    private JTextField txtRoomNo, txtGuestName, txtCnic, txtContact,
            txtPrice, txtCheckIn, txtCheckOut;
    private JComboBox<String> mealBox, roomTypeBox;
    private JComboBox<String> paymentBox;

    Booking() {

        frame = new JFrame("Hotel Management System - New Booking");
        frame.setSize(1400, 850);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(44, 62, 80));
        mainPanel.setBorder(new EmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("NEW ROOM BOOKING", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(10, 10, 20, 10));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(44, 62, 80));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fields
        txtRoomNo = new JTextField(15);
        txtGuestName = new JTextField(15);
        txtCnic = new JTextField(15);
        txtContact = new JTextField(15);
        txtPrice = new JTextField(15);
        txtPrice.setEditable(false); // Auto price
        txtCheckIn = new JTextField(15);
        txtCheckOut = new JTextField(15);

        mealBox = new JComboBox<>(new String[] { "Select", "Breakfast", "Lunch", "Dinner" });
        roomTypeBox = new JComboBox<>(new String[] { "Select", "Single", "Double", "Deluxe" });
        paymentBox = new JComboBox<>(new String[] { "Pending", "Paid" });

        int y = 0;

        addField("Room No:", txtRoomNo, formPanel, gbc, y++);
        addField("Guest Name:", txtGuestName, formPanel, gbc, y++);
        addField("CNIC (13 digits):", txtCnic, formPanel, gbc, y++);
        addField("Contact (03XXXXXXXXX):", txtContact, formPanel, gbc, y++);
        addField("Meal Plan:", mealBox, formPanel, gbc, y++);
        addField("Room Type:", roomTypeBox, formPanel, gbc, y++);
        addField("Room Price:", txtPrice, formPanel, gbc, y++);
        addField("Check-In (YYYY-MM-DD):", txtCheckIn, formPanel, gbc, y++);
        addField("Check-Out (YYYY-MM-DD):", txtCheckOut, formPanel, gbc, y++);
        addField("Payment Status:", paymentBox, formPanel, gbc, y++);

        JButton btnSubmit = new JButton("Save Booking");
        btnSubmit.setBackground(new Color(46, 204, 113));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSubmit.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        formPanel.add(btnSubmit, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        frame.add(mainPanel);
        frame.setVisible(true);

        // 🔥 Auto price when room type selected
        roomTypeBox.addActionListener(e -> {
            String selected = (String) roomTypeBox.getSelectedItem();
            switch (selected) {
                case "Single" -> txtPrice.setText("1000");
                case "Double" -> txtPrice.setText("2000");
                case "Deluxe" -> txtPrice.setText("3000");
                default -> txtPrice.setText("");
            }
        });

        // 🔥 Save booking action
        btnSubmit.addActionListener(e -> saveBooking());
    }

    private void addField(String labelText, JComponent field,
            JPanel panel, GridBagConstraints gbc, int y) {

        gbc.gridx = 0;
        gbc.gridy = y;
        JLabel label = new JLabel(labelText);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void saveBooking() {

        String roomNo = txtRoomNo.getText().trim();
        String guestName = txtGuestName.getText().trim();
        String cnic = txtCnic.getText().trim();
        String contact = txtContact.getText().trim();
        String mealPlan = (String) mealBox.getSelectedItem();
        String roomType = (String) roomTypeBox.getSelectedItem();
        String price = txtPrice.getText().trim();
        String checkIn = txtCheckIn.getText().trim();
        String checkOut = txtCheckOut.getText().trim();
        String paymentStatus = (String) paymentBox.getSelectedItem();

        // 🔐 Validations
        if (roomNo.isEmpty() || guestName.isEmpty() || cnic.isEmpty()
                || contact.isEmpty() || checkIn.isEmpty() || checkOut.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "All fields are required!");
            return;
        }

        if (!cnic.matches("\\d{13}")) {
            JOptionPane.showMessageDialog(frame, "CNIC must be exactly 13 digits.");
            return;
        }

        if (!contact.matches("03\\d{9}")) {
            JOptionPane.showMessageDialog(frame, "Phone must be 11 digits and start with 03.");
            return;
        }

        if (mealPlan.equals("Select") || roomType.equals("Select")) {
            JOptionPane.showMessageDialog(frame, "Please select Meal Plan & Room Type.");
            return;
        }

        try {
            LocalDate inDate = LocalDate.parse(checkIn);
            LocalDate outDate = LocalDate.parse(checkOut);

            if (outDate.isBefore(inDate)) {
                JOptionPane.showMessageDialog(frame, "Check-Out must be after Check-In.");
                return;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Date format must be YYYY-MM-DD.");
            return;
        }

        // 🗄 Database Save
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel_managment_system",
                    "root",
                    "1234");

            String sql = "INSERT INTO bookings " +
                    "(room_no, guest_name, cnic, contact_no, meal_plan, room_type, room_price, check_in_date, check_out_date, payment_status) "
                    +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, roomNo);
            pst.setString(2, guestName);
            pst.setString(3, cnic);
            pst.setString(4, contact);
            pst.setString(5, mealPlan);
            pst.setString(6, roomType);
            pst.setString(7, price);
            pst.setString(8, checkIn);
            pst.setString(9, checkOut);
            pst.setString(10, paymentStatus);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Booking Saved Successfully!");

            // 🔄 Clear form after successful save
            clearForm();

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Database Error: " + ex.getMessage());
        }
    }

    // 🔄 Clear All Fields Method
    private void clearForm() {
        txtRoomNo.setText("");
        txtGuestName.setText("");
        txtCnic.setText("");
        txtContact.setText("");
        txtPrice.setText("");
        txtCheckIn.setText("");
        txtCheckOut.setText("");
        mealBox.setSelectedIndex(0);
        roomTypeBox.setSelectedIndex(0);
        paymentBox.setSelectedIndex(0);
        txtRoomNo.requestFocus(); // Focus back to first field
    }

    public static void main(String[] args) {
        new Booking();
    }
}