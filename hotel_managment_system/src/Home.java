import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Home {

    JFrame frame;

    Home() {

        // Frame
        frame = new JFrame("Hotel Management System - Dashboard");
        frame.setSize(1400, 800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(44, 62, 80)); // Dark Blue
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("HOTEL OPERATION DASHBOARD", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(10, 10, 30, 10));

        mainPanel.add(title, BorderLayout.NORTH);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridBagLayout());
        buttonPanel.setBackground(new Color(44, 62, 80));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 40, 20, 40);

        // Buttons
        JButton btnNewBooking = new JButton("New Booking");
        JButton btnBookingRecords = new JButton("Booking Records");
        JButton btnBilling = new JButton("Billing & Payments");

        // Button Styling
        styleButton(btnNewBooking, new Color(52, 152, 219)); // Blue
        styleButton(btnBookingRecords, new Color(46, 204, 113)); // Green
        styleButton(btnBilling, new Color(231, 76, 60)); // Red

        btnNewBooking.setPreferredSize(new Dimension(220, 60));
        btnBookingRecords.setPreferredSize(new Dimension(220, 60));
        btnBilling.setPreferredSize(new Dimension(220, 60));

        // Add Buttons
        gbc.gridx = 0;
        gbc.gridy = 0;
        buttonPanel.add(btnNewBooking, gbc);

        gbc.gridx = 1;
        buttonPanel.add(btnBookingRecords, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        buttonPanel.add(btnBilling, gbc);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        frame.add(mainPanel);
        frame.setVisible(true);

        // Button Actions
        btnNewBooking.addActionListener(e -> new Booking());
        btnBookingRecords.addActionListener(e -> new Bookingdashboard());
        btnBilling.addActionListener(e -> new payment());
    }

    // Reusable Button Styling Method
    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());
    }

    public static void main(String[] args) {
        new Home();
    }
}