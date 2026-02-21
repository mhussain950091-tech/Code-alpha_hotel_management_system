import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class payment {

    private JFrame frame;
    private JTextField bookingIdField, roomNoField, cnicField, amountField, searchField;
    private JComboBox<String> methodBox;
    private JButton payButton, fetchButton;

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    // 🎨 Dashboard Theme Colors (Same as previous)
    private final Color PRIMARY_COLOR = new Color(25, 118, 210);
    private final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private final Color CARD_COLOR = Color.WHITE;

    public payment() {

        frame = new JFrame("Hotel Management System - Payment");
        frame.setSize(1400, 850);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(BACKGROUND_COLOR);

        // ===== Title =====
        JLabel title = new JLabel("PAYMENT MANAGEMENT", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(PRIMARY_COLOR);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(title, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // ===== Form Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_COLOR);
        formPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);

        bookingIdField = new JTextField(15);
        roomNoField = new JTextField(15);
        cnicField = new JTextField(15);
        amountField = new JTextField(15);

        roomNoField.setEditable(false);
        cnicField.setEditable(false);

        methodBox = new JComboBox<>(new String[] { "Cash", "Card", "Online" });

        // Row 1 - Booking ID + Fetch Button
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel bookingLbl = new JLabel("Booking ID:");
        bookingLbl.setFont(labelFont);
        formPanel.add(bookingLbl, gbc);

        gbc.gridx = 1;
        formPanel.add(bookingIdField, gbc);

        fetchButton = new JButton("Fetch");
        fetchButton.setBackground(PRIMARY_COLOR);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setFocusPainted(false);

        gbc.gridx = 2;
        formPanel.add(fetchButton, gbc);

        // Other Fields
        addField(formPanel, gbc, 1, "Room No:", roomNoField, labelFont);
        addField(formPanel, gbc, 2, "CNIC:", cnicField, labelFont);
        addField(formPanel, gbc, 3, "Amount:", amountField, labelFont);
        addField(formPanel, gbc, 4, "Payment Method:", methodBox, labelFont);

        // Pay Button
        payButton = new JButton("Pay Now");
        payButton.setPreferredSize(new Dimension(140, 40));
        payButton.setBackground(PRIMARY_COLOR);
        payButton.setForeground(Color.WHITE);
        payButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        payButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(payButton, gbc);

        mainPanel.add(formPanel, BorderLayout.NORTH);

        // ===== Table =====
        model = new DefaultTableModel(
                new String[] { "Booking ID", "Room No", "CNIC", "Amount", "Method" }, 0);

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Payment Records"));

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        frame.add(mainPanel, BorderLayout.CENTER);

        // ===== Actions =====
        fetchButton.addActionListener(e -> fetchBookingDetails());
        payButton.addActionListener(e -> savePayment());

        loadPayments();
        frame.setVisible(true);
    }

    // 🔹 Add field helper
    private void addField(JPanel panel, GridBagConstraints gbc, int y,
            String label, JComponent field, Font font) {

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        JLabel lbl = new JLabel(label);
        lbl.setFont(font);
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panel.add(field, gbc);
    }

    // 🔥 NEW FEATURE: Fetch Booking Data
    private void fetchBookingDetails() {

        String bookingId = bookingIdField.getText().trim();

        if (bookingId.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Enter Booking ID first");
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_MANAGMENT_system",
                "root",
                "1234")) {

            String sql = "SELECT room_no, cnic, room_price FROM bookings WHERE bookingid=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, bookingId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                roomNoField.setText(rs.getString("room_no"));
                cnicField.setText(rs.getString("cnic"));
                amountField.setText(rs.getString("room_price"));
            } else {
                JOptionPane.showMessageDialog(frame, "Booking ID Not Found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
        }
    }

    private void savePayment() {

        String bookingId = bookingIdField.getText().trim();
        String roomNo = roomNoField.getText().trim();
        String cnic = cnicField.getText().trim();
        String amount = amountField.getText().trim();
        String method = methodBox.getSelectedItem().toString();

        if (!cnic.matches("\\d{13}")) {
            JOptionPane.showMessageDialog(frame, "CNIC must be 13 digits");
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_MANAGMENT_system",
                "root",
                "1234")) {

            String sql = "INSERT INTO payment (bookingid, room_no, cnic, amount, payment_method) VALUES (?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, bookingId);
            pst.setString(2, roomNo);
            pst.setString(3, cnic);
            pst.setInt(4, Integer.parseInt(amount));
            pst.setString(5, method);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Payment Successful");
            loadPayments();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Database Error: " + ex.getMessage());
        }
    }

    private void loadPayments() {
        model.setRowCount(0);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_MANAGMENT_system",
                "root",
                "1234")) {

            String sql = "SELECT * FROM payment";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getString("bookingid"),
                        rs.getString("room_no"),
                        rs.getString("cnic"),
                        rs.getInt("amount"),
                        rs.getString("payment_method")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(payment::new);
    }
}