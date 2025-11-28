package Interfaz;
import Clases.Usuario;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import Clases.DataBaseFunctions;
import Clases.Factura;
import Clases.Producto;
import Clases.Venta;
/**
 *
 * @author elean
 */
public class LogIn extends javax.swing.JFrame {

    public LogIn() {
        initComponents();
    }
    public static ArrayList<Usuario> users=new ArrayList();
    public static ArrayList<Producto> inventory=new ArrayList();
    public static ArrayList<Venta> sales=new ArrayList();
    public static Usuario userActual;
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        PasswordField = new javax.swing.JPasswordField();
        UserTextField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        LoginButton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(700, 500));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(19, 64, 116));
        jPanel1.setMaximumSize(new java.awt.Dimension(700, 500));
        jPanel1.setMinimumSize(new java.awt.Dimension(700, 500));
        jPanel1.setPreferredSize(new java.awt.Dimension(700, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Log In");
        try{
            DataBaseFunctions db=new DataBaseFunctions();
            users=db.getUsers();
            db.shutdown();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Error.");
        }
        try{
            DataBaseFunctions db=new DataBaseFunctions();
            inventory=db.getInventory();
            db.shutdown();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Error.");
        }
        try{
            DataBaseFunctions db=new DataBaseFunctions();
            sales=db.getSales();
            db.shutdown();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Error.");
        }
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 80, -1, -1));

        PasswordField.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(PasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 210, 330, -1));

        UserTextField.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jPanel1.add(UserTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 170, 370, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Usuario:");
        try{
            DataBaseFunctions db=new DataBaseFunctions();
            users=db.getUsers();
            db.shutdown();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        try{
            DataBaseFunctions db=new DataBaseFunctions();
            inventory=db.getInventory();
            db.shutdown();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        try{
            DataBaseFunctions db=new DataBaseFunctions();
            sales=db.getSales();
            db.shutdown();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, -1, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Contraseña:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 220, -1, -1));

        LoginButton.setBackground(new java.awt.Color(109, 157, 197));
        LoginButton.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        LoginButton.setForeground(new java.awt.Color(255, 255, 255));
        LoginButton.setText("Iniciar Sesión");
        LoginButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginButtonActionPerformed(evt);
            }
        });
        jPanel1.add(LoginButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 300, 210, 36));

        jButton1.setBackground(new java.awt.Color(109, 157, 197));
        jButton1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Crear Usuario");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 350, 210, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(714, 507));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void LoginButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginButtonActionPerformed
        boolean existe=false;
        String user=UserTextField.getText();
        String password=PasswordField.getText();
        if(user.isEmpty()||password.isEmpty()){
            JOptionPane.showMessageDialog(this, "Llenar Todos Los Campos");
        }else{
            for(int i=0;i<users.size();i++){
                if(user.equals(users.get(i).getUser())&&password.equals(users.get(i).getPassword())){
                    userActual=users.get(i);
                    JOptionPane.showMessageDialog(this, "Has Iniciado Sesión");
                    new MenuPrincipal().setVisible(true);
                    this.setVisible(false);
                    existe=true;
                    break;
                }else{
                    existe=false;
                }
            }
            if(!existe){
                JOptionPane.showMessageDialog(this, "Usuario Incorrecto");
            }
        }
    }//GEN-LAST:event_LoginButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new CreateUsuario().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LogIn().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton LoginButton;
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JTextField UserTextField;
    private javax.swing.JButton jButton1;
    public static javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    public static javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
