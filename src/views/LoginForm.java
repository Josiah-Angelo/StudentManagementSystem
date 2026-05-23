package views;

import config.DBConnection;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    JButton loginButton;
    JButton registerButton;

    public LoginForm() {

        setTitle("Student Management System - Login");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 50, 100, 30);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 50, 180, 30);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 100, 100, 30);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 100, 180, 30);
        add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(70, 180, 100, 40);
        add(loginButton);

        registerButton = new JButton("Sign Up");
        registerButton.setBounds(200, 180, 100, 40);
        add(registerButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginUser();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegisterForm();
            }
        });

        setVisible(true);
    }

    public void loginUser() {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, usernameField.getText());
            pst.setString(2, passwordField.getText());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(this, "Login Successful");

                new MainDashboard();

                dispose();

            } else {

                JOptionPane.showMessageDialog(this, "Invalid Username or Password");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }
}