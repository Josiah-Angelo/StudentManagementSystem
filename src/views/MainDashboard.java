package views;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainDashboard extends JFrame {

    JButton openStudentButton;
    JButton logoutButton;

    public MainDashboard() {

        setTitle("Student Management Dashboard");
        setSize(500, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("WELCOME TO STUDENT MANAGEMENT SYSTEM");
        titleLabel.setBounds(70, 40, 350, 30);
        add(titleLabel);

        openStudentButton = new JButton("Open Student Form");
        openStudentButton.setBounds(140, 100, 200, 40);
        add(openStudentButton);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(180, 170, 120, 40);
        add(logoutButton);

        openStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new StudentWindow();

            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                new LoginForm();

                dispose();

            }
        });

        setVisible(true);
    }
}