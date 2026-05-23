package views;

import config.DBConnection;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterForm extends JFrame {

    JTextField fullnameField;
    JTextField usernameField;
    JPasswordField passwordField;

    JButton registerButton;

    public RegisterForm() {

        setTitle("Register Account");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel fullnameLabel = new JLabel("Full Name:");
        fullnameLabel.setBounds(50, 50, 100, 30);
        add(fullnameLabel);

        fullnameField = new JTextField();
        fullnameField.setBounds(150, 50, 180, 30);
        add(fullnameField);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 100, 100, 30);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 100, 180, 30);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 150, 100, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 150, 180, 30);
        add(passwordField);

        registerButton = new JButton("Create Account");
        registerButton.setBounds(120, 220, 150, 40);
        add(registerButton);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });

        setVisible(true);
    }

    public void registerUser() {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO users(fullname, username, password) VALUES (?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, fullnameField.getText());
            pst.setString(2, usernameField.getText());
            pst.setString(3, passwordField.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Account Created Successfully");

            dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }
}