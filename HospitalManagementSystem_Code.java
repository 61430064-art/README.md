// ============================================================================
// CNET323 Advanced Programming - Assignment 2
// Student Name : HAYF MOFLEH ALSHAHRANI
// Student ID   : 202209302
// Project      : Hospital Management System (NetBeans GUI + MS Access)
// ============================================================================

// --- FILE 1: DBConnection.java ---
package hospitalmanagement;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Database Connection Helper Class for MS Access (.accdb) using UCanAccess JDBC Driver.
 * Course: CNET323 Advanced Programming - Assignment 2
 * Student: HAYF MOFLEH ALSHAHRANI (ID: 202209302)
 */
public class DBConnection {

    // Default MS Access database paths (checks project folder first, then C:\HospitalDB\)
    private static final String LOCAL_DB_PATH = "HospitalDB.accdb";
    private static final String DEFAULT_DB_PATH = "C:/HospitalDB/HospitalDB.accdb";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load UCanAccess JDBC Driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

            // Determine database path dynamically
            File localFile = new File(LOCAL_DB_PATH);
            String dbPath = localFile.exists() ? localFile.getAbsolutePath() : DEFAULT_DB_PATH;

            String url = "jdbc:ucanaccess://" + dbPath;
            conn = DriverManager.getConnection(url);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(
                null,
                "UCanAccess JDBC Driver not found!\nPlease add ucanaccess JAR libraries to your NetBeans project.\nDetails: " + ex.getMessage(),
                "Driver Error",
                JOptionPane.ERROR_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                null,
                "Failed to connect to MS Access Database (HospitalDB.accdb).\nEnsure HospitalDB.accdb exists in the project folder or C:\\HospitalDB\\.\nDetails: " + ex.getMessage(),
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
        return conn;
    }
}


// --- FILE 2: LoginFrame.java ---
package hospitalmanagement;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

/**
 * Login Frame - Authenticates system users against the MS Access 'Users' table.
 * Course: CNET323 Advanced Programming - Assignment 2
 * Student: HAYF MOFLEH ALSHAHRANI (ID: 202209302)
 */
public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JCheckBox chkShowPassword;
    private JButton btnLogin;
    private JButton btnClear;
    private JButton btnExit;
    private JLabel lblStatus;

    public LoginFrame() {
        initComponents();
        setLocationRelativeTo(null); // Center window on screen
    }

    private void initComponents() {
        setTitle("Hospital Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 390);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(new Color(244, 247, 250));

        // Top Header Banner
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(18, 68, 114));
        headerPanel.setBounds(0, 0, 480, 82);
        headerPanel.setLayout(null);

        JLabel lblTitle = new JLabel("JAZAN GENERAL HOSPITAL", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(20, 14, 440, 28);
        headerPanel.add(lblTitle);

        JLabel lblSubtitle = new JLabel("Administrator & Staff Portal | MS Access Connected", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitle.setForeground(new Color(200, 222, 242));
        lblSubtitle.setBounds(20, 45, 440, 20);
        headerPanel.add(lblSubtitle);

        add(headerPanel);

        // Form Card Panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(214, 222, 232), 1));
        formPanel.setBounds(35, 102, 410, 205);
        formPanel.setLayout(null);

        JLabel lblLoginHeader = new JLabel("Sign In to Continue");
        lblLoginHeader.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblLoginHeader.setForeground(new Color(18, 68, 114));
        lblLoginHeader.setBounds(25, 15, 250, 24);
        formPanel.add(lblLoginHeader);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsername.setForeground(new Color(50, 60, 72));
        lblUsername.setBounds(25, 55, 95, 28);
        formPanel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtUsername.setBounds(125, 55, 255, 30);
        formPanel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setForeground(new Color(50, 60, 72));
        lblPassword.setBounds(25, 100, 95, 28);
        formPanel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPassword.setBounds(125, 100, 255, 30);
        formPanel.add(txtPassword);

        chkShowPassword = new JCheckBox("Show Password");
        chkShowPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkShowPassword.setBackground(Color.WHITE);
        chkShowPassword.setBounds(125, 135, 140, 22);
        chkShowPassword.addActionListener((ActionEvent e) -> {
            if (chkShowPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('\u2022');
            }
        });
        formPanel.add(chkShowPassword);

        // Action Buttons
        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogin.setBackground(new Color(18, 102, 179));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBounds(125, 165, 95, 30);
        btnLogin.addActionListener(this::handleLogin);
        formPanel.add(btnLogin);

        btnClear = new JButton("Clear");
        btnClear.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnClear.setBackground(new Color(230, 235, 240));
        btnClear.setForeground(new Color(40, 48, 58));
        btnClear.setFocusPainted(false);
        btnClear.setBounds(228, 165, 72, 30);
        btnClear.addActionListener((ActionEvent e) -> {
            txtUsername.setText("");
            txtPassword.setText("");
            lblStatus.setText("Fields cleared. Enter credentials.");
            txtUsername.requestFocus();
        });
        formPanel.add(btnClear);

        btnExit = new JButton("Exit");
        btnExit.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnExit.setBackground(new Color(217, 83, 79));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);
        btnExit.setBounds(308, 165, 72, 30);
        btnExit.addActionListener((ActionEvent e) -> System.exit(0));
        formPanel.add(btnExit);

        add(formPanel);

        // Status Footer
        lblStatus = new JLabel("Ready. Connect to HospitalDB.accdb", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblStatus.setForeground(new Color(90, 102, 118));
        lblStatus.setBounds(35, 318, 410, 24);
        add(lblStatus);

        getRootPane().setDefaultButton(btnLogin);
    }

    private void handleLogin(ActionEvent evt) {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter both Username and Password.",
                "Validation Warning",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String sql = "SELECT UserID, FullName, Role FROM Users WHERE Username = ? AND Password = ?";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                lblStatus.setText("Database connection failed.");
                return;
            }

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, username);
                pst.setString(2, password);

                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        String fullName = rs.getString("FullName");
                        String role = rs.getString("Role");

                        if (!"Administrator".equalsIgnoreCase(role)) {
                            JOptionPane.showMessageDialog(
                                this,
                                "Access Denied! Only Administrator accounts can open the Admin Dashboard.",
                                "Authorization Error",
                                JOptionPane.ERROR_MESSAGE
                            );
                            return;
                        }

                        JOptionPane.showMessageDialog(
                            this,
                            "Login Successful!\nWelcome, " + fullName + " (" + role + ").",
                            "Authentication Succeeded",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        // Open Administrator Frame and close Login Frame
                        AdminDashboardFrame adminFrame = new AdminDashboardFrame(fullName);
                        adminFrame.setVisible(true);
                        this.dispose();
                    } else {
                        lblStatus.setText("Invalid username or password.");
                        JOptionPane.showMessageDialog(
                            this,
                            "Invalid Username or Password. Please try again.",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "SQL Query Error during login: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}


// --- FILE 3: AdminDashboardFrame.java ---
package hospitalmanagement;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 * Administrator Dashboard Frame - Retrieves records from MS Access 'Patients' table
 * and displays them inside a JTable with search, refresh, insert, and delete capabilities.
 * Course: CNET323 Advanced Programming - Assignment 2
 * Student: HAYF MOFLEH ALSHAHRANI (ID: 202209302)
 */
public class AdminDashboardFrame extends JFrame {

    private final String adminName;
    private JTable tblPatients;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;
    private JComboBox<String> cmbDepartment;
    private JLabel lblRecordCount;

    public AdminDashboardFrame(String adminName) {
        this.adminName = (adminName == null || adminName.isEmpty()) ? "Administrator" : adminName;
        initComponents();
        setLocationRelativeTo(null);
        loadPatientsData("", "All Departments");
    }

    public AdminDashboardFrame() {
        this("HAYF MOFLEH ALSHAHRANI");
    }

    private void initComponents() {
        setTitle("Hospital Management System - Administrator Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 600);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(new Color(244, 247, 250));

        // Top Navigation Bar
        JPanel topBar = new JPanel();
        topBar.setBackground(new Color(18, 68, 114));
        topBar.setBounds(0, 0, 980, 72);
        topBar.setLayout(null);

        JLabel lblHeader = new JLabel("ADMINISTRATOR DASHBOARD - PATIENT RECORDS");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 19));
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setBounds(25, 12, 560, 26);
        topBar.add(lblHeader);

        JLabel lblSubHeader = new JLabel("Database: HospitalDB.accdb | Table: Patients (JTable Live View)");
        lblSubHeader.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubHeader.setForeground(new Color(198, 220, 242));
        lblSubHeader.setBounds(25, 40, 480, 20);
        topBar.add(lblSubHeader);

        JLabel lblWelcome = new JLabel("Logged in as: " + adminName, SwingConstants.RIGHT);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblWelcome.setForeground(new Color(255, 232, 163));
        lblWelcome.setBounds(580, 14, 270, 22);
        topBar.add(lblWelcome);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setBackground(new Color(217, 83, 79));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setBounds(865, 18, 88, 34);
        btnLogout.addActionListener((ActionEvent e) -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });
        topBar.add(btnLogout);

        add(topBar);

        // Search & Action Toolbar Panel
        JPanel toolPanel = new JPanel();
        toolPanel.setBackground(Color.WHITE);
        toolPanel.setBorder(BorderFactory.createLineBorder(new Color(214, 222, 232), 1));
        toolPanel.setBounds(22, 88, 935, 58);
        toolPanel.setLayout(null);

        JLabel lblSearch = new JLabel("Search Name/ID:");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblSearch.setBounds(15, 16, 108, 26);
        toolPanel.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtSearch.setBounds(125, 15, 185, 28);
        toolPanel.add(txtSearch);

        JLabel lblDept = new JLabel("Department:");
        lblDept.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblDept.setBounds(325, 16, 80, 26);
        toolPanel.add(lblDept);

        cmbDepartment = new JComboBox<>(new String[]{
            "All Departments", "Cardiology", "Neurology", "Pediatrics",
            "Orthopedics", "Emergency", "General Medicine"
        });
        cmbDepartment.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbDepartment.setBounds(408, 15, 150, 28);
        toolPanel.add(cmbDepartment);

        JButton btnSearch = new JButton("Filter / Search");
        btnSearch.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSearch.setBackground(new Color(18, 102, 179));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.setBounds(570, 15, 120, 28);
        btnSearch.addActionListener((ActionEvent e) ->
            loadPatientsData(txtSearch.getText().trim(), cmbDepartment.getSelectedItem().toString())
        );
        toolPanel.add(btnSearch);

        JButton btnRefresh = new JButton("Refresh All");
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRefresh.setBackground(new Color(40, 148, 92));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBounds(700, 15, 105, 28);
        btnRefresh.addActionListener((ActionEvent e) -> {
            txtSearch.setText("");
            cmbDepartment.setSelectedIndex(0);
            loadPatientsData("", "All Departments");
        });
        toolPanel.add(btnRefresh);

        JButton btnDelete = new JButton("Delete Row");
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDelete.setBackground(new Color(192, 68, 64));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);
        btnDelete.setBounds(815, 15, 105, 28);
        btnDelete.addActionListener(this::deleteSelectedPatient);
        toolPanel.add(btnDelete);

        add(toolPanel);

        // JTable Setup for Displaying MS Access Records
        String[] columns = {
            "Patient ID", "Full Name", "Age", "Gender",
            "Department", "Assigned Doctor", "Admission Date", "Status", "Phone"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make JTable read-only for clean display
            }
        };

        tblPatients = new JTable(tableModel);
        tblPatients.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblPatients.setRowHeight(28);
        tblPatients.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPatients.setGridColor(new Color(224, 230, 238));
        tblPatients.setSelectionBackground(new Color(212, 232, 252));
        tblPatients.setSelectionForeground(Color.BLACK);

        JTableHeader header = tblPatients.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(28, 84, 136));
        header.setForeground(Color.WHITE);

        // Set preferred column widths
        int[] colWidths = {80, 155, 45, 65, 115, 145, 100, 115, 110};
        for (int i = 0; i < colWidths.length; i++) {
            tblPatients.getColumnModel().getColumn(i).setPreferredWidth(colWidths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(tblPatients);
        scrollPane.setBounds(22, 160, 935, 355);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 210, 222), 1));
        add(scrollPane);

        // Bottom Status Bar
        lblRecordCount = new JLabel("Total Records Retrieved from MS Access: 0");
        lblRecordCount.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblRecordCount.setForeground(new Color(18, 68, 114));
        lblRecordCount.setBounds(25, 526, 480, 25);
        add(lblRecordCount);

        JLabel lblStudentFooter = new JLabel("CNET323 Advanced Programming | HAYF MOFLEH ALSHAHRANI (202209302)", SwingConstants.RIGHT);
        lblStudentFooter.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblStudentFooter.setForeground(new Color(100, 112, 126));
        lblStudentFooter.setBounds(500, 526, 455, 25);
        add(lblStudentFooter);
    }

    /**
     * Retrieves patient records from MS Access 'Patients' table and populates the JTable.
     */
    private void loadPatientsData(String keyword, String department) {
        tableModel.setRowCount(0); // Clear existing rows

        StringBuilder sql = new StringBuilder(
            "SELECT PatientID, FullName, Age, Gender, Department, AssignedDoctor, AdmissionDate, Status, Phone FROM Patients WHERE 1=1"
        );

        boolean hasKeyword = keyword != null && !keyword.isEmpty();
        boolean hasDept = department != null && !"All Departments".equals(department);

        if (hasKeyword) {
            sql.append(" AND (FullName LIKE ? OR PatientID LIKE ?)");
        }
        if (hasDept) {
            sql.append(" AND Department = ?");
        }
        sql.append(" ORDER BY PatientID ASC");

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return;
            }

            try (PreparedStatement pst = conn.prepareStatement(sql.toString())) {
                int paramIndex = 1;
                if (hasKeyword) {
                    pst.setString(paramIndex++, "%" + keyword + "%");
                    pst.setString(paramIndex++, "%" + keyword + "%");
                }
                if (hasDept) {
                    pst.setString(paramIndex++, department);
                }

                try (ResultSet rs = pst.executeQuery()) {
                    int count = 0;
                    while (rs.next()) {
                        Object[] row = {
                            rs.getString("PatientID"),
                            rs.getString("FullName"),
                            rs.getInt("Age"),
                            rs.getString("Gender"),
                            rs.getString("Department"),
                            rs.getString("AssignedDoctor"),
                            rs.getString("AdmissionDate"),
                            rs.getString("Status"),
                            rs.getString("Phone")
                        };
                        tableModel.addRow(row);
                        count++;
                    }
                    lblRecordCount.setText("Total Records Retrieved from MS Access: " + count);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error retrieving records from MS Access: " + ex.getMessage(),
                "Query Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Deletes the currently selected patient record from MS Access and refreshes JTable.
     */
    private void deleteSelectedPatient(ActionEvent evt) {
        int selectedRow = tblPatients.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Please select a patient row in the JTable first.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String patientId = tableModel.getValueAt(selectedRow, 0).toString();
        String patientName = tableModel.getValueAt(selectedRow, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete record " + patientId + " (" + patientName + ")?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM Patients WHERE PatientID = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, patientId);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record deleted successfully.");
                loadPatientsData(txtSearch.getText().trim(), cmbDepartment.getSelectedItem().toString());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Failed to delete record: " + ex.getMessage(),
                    "Delete Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
