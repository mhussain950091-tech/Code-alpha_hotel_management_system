import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

public class Bookingdashboard {

    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;

    private JTextField roomNoField, guestIdField, guestNameField, cnicField,
            contactNoField, checkInField, checkOutField,
            mealPlanField, roomTypeField, roomPriceField,
            paymentStatusField, searchField;

    public Bookingdashboard() {

        frame = new JFrame("Hotel Management System - Booking Dashboard");
        frame.setSize(1400, 850);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ===== Main Panel =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(44, 62, 80));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // ===== Title =====
        JLabel title = new JLabel("BOOKING RECORDS DASHBOARD", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(10, 10, 20, 10));
        mainPanel.add(title, BorderLayout.NORTH);

        // ===== Left Form Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(52, 73, 94));
        formPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        roomNoField = new JTextField(12);
        guestIdField = new JTextField(12);
        guestNameField = new JTextField(12);
        cnicField = new JTextField(12);
        contactNoField = new JTextField(12);
        roomTypeField = new JTextField(12);
        roomPriceField = new JTextField(12);
        mealPlanField = new JTextField(12);
        checkInField = new JTextField(12);
        checkOutField = new JTextField(12);
        paymentStatusField = new JTextField(12);

        int y = 0;
        addField("Room No:", roomNoField, formPanel, gbc, y++);
        addField("Guest ID:", guestIdField, formPanel, gbc, y++);
        addField("Guest Name:", guestNameField, formPanel, gbc, y++);
        addField("CNIC:", cnicField, formPanel, gbc, y++);
        addField("Contact No:", contactNoField, formPanel, gbc, y++);
        addField("Room Type:", roomTypeField, formPanel, gbc, y++);
        addField("Room Price:", roomPriceField, formPanel, gbc, y++);
        addField("Meal Plan:", mealPlanField, formPanel, gbc, y++);
        addField("Check-In:", checkInField, formPanel, gbc, y++);
        addField("Check-Out:", checkOutField, formPanel, gbc, y++);
        addField("Payment Status:", paymentStatusField, formPanel, gbc, y++);

        // ===== Buttons =====
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        styleButton(updateBtn, new Color(46, 204, 113));
        styleButton(deleteBtn, new Color(231, 76, 60));

        gbc.gridx = 0;
        gbc.gridy = y;
        formPanel.add(updateBtn, gbc);

        gbc.gridx = 1;
        formPanel.add(deleteBtn, gbc);

        mainPanel.add(formPanel, BorderLayout.WEST);

        // ===== Table Panel =====
        String[] columns = { "ROOM_NO", "GUEST_ID", "GUEST_NAME", "CNIC",
                "CONTACT_NO", "ROOM_TYPE", "ROOM_PRICE",
                "MEAL_PLAN", "CHECK_IN", "CHECK_OUT", "PAYMENT_STATUS" };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(52, 152, 219));

        JScrollPane scrollPane = new JScrollPane(table);

        // ===== Search Panel =====
        JPanel topRightPanel = new JPanel(new BorderLayout());
        topRightPanel.setBackground(new Color(44, 62, 80));

        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(200, 30));
        topRightPanel.add(new JLabel("  Search: "), BorderLayout.WEST);
        topRightPanel.add(searchField, BorderLayout.CENTER);

        JPanel tableContainer = new JPanel(new BorderLayout());
        tableContainer.add(topRightPanel, BorderLayout.NORTH);
        tableContainer.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(tableContainer, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);

        loadData();

        // ===== Events =====

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    roomNoField.setText(model.getValueAt(r, 0).toString());
                    guestIdField.setText(model.getValueAt(r, 1).toString());
                    guestNameField.setText(model.getValueAt(r, 2).toString());
                    cnicField.setText(model.getValueAt(r, 3).toString());
                    contactNoField.setText(model.getValueAt(r, 4).toString());
                    roomTypeField.setText(model.getValueAt(r, 5).toString());
                    roomPriceField.setText(model.getValueAt(r, 6).toString());
                    mealPlanField.setText(model.getValueAt(r, 7).toString());
                    checkInField.setText(model.getValueAt(r, 8).toString());
                    checkOutField.setText(model.getValueAt(r, 9).toString());
                    paymentStatusField.setText(model.getValueAt(r, 10).toString());
                }
            }
        });

        updateBtn.addActionListener(e -> updateRecord());
        deleteBtn.addActionListener(e -> deleteRecord());

        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
                table.setRowSorter(sorter);
                sorter.setRowFilter(RowFilter.regexFilter(searchField.getText()));
            }
        });
    }

    private void addField(String labelText, JTextField field,
            JPanel panel, GridBagConstraints gbc, int y) {

        gbc.gridx = 0;
        gbc.gridy = y;
        JLabel label = new JLabel(labelText);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(label, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }

    private void loadData() {
        try (Connection con = getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM bookings")) {

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getString("room_no"),
                        rs.getString("guest_id"),
                        rs.getString("guest_name"),
                        rs.getString("cnic"),
                        rs.getString("contact_no"),
                        rs.getString("room_type"),
                        rs.getString("room_price"),
                        rs.getString("meal_plan"),
                        rs.getString("check_in_date"),
                        rs.getString("check_out_date"),
                        rs.getString("payment_status")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void updateRecord() {
        try (Connection con = getConnection()) {

            String sql = "UPDATE bookings SET room_no=?, guest_name=?, cnic=?, contact_no=?, " +
                    "room_type=?, room_price=?, meal_plan=?, check_in_date=?, check_out_date=?, payment_status=? " +
                    "WHERE guest_id=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, roomNoField.getText());
            pst.setString(2, guestNameField.getText());
            pst.setString(3, cnicField.getText());
            pst.setString(4, contactNoField.getText());
            pst.setString(5, roomTypeField.getText());
            pst.setString(6, roomPriceField.getText());
            pst.setString(7, mealPlanField.getText());
            pst.setString(8, checkInField.getText());
            pst.setString(9, checkOutField.getText());
            pst.setString(10, paymentStatusField.getText());
            pst.setString(11, guestIdField.getText());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(frame, "Record Updated Successfully");
            loadData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private void deleteRecord() {
        try (Connection con = getConnection()) {

            String sql = "DELETE FROM bookings WHERE guest_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, guestIdField.getText());
            pst.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Record Deleted Successfully");
            loadData();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, e.getMessage());
        }
    }

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotel_managment_system",
                "root",
                "1234");
    }

    public static void main(String[] args) {
        new Bookingdashboard();
    }
}