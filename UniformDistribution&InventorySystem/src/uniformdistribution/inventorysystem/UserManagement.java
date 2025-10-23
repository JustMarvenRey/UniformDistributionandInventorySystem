/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package uniformdistribution.inventorysystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserManagement extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UserManagement.class.getName());
    private UserManagement userManagement;
    
       
    public UserManagement() {
        initComponents();
        loadRequestTable();
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToggleButton4 = new javax.swing.JToggleButton();
        jSplitPane1 = new javax.swing.JSplitPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        requestTable = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jApprove = new javax.swing.JButton();
        jReject = new javax.swing.JButton();
        jBack = new javax.swing.JButton();

        jToggleButton4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jToggleButton4.setText("Mark as Issued");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jSplitPane1.setDividerLocation(150);

        requestTable.setBackground(new java.awt.Color(204, 204, 204));
        requestTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "RequestID", "StudentID", "FirstName", "LastName", "UniformType", "UniformName", "Course", "Quantity", "Status"
            }
        ));
        jScrollPane2.setViewportView(requestTable);

        jSplitPane1.setRightComponent(jScrollPane2);

        jPanel1.setBackground(new java.awt.Color(0, 153, 0));

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Request Management");
        jLabel1.setOpaque(true);

        jApprove.setBackground(new java.awt.Color(204, 204, 204));
        jApprove.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jApprove.setForeground(new java.awt.Color(0, 0, 0));
        jApprove.setText("Approve");
        jApprove.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jApprove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jApproveActionPerformed(evt);
            }
        });

        jReject.setBackground(new java.awt.Color(204, 204, 204));
        jReject.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jReject.setForeground(new java.awt.Color(0, 0, 0));
        jReject.setText("Reject");
        jReject.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jReject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRejectActionPerformed(evt);
            }
        });

        jBack.setBackground(new java.awt.Color(204, 204, 204));
        jBack.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jBack.setForeground(new java.awt.Color(0, 0, 0));
        jBack.setText("Back");
        jBack.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jApprove, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jReject, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jBack, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 28, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(54, 54, 54)
                .addComponent(jApprove, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jReject, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 196, Short.MAX_VALUE)
                .addComponent(jBack, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        jScrollPane1.setViewportView(jPanel1);

        jSplitPane1.setLeftComponent(jScrollPane1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 927, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSplitPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 404, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
   
    private void jApproveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jApproveActionPerformed
        int selectedRow = requestTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a request first.");
        return;
    }

    
    int requestId = (int) requestTable.getValueAt(selectedRow, 0);

    
    String issueDate = JOptionPane.showInputDialog(this, 
        "Enter the uniform release date (YYYY-MM-DD):", 
        "Set Issue Date", 
        JOptionPane.PLAIN_MESSAGE);

    if (issueDate == null || issueDate.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Approval cancelled — no date entered.");
        return;
    }

    
    try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/uniform_system", "root", "")) {

        String sql = "UPDATE student_request SET status = ?, issue_date = ? WHERE request_id = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, "Approved");
        pst.setString(2, issueDate);
        pst.setInt(3, requestId);

        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Request approved successfully!");
            loadRequestTable(); // refresh table
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, 
            "Database Error: " + ex.getMessage(), 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jApproveActionPerformed

    private void jRejectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRejectActionPerformed
        int selectedRow = requestTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "⚠️ Please select a request to reject.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) requestTable.getModel();
    int requestId = (int) model.getValueAt(selectedRow, 0);

    
    int choice = JOptionPane.showConfirmDialog(this,
            "Is the uniform out of stock?",
            "Reject Reason",
            JOptionPane.YES_NO_CANCEL_OPTION,
            JOptionPane.QUESTION_MESSAGE);

    if (choice == JOptionPane.CANCEL_OPTION) {
        return; 
    }

    String status;
    if (choice == JOptionPane.YES_OPTION) {
        status = "Out of Stock";
    } else {
        status = "Rejected";
    }

    String url = "jdbc:mysql://localhost:3306/uniform_system";
    String user = "root";
    String pass = "";

    String sql = "UPDATE student_request SET status = ? WHERE request_id = ?";

    try (Connection con = DriverManager.getConnection(url, user, pass);
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, status);
        pst.setInt(2, requestId);

        int rowsUpdated = pst.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(this,
                    "✅ Request #" + requestId + " has been marked as: " + status);
            loadRequestTable();
        } else {
            JOptionPane.showMessageDialog(this,
                    "⚠️ Request not found or update failed.");
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jRejectActionPerformed

    private void jBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBackActionPerformed
       StaffDashBoard back = new StaffDashBoard();
    back.setLocationRelativeTo(null);
    back.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jBackActionPerformed
   
    private void loadRequestTable() {
    DefaultTableModel model = (DefaultTableModel) requestTable.getModel();
    model.setRowCount(0);

    try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/uniform_system", "root", "")) {

        String sql = "SELECT r.request_id, s.student_id, s.first_name, s.last_name, " +
                     "s.course, ut.type_name, ui.uniform_name, r.quantity, r.status " +
                     "FROM student_request r " +
                     "JOIN student_tb s ON r.student_id = s.student_id " +
                     "JOIN uniform_inventory ui ON r.uniform_id = ui.uniform_id " +
                     "JOIN uniform_type ut ON ui.type_id = ut.type_id";

        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("request_id"),
                rs.getInt("student_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("course"),
                rs.getString("type_name"),
                rs.getString("uniform_name"),
                rs.getInt("quantity"),
                rs.getString("status")
            });
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}  
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new UserManagement().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jApprove;
    private javax.swing.JButton jBack;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton jReject;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JToggleButton jToggleButton4;
    private javax.swing.JTable requestTable;
    // End of variables declaration//GEN-END:variables
}
