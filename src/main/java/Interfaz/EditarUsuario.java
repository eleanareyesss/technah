package Interfaz;

import java.util.Date;
import javax.swing.JOptionPane;
import Clases.Cliente;
import Clases.DataBaseFunctions;
import Clases.Proveedor;
import Clases.Usuario;
import static Interfaz.LogIn.userActual;
import static Interfaz.LogIn.users;
/**
 *
 * @author elean
 */
public class EditarUsuario extends javax.swing.JFrame {

    public EditarUsuario() {
        initComponents();
        if (userActual.getRol().equals("Cliente") || userActual.getRol().equals("Ambos")) {
            RolComboBox.setSelectedItem("Cliente");
        } else if (userActual.getRol().equals("Proveedor")) {
            RolComboBox.setSelectedItem("Proveedor");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        EditarUsuarioButton = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        CancelarButton = new javax.swing.JButton();
        TelefonoTextField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        RolComboBox = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        AgeTextField = new javax.swing.JTextField();
        NameTextField = new javax.swing.JTextField();
        PasswordField = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        UserTextField = new javax.swing.JTextField();
        DireccionTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        RTNTextField = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        CodigoTextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(19, 64, 116));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Editar Usuario");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 20, -1, -1));

        EditarUsuarioButton.setBackground(new java.awt.Color(109, 157, 197));
        EditarUsuarioButton.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        EditarUsuarioButton.setForeground(new java.awt.Color(255, 255, 255));
        EditarUsuarioButton.setText("Editar");
        EditarUsuarioButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditarUsuarioButtonActionPerformed(evt);
            }
        });
        jPanel1.add(EditarUsuarioButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 440, 170, 36));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("RTN:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 360, -1, -1));

        CancelarButton.setBackground(new java.awt.Color(109, 157, 197));
        CancelarButton.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        CancelarButton.setForeground(new java.awt.Color(255, 255, 255));
        CancelarButton.setText("«");
        CancelarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(CancelarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, 70, 40));

        if(userActual.getRol().equals("Cliente")||userActual.getRol().equals("Ambos")){
            TelefonoTextField.setText(String.valueOf(userActual.getRolCliente().getTelefono()));
            jLabel9.setVisible(true);
            TelefonoTextField.setVisible(true);
        }else if(userActual.getRol().equals("Proveedor")){
            TelefonoTextField.setVisible(false);
            jLabel9.setVisible(false);
        }
        TelefonoTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(TelefonoTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 320, 320, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Tipo:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, -1, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Telefono:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 320, -1, -1));

        if (userActual.getRol().equals("Cliente") || userActual.getRol().equals("Ambos")) {
            RolComboBox.setSelectedItem("Cliente");
        } else if (userActual.getRol().equals("Proveedor")) {
            RolComboBox.setSelectedItem("Proveedor");
        }
        RolComboBox.setBackground(new java.awt.Color(109, 157, 197));
        RolComboBox.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        RolComboBox.setForeground(new java.awt.Color(255, 255, 255));
        RolComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Proveedor", "Cliente" }));
        RolComboBox.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                RolComboBoxItemStateChanged(evt);
            }
        });
        jPanel1.add(RolComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 400, 250, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Edad:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, -1, -1));

        /*if(!userActual.getRol().equals("Administrativo")){
            AgeTextField.setText(String.valueOf(userActual.getEdad()));
        }*/
        AgeTextField.setText(String.valueOf(userActual.getEdad()));
        AgeTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(AgeTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 200, 360, -1));

        if(!userActual.getRol().equals("Administrativo")){
            NameTextField.setText(userActual.getNombre());
        }
        NameTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(NameTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 330, -1));

        if(!userActual.getRol().equals("Administrativo")){
            PasswordField.setText(userActual.getPassword());
        }
        PasswordField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(PasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 160, 300, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Nombre:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        if(!userActual.getRol().equals("Administrativo")){
            UserTextField.setText(userActual.getUser());
        }
        UserTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(UserTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, 330, -1));

        if(userActual.getRol().equals("Proveedor")||userActual.getRol().equals("Ambos")){
            DireccionTextField.setText(String.valueOf(userActual.getRolProveedor().getDireccion()));
        }else if(userActual.getRol().equals("Cliente")){
            DireccionTextField.setVisible(false);
        }
        DireccionTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(DireccionTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 280, 320, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Usuario:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, -1, -1));

        if(userActual.getRol().equals("Proveedor")||userActual.getRol().equals("Ambos")){
            DireccionTextField.setText(String.valueOf(userActual.getRolProveedor().getDireccion()));
        }else if(userActual.getRol().equals("Cliente")){
            DireccionTextField.setVisible(false);
            jLabel7.setVisible(false);
        }
        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Dirección:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, -1, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Contraseña:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, -1, -1));

        if(userActual.getRol().equals("Cliente")||userActual.getRol().equals("Ambos")){
            RTNTextField.setText(String.valueOf(userActual.getRolCliente().getRTN()));
            jLabel8.setVisible(true);
            RTNTextField.setVisible(true);
        }else if(userActual.getRol().equals("Proveedor")){
            RTNTextField.setVisible(false);
            jLabel8.setVisible(false);
        }
        RTNTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(RTNTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 360, 360, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Código:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, -1, -1));

        if(!userActual.getRol().equals("Administrativo")){
            CodigoTextField.setText(String.valueOf(userActual.getCodigo()));
        }
        CodigoTextField.setEditable(false);
        CodigoTextField.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jPanel1.add(CodigoTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 240, 340, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void EditarUsuarioButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditarUsuarioButtonActionPerformed
        boolean existe = false;
        String user = UserTextField.getText();
        String nombre = NameTextField.getText();
        String password = PasswordField.getText();

        try {
            int edad = Integer.parseInt(AgeTextField.getText());
            int codigo = Integer.parseInt(CodigoTextField.getText());
            String role = RolComboBox.getSelectedItem().toString();

            for (Usuario u : users) {
                if (user.equals(u.getUser()) && !user.equals(userActual.getUser())) {
                    existe = true;
                    break;
                }
            }

            if (existe) {
                JOptionPane.showMessageDialog(this, "Usuario ya existe.");
                return;
            }

            String direccion = DireccionTextField.getText();
            String telefono = TelefonoTextField.getText();
            String rtn = RTNTextField.getText();

            // Validación de campos
            if (user.isEmpty() || nombre.isEmpty() || password.isEmpty() || edad < 18) {
                JOptionPane.showMessageDialog(this, "Llenar todos los campos con la información correcta.");
                return;
            }

            if (role.equals("Proveedor") && direccion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Dirección requerida para Proveedor.");
                return;
            }

            if (role.equals("Cliente") && (telefono.isEmpty() || rtn.isEmpty())) {
                JOptionPane.showMessageDialog(this, "Teléfono y RTN requeridos para Cliente.");
                return;
            }

            if (role.equals("Ambos") && (direccion.isEmpty() || telefono.isEmpty() || rtn.isEmpty())) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos para rol Ambos.");
                return;
            }

            if (codigo <= 0 || codigo > users.size()) {
                JOptionPane.showMessageDialog(this, "Ingresar un código de usuario válido.");
                return;
            }

            if (users.get(codigo - 1).getCodigo() == userActual.getCodigo()) {
                Date fecha = new Date();
                try {
                    java.sql.Date fechaSQL = new java.sql.Date(fecha.getTime());
                    DataBaseFunctions db = new DataBaseFunctions();

                    db.updateUser(
                            codigo,user, nombre, password, role, edad,
                            direccion, telefono, rtn, userActual.getUser()
                    );

                    db.shutdown();
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
                    return;
                }

                Usuario actualizado = new Usuario(codigo, nombre,user, password, edad, role, direccion, telefono, rtn, users.get(codigo - 1).getFechaCreacion(), fecha);
                users.set(codigo - 1, actualizado);

                if (!userActual.getRol().equals("Administrativo")) {
                    userActual = actualizado;
                }

                JOptionPane.showMessageDialog(this, "Usuario editado con éxito.");
            } else {
                JOptionPane.showMessageDialog(this, "No tienes permisos para editar este usuario.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Edad inválida.");
        }
    }//GEN-LAST:event_EditarUsuarioButtonActionPerformed

    private void CancelarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarButtonActionPerformed
        this.setVisible(false);
        new MenuPrincipal().setVisible(true);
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
                if (userActual.getRol().equals("Proveedor") || userActual.getRol().equals("Ambos")) {
                    DireccionTextField.setText(String.valueOf(userActual.getRolProveedor().getDireccion()));
                }
            }
            case "Cliente" -> {
                jLabel7.setVisible(false);
                DireccionTextField.setVisible(false);
                jLabel9.setVisible(true);
                TelefonoTextField.setVisible(true);
                jLabel8.setVisible(true);
                RTNTextField.setVisible(true);
                if (userActual.getRol().equals("Cliente") || userActual.getRol().equals("Ambos")) {
                    TelefonoTextField.setText(String.valueOf(userActual.getRolCliente().getTelefono()));
                    RTNTextField.setText(String.valueOf(userActual.getRolCliente().getRTN()));
                }
            }
            case "Ambos" -> {
                jLabel7.setVisible(true);
                DireccionTextField.setVisible(true);
                jLabel9.setVisible(true);
                TelefonoTextField.setVisible(true);
                jLabel8.setVisible(true);
                RTNTextField.setVisible(true);
                if (userActual.getRol().equals("Ambos")) {
                    DireccionTextField.setText(String.valueOf(userActual.getRolProveedor().getDireccion()));
                    TelefonoTextField.setText(String.valueOf(userActual.getRolCliente().getTelefono()));
                    RTNTextField.setText(String.valueOf(userActual.getRolCliente().getRTN()));
                }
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
            java.util.logging.Logger.getLogger(EditarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EditarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EditarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EditarUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EditarUsuario().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AgeTextField;
    private javax.swing.JButton CancelarButton;
    private javax.swing.JTextField CodigoTextField;
    private javax.swing.JTextField DireccionTextField;
    private javax.swing.JButton EditarUsuarioButton;
    private javax.swing.JTextField NameTextField;
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JTextField RTNTextField;
    private javax.swing.JComboBox<String> RolComboBox;
    private javax.swing.JTextField TelefonoTextField;
    private javax.swing.JTextField UserTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
