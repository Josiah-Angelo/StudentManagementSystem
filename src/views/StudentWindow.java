package views;

import config.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class StudentWindow extends JFrame {

    JTextField studentNumberField;
    JTextField fullnameField;
    JTextField yearField;
    JTextField searchField;

    JComboBox<String> courseBox;

    JButton saveButton;
    JButton updateButton;
    JButton deleteButton;
    JButton refreshButton;

    JTable studentTable;
    DefaultTableModel tableModel;

    JScrollPane scrollPane;

    public StudentWindow() {

        setTitle("Student Management System");
        setSize(980, 620);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(245, 245, 245));

        // ================= TITLE =================
        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(260, 15, 500, 40);
        add(title);

        // ================= SEARCH =================
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setBounds(420, 60, 60, 25);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(480, 60, 400, 30);
        add(searchField);

        // ================= INPUTS =================
        JLabel studentNumberLabel = new JLabel("Student Number:");
        studentNumberLabel.setBounds(40, 90, 130, 30);
        add(studentNumberLabel);

        studentNumberField = new JTextField("ex. 2023-0000-SR-0");
        studentNumberField.setBounds(170, 90, 220, 30);
        studentNumberField.setForeground(Color.GRAY);
        add(studentNumberField);

        JLabel fullnameLabel = new JLabel("Full Name:");
        fullnameLabel.setBounds(40, 140, 130, 30);
        add(fullnameLabel);

        fullnameField = new JTextField("ex. Juan Dela Cruz");
        fullnameField.setBounds(170, 140, 220, 30);
        fullnameField.setForeground(Color.GRAY);
        add(fullnameField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(40, 190, 130, 30);
        add(courseLabel);

        String[] courses = {
                "Select Course",
                "BSIT",
                "BSA",
                "BSBA-HRM",
                "BSBA-MM",
                "BS-ECE",
                "BSIE",
                "BSPSY"
        };

        courseBox = new JComboBox<>(courses);
        courseBox.setBounds(170, 190, 220, 30);
        courseBox.setSelectedIndex(0);
        add(courseBox);

        JLabel yearLabel = new JLabel("Year Level:");
        yearLabel.setBounds(40, 240, 130, 30);
        add(yearLabel);

        yearField = new JTextField("ex. 3-2");
        yearField.setBounds(170, 240, 220, 30);
        yearField.setForeground(Color.GRAY);
        add(yearField);

        // ================= BUTTONS =================
        saveButton = new JButton("Save Student");
        saveButton.setBounds(40, 310, 160, 45);
        add(saveButton);

        updateButton = new JButton("Update Student");
        updateButton.setBounds(210, 310, 160, 45);
        add(updateButton);

        refreshButton = new JButton("Refresh Table");
        refreshButton.setBounds(125, 370, 200, 45);
        add(refreshButton);

        deleteButton = new JButton("Delete Student");
        deleteButton.setBounds(125, 450, 200, 50);
        deleteButton.setBackground(new Color(255, 180, 180));
        deleteButton.setOpaque(true);
        add(deleteButton);

        // ================= TABLE =================
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Student Number");
        tableModel.addColumn("Full Name");
        tableModel.addColumn("Course");
        tableModel.addColumn("Year Level");

        studentTable = new JTable(tableModel);

        // CENTER ALL COLUMNS
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < studentTable.getColumnCount(); i++) {
            studentTable.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        scrollPane = new JScrollPane(studentTable);
        scrollPane.setBounds(420, 100, 520, 450);
        add(scrollPane);

        // ================= LOAD =================
        loadStudents();

        // ================= ACTIONS =================
        saveButton.addActionListener(e -> saveStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> loadStudents());

        // ================= SEARCH (ALL FIELDS) =================
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchStudents(searchField.getText());
            }
        });

        // ================= AUTO FILL =================
        studentTable.getSelectionModel().addListSelectionListener(e -> {

            int row = studentTable.getSelectedRow();

            if (row != -1) {
                studentNumberField.setText(tableModel.getValueAt(row, 1).toString());
                fullnameField.setText(tableModel.getValueAt(row, 2).toString());
                courseBox.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                yearField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    // ================= SEARCH (UPDATED: ALL FIELDS) =================
    public void searchStudents(String keyword) {

        try {

            tableModel.setRowCount(0);

            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM students WHERE " +
                            "CAST(id AS CHAR) LIKE ? OR " +
                            "student_number LIKE ? OR " +
                            "fullname LIKE ? OR " +
                            "course LIKE ? OR " +
                            "year_level LIKE ?";

            PreparedStatement pst = conn.prepareStatement(sql);

            String searchValue = "%" + keyword + "%";

            pst.setString(1, searchValue);
            pst.setString(2, searchValue);
            pst.setString(3, searchValue);
            pst.setString(4, searchValue);
            pst.setString(5, searchValue);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("student_number"),
                        rs.getString("fullname"),
                        rs.getString("course"),
                        rs.getString("year_level")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    // ================= SAVE =================
    public void saveStudent() {

        if (courseBox.getSelectedItem().equals("Select Course")) {
            JOptionPane.showMessageDialog(this, "Please select a course");
            return;
        }

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO students(student_number, fullname, course, year_level) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, studentNumberField.getText());
            pst.setString(2, fullnameField.getText());
            pst.setString(3, courseBox.getSelectedItem().toString());
            pst.setString(4, yearField.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Saved Successfully");

            loadStudents();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    // ================= UPDATE =================
    public void updateStudent() {

        int row = studentTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student first");
            return;
        }

        try {

            int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE students SET student_number=?, fullname=?, course=?, year_level=? WHERE id=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, studentNumberField.getText());
            pst.setString(2, fullnameField.getText());
            pst.setString(3, courseBox.getSelectedItem().toString());
            pst.setString(4, yearField.getText());
            pst.setInt(5, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Updated Successfully");

            loadStudents();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    // ================= DELETE =================
    public void deleteStudent() {

        int row = studentTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student first");
            return;
        }

        try {

            int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());

            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE id=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setInt(1, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Deleted Successfully");

            loadStudents();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }

    // ================= LOAD =================
    public void loadStudents() {

        try {

            tableModel.setRowCount(0);

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement pst = conn.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("student_number"),
                        rs.getString("fullname"),
                        rs.getString("course"),
                        rs.getString("year_level")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }
    }
}