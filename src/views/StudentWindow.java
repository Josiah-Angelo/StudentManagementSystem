package views;

import config.DBConnection;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentWindow extends JFrame {

    JTextField studentNumberField;
    JTextField fullnameField;
    JTextField courseField;
    JTextField yearField;

    JButton saveButton;

    public StudentWindow() {

        setTitle("Student Form");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel studentNumberLabel = new JLabel("Student Number:");
        studentNumberLabel.setBounds(40, 40, 120, 30);
        add(studentNumberLabel);

        studentNumberField = new JTextField();
        studentNumberField.setBounds(180, 40, 220, 30);
        add(studentNumberField);

        JLabel fullnameLabel = new JLabel("Full Name:");
        fullnameLabel.setBounds(40, 90, 120, 30);
        add(fullnameLabel);

        fullnameField = new JTextField();
        fullnameField.setBounds(180, 90, 220, 30);
        add(fullnameField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(40, 140, 120, 30);
        add(courseLabel);

        courseField = new JTextField();
        courseField.setBounds(180, 140, 220, 30);
        add(courseField);

        JLabel yearLabel = new JLabel("Year Level:");
        yearLabel.setBounds(40, 190, 120, 30);
        add(yearLabel);

        yearField = new JTextField();
        yearField.setBounds(180, 190, 220, 30);
        add(yearField);

        saveButton = new JButton("Save Student");
        saveButton.setBounds(160, 270, 150, 40);
        add(saveButton);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                saveStudent();

            }
        });

        setVisible(true);
    }

    public void saveStudent() {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO students(student_number, fullname, course, year_level) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, studentNumberField.getText());
            pst.setString(2, fullnameField.getText());
            pst.setString(3, courseField.getText());
            pst.setString(4, yearField.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Saved Successfully");

            studentNumberField.setText("");
            fullnameField.setText("");
            courseField.setText("");
            yearField.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }
}