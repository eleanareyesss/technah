package Interfaz;

import java.util.Date;
import javax.swing.JOptionPane;
import Clases.DataBaseFunctions;
import Clases.Usuario;
import static Interfaz.LogIn.users;
/**
 *
 * @author elean
 */
public class CreateUsuario extends javax.swing.JFrame {

    public CreateUsuario() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        PasswordField = new javax.swing.JPasswordField();
        UserTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        CrearUsuarioButton = new javax.swing.JButton();
        CancelarButton = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        RolComboBox = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        AgeTextField = new javax.swing.JTextField();
        NameTextField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        DireccionTextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        RTNTextField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        TelefonoTextField = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();

        jLabel3.setText("jLabel3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(19, 64, 116));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Crear Usuario");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, -1, -1));

        PasswordField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(PasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, 340, -1));

        UserTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(UserTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 380, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Usuario:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Contraseña:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, -1, -1));

        CrearUsuarioButton.setBackground(new java.awt.Color(109, 157, 197));
        CrearUsuarioButton.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        CrearUsuarioButton.setForeground(new java.awt.Color(255, 255, 255));
        CrearUsuarioButton.setText("Crear");
        CrearUsuarioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CrearUsuarioButtonActionPerformed(evt);
            }
        });
        jPanel1.add(CrearUsuarioButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(536, 430, 150, 56));

        CancelarButton.setBackground(new java.awt.Color(109, 157, 197));
        CancelarButton.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        CancelarButton.setForeground(new java.awt.Color(255, 255, 255));
        CancelarButton.setText("«");
        CancelarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(CancelarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 10, 60, 56));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Tipo:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));

        RolComboBox.setBackground(new java.awt.Color(109, 157, 197));
        RolComboBox.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        RolComboBox.setForeground(new java.awt.Color(255, 255, 255));
        RolComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Proveedor", "Cliente" }));
        RolComboBox.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                RolComboBoxItemStateChanged(evt);
            }
        });
        jPanel1.add(RolComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 260, 210, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Edad:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        AgeTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(AgeTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 220, 144, -1));

        NameTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(NameTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 100, 380, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Nombre:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        DireccionTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(DireccionTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 300, 360, -1));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Dirección:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, -1, -1));

        RTNTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(RTNTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 380, 410, -1));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("RTN:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));

        TelefonoTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(TelefonoTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 340, 360, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Telefono:");
        jLabel9.setVisible(false);
        TelefonoTextField.setVisible(false);
        jLabel8.setVisible(false);
        RTNTextField.setVisible(false);
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void CrearUsuarioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CrearUsuarioButtonActionPerformed
        boolean existe = false;
        String user = UserTextField.getText();
        String nombre = NameTextField.getText();
        String password = PasswordField.getText();

        try {
            int edad = Integer.parseInt(AgeTextField.getText());
            String role = RolComboBox.getSelectedItem().toString();

            for (Usuario u : users) {
                if (user.equals(u.getUser())) {
                    existe = true;
                    break;
                }
            }

            if (existe) {
                JOptionPane.showMessageDialog(this, "El Usuario Ya Existe");
                return;
            }

            String direccion = DireccionTextField.getText();
            String telefono = TelefonoTextField.getText();
            String rtn = RTNTextField.getText();

            if (user.isEmpty() || nombre.isEmpty() || password.isEmpty() || edad < 18) {
                JOptionPane.showMessageDialog(this, "Llenar Todos Los Campos");
                return;
            }

            if (role.equals("Proveedor") && direccion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Dirección requerida para Proveedor.");
                return;
            }

            if (role.equals("Cliente") && (telefono.isEmpty() || rtn.isEmpty())) {
                JOptionPane.showMessageDialog(this, "Teléfono y RTN son requeridos para Cliente.");
                return;
            }

            if (role.equals("Ambos") && (direccion.isEmpty() || telefono.isEmpty() || rtn.isEmpty())) {
                JOptionPane.showMessageDialog(this, "Completa Todos Los Campos");
                return;
            }


            Date fecha = new Date();
            int codigo = users.size() + 1;

            Usuario nuevoUsuario = new Usuario(
                    codigo, nombre, user, password, edad, role, direccion, telefono, rtn,
                    fecha, fecha
            );
            users.add(nuevoUsuario);

            try {
                java.sql.Date fechaSQL = new java.sql.Date(fecha.getTime());
                DataBaseFunctions db = new DataBaseFunctions();
                db.insertUser(
                        nuevoUsuario.getCodigo(),
                        nuevoUsuario.getUser(),
                        nuevoUsuario.getNombre(),
                        nuevoUsuario.getPassword(),
                        nuevoUsuario.getRol(),
                        nuevoUsuario.getEdad(),
                        nuevoUsuario.getRolProveedor() != null ? nuevoUsuario.getRolProveedor().getDireccion() : "",
                        nuevoUsuario.getRolCliente() != null ? nuevoUsuario.getRolCliente().getTelefono() : "",
                        nuevoUsuario.getRolCliente() != null ? nuevoUsuario.getRolCliente().getRTN() : "",
                        new java.sql.Date(nuevoUsuario.getFechaCreacion().getTime()),
                        new java.sql.Date(nuevoUsuario.getFechaActualizacion().getTime())
                );

                db.shutdown();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al Insertar en la Base de Datos");
                return;
            }

            JOptionPane.showMessageDialog(this, "Usuario Creado con Éxito");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Edad Inválida");
        }
    }//GEN-LAST:event_CrearUsuarioButtonActionPerformed

    private void CancelarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarButtonActionPerformed
        this.setVisible(false);
        new LogIn().setVisible(true);
    }//GEN-LAST:event_CancelarButtonActionPerformed

    private void RolComboBoxItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_RolComboBoxItemStateChanged
        String role = RolComboBox.getSelectedItem().toString();
        switch (role) {
            case "Proveedor" -> {
                jLabel7.setVisible(true);
                DireccionTextField.setVisible(true);
                jLabel9.setVisible(false);
                TelefonoTextField.setVisible(false);
                jLabel8.setVisible(false);
                RTNTextField.setVisible(false);
            }
            case "Cliente" -> {
                jLabel7.setVisible(false);
                DireccionTextField.setVisible(false);
                jLabel9.setVisible(true);
                TelefonoTextField.setVisible(true);
                jLabel8.setVisible(true);
                RTNTextField.setVisible(true);
            }
            case "Ambos" -> {
                jLabel7.setVisible(true);
                DireccionTextField.setVisible(true);
                jLabel9.setVisible(true);
                TelefonoTextField.setVisible(true);
                jLabel8.setVisible(true);
                RTNTextField.setVisible(true);
            }
        }
    }//GEN-LAST:event_RolComboBoxItemStateChanged

    /**
     * @param args the command line arguments
     */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(CreateUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CreateUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CreateUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CreateUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CreateUsuario().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AgeTextField;
    private javax.swing.JButton CancelarButton;
    private javax.swing.JButton CrearUsuarioButton;
    private javax.swing.JTextField DireccionTextField;
    private javax.swing.JTextField NameTextField;
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JTextField RTNTextField;
    private javax.swing.JComboBox<String> RolComboBox;
    private javax.swing.JTextField TelefonoTextField;
    private javax.swing.JTextField UserTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
