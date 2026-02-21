import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class loginpage {

    JFrame frame;
    JTextField txtUsername;
    JPasswordField txtPassword;

    loginpage() {
        // Frame
        frame = new JFrame("Hotel Management System - Login");
        frame.setSize(1400, 800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(30, 39, 46)); //
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        // Title Label
        JLabel title = new JLabel("HOTEL MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(10, 10, 20, 10));

        mainPanel.add(title, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(new Color(30, 39, 46));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Username
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setForeground(Color.WHITE);
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 14));

        txtUsername = new JTextField(15);
        txtUsername.setBackground(Color.WHITE);

        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 14));

        txtPassword = new JPasswordField(15);
        txtPassword.setBackground(Color.WHITE);

        // Buttons
        JButton btnLogin = new JButton("Login");
        JButton btnCancel = new JButton("Cancel");

        btnLogin.setBackground(new Color(0, 184, 148)); // Green
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);

        btnCancel.setBackground(new Color(214, 48, 49)); // Red
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);

        // Adding Components
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblUsername, gbc);

        gbc.gridx = 1;
        formPanel.add(txtUsername, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblPassword, gbc);

        gbc.gridx = 1;
        formPanel.add(txtPassword, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(btnLogin, gbc);

        gbc.gridx = 1;
        formPanel.add(btnCancel, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        frame.add(mainPanel);
        frame.setVisible(true);

        // Login Button Action
        btnLogin.addActionListener(e -> login());

        // Cancel Button Action
        btnCancel.addActionListener(e -> System.exit(0));
    }

    private void login() {

        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter username and password");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel_managment_system",
                    "root",
                    "1234");

            String sql = "SELECT * FROM loginpage WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(frame, "Login Successful!");
                new Home(); // Make sure Home class exists
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Username or Password");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Database Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new loginpage();
    }
}