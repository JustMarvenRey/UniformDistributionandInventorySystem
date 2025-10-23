/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package uniformdistribution.inventorysystem;
import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.DriverManager;
public class AddUniforms extends javax.swing.JFrame {
   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AddUniforms.class.getName());

    public AddUniforms() {
        initComponents();
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jQuantity = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        comboSize = new javax.swing.JComboBox<>();
        comboUniformName = new javax.swing.JComboBox<>();
        comboUniformType = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("First Name:");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("UniformType:");

        jQuantity.setBackground(new java.awt.Color(255, 255, 255));
        jQuantity.setForeground(new java.awt.Color(0, 0, 0));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("UniformName:");

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Size:");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Quantity:");

        comboSize.setBackground(new java.awt.Color(255, 255, 255));
        comboSize.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        comboSize.setForeground(new java.awt.Color(0, 0, 0));
        comboSize.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "---Select Option---", "XS", "S", "M", "L", "XL", "XXL" }));

        comboUniformName.setBackground(new java.awt.Color(255, 255, 255));
        comboUniformName.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        comboUniformName.setForeground(new java.awt.Color(0, 0, 0));
        comboUniformName.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "---Select Option---" }));

        comboUniformType.setBackground(new java.awt.Color(255, 255, 255));
        comboUniformType.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        comboUniformType.setForeground(new java.awt.Color(0, 0, 0));
        comboUniformType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "---Select Option---", "Regular Uniform", "PE Uniform", "Departmental Uniform" }));
        comboUniformType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboUniformTypeActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("Save");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(204, 204, 204));
        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(0, 0, 0));
        jButton2.setText("Back");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(comboUniformName, javax.swing.GroupLayout.Alignment.LEADING, 0, 468, Short.MAX_VALUE)
                            .addComponent(jQuantity, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboSize, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(comboUniformType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(193, 193, 193)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 250, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(101, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(comboUniformType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(comboUniformName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(comboSize, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(131, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
         
    
    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         try {
    
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/uniform_system", "root", "");

    
    String selectedType = (String) comboUniformType.getSelectedItem();
    String uniformName = (String) comboUniformName.getSelectedItem();
    String size = (String) comboSize.getSelectedItem();
    int quantity = Integer.parseInt(jQuantity.getText().trim());

    
    if (selectedType == null || uniformName == null || size == null || quantity <= 0) {
        JOptionPane.showMessageDialog(this, "Please fill all fields correctly.", "Missing Data", JOptionPane.WARNING_MESSAGE);
        return;
    }

    
    int typeId = -1;
    String checkTypeQuery = "SELECT type_id FROM uniform_type WHERE LOWER(type_name) = LOWER(?)";
    try (PreparedStatement pstType = con.prepareStatement(checkTypeQuery)) {
        pstType.setString(1, selectedType);
        ResultSet rsType = pstType.executeQuery();
        if (rsType.next()) {
            typeId = rsType.getInt("type_id");
        } else {
            
            String insertTypeQuery = "INSERT INTO uniform_type (type_name) VALUES (?)";
            try (PreparedStatement insertTypeStmt = con.prepareStatement(insertTypeQuery, Statement.RETURN_GENERATED_KEYS)) {
                insertTypeStmt.setString(1, selectedType);
                insertTypeStmt.executeUpdate();
                ResultSet generatedKeys = insertTypeStmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    typeId = generatedKeys.getInt(1);
                }
                generatedKeys.close();
            }
        }
        rsType.close();
    }

    if (typeId == -1) {
        JOptionPane.showMessageDialog(this, "Failed to retrieve or insert uniform type.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String checkUniformQuery = "SELECT COUNT(*) FROM uniform_inventory WHERE type_id = ? AND uniform_name = ? AND size = ?";
    try (PreparedStatement checkStmt = con.prepareStatement(checkUniformQuery)) {
        checkStmt.setInt(1, typeId);
        checkStmt.setString(2, uniformName);
        checkStmt.setString(3, size);
        ResultSet rsCheck = checkStmt.executeQuery();
        if (rsCheck.next() && rsCheck.getInt(1) > 0) {
            JOptionPane.showMessageDialog(this,
                "This uniform already exists in the inventory.",
                "Duplicate Entry",
                JOptionPane.WARNING_MESSAGE);
            rsCheck.close();
            return;
        }
        rsCheck.close();
    }

    String insertQuery = "INSERT INTO uniform_inventory (type_id, uniform_name, size, quantity) VALUES (?, ?, ?, ?)";
    try (PreparedStatement insertStmt = con.prepareStatement(insertQuery)) {
        insertStmt.setInt(1, typeId);
        insertStmt.setString(2, uniformName);
        insertStmt.setString(3, size);
        insertStmt.setInt(4, quantity);

        int rowsInserted = insertStmt.executeUpdate();
        if (rowsInserted > 0) {
            JOptionPane.showMessageDialog(this, "Uniform added successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add uniform.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    con.close();

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Quantity must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}
    }//GEN-LAST:event_jButton1ActionPerformed

    private void comboUniformTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboUniformTypeActionPerformed
         if (comboUniformType.getSelectedIndex() == -1) return;

    String selectedType = (String) comboUniformType.getSelectedItem();
    if (selectedType == null || selectedType.trim().isEmpty()) return;

    comboUniformName.removeAllItems();

    if (selectedType.equalsIgnoreCase("Regular Uniform"
            + ""
            + ""
            + ""
            + "")) {
        comboUniformName.addItem("White Polo");
        comboUniformName.addItem("Black Pants");
        comboUniformName.addItem("Green Polo");
        comboUniformName.addItem("Blouse");
        comboUniformName.addItem("Skirt");
        comboUniformName.addItem("Set(Blouse and Skirt)");
        comboUniformName.addItem("Set(Green Polo and Black Pants)");
    } else if (selectedType.equalsIgnoreCase("PE Uniform")) {
        comboUniformName.addItem("PE Shirt");
        comboUniformName.addItem("PE Pants");
        comboUniformName.addItem("Set PE Shirt and Pe Pants");
    } else if (selectedType.equalsIgnoreCase("Departmental Uniform")) {
        comboUniformName.addItem("CRIM Type B (2nd Year)");
        comboUniformName.addItem("CRIM Type B (3rd Year)");
        comboUniformName.addItem("Chef Uniform (Kitchen Department)");
        comboUniformName.addItem("Service uniform (Food & Beverage)");
        comboUniformName.addItem("Yellow Polo shirt (Department T-shirt)");
        comboUniformName.addItem("Nursing Uniform");
        comboUniformName.addItem("Medical Technology Uniform");
        comboUniformName.addItem("Pharma Uniform");
        comboUniformName.addItem("Psycology Uniform");
    }

    }//GEN-LAST:event_comboUniformTypeActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Inventory back = new Inventory();
    back.setLocationRelativeTo(null);
    back.setVisible(true);
    this.dispose();        
    }//GEN-LAST:event_jButton2ActionPerformed
      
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
        java.awt.EventQueue.invokeLater(() -> new AddUniforms().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> comboSize;
    private javax.swing.JComboBox<String> comboUniformName;
    private javax.swing.JComboBox<String> comboUniformType;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jQuantity;
    // End of variables declaration//GEN-END:variables
}
