package Interfaz;

import java.math.BigDecimal;
import java.util.Date;
import javax.swing.JOptionPane;
import Clases.DataBaseFunctions;
import Clases.Producto;
import static Interfaz.LogIn.inventory;
import static Interfaz.LogIn.userActual;
import static Interfaz.LogIn.users;
/**
 *
 * @author elean
 */
public class AddProducto extends javax.swing.JFrame {

    public AddProducto() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        AgregarButton = new javax.swing.JButton();
        CancelarButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        NombreTextField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        MarcaTextField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        CostoTextField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        ProveedorTextField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        CantidadTextField = new javax.swing.JTextField();
        CategoriaComboBox = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(19, 64, 116));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Añadir Producto");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 20, -1, -1));

        AgregarButton.setBackground(new java.awt.Color(109, 157, 197));
        AgregarButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        AgregarButton.setForeground(new java.awt.Color(255, 255, 255));
        AgregarButton.setText("Agregar");
        AgregarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(AgregarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(49, 416, 140, 47));

        CancelarButton.setBackground(new java.awt.Color(109, 157, 197));
        CancelarButton.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        CancelarButton.setForeground(new java.awt.Color(255, 255, 255));
        CancelarButton.setText("«");
        CancelarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(CancelarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 10, 50, 47));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Nombre del Producto:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        NombreTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(NombreTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 100, 410, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Marca del Producto:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, -1, -1));

        MarcaTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(MarcaTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 140, 430, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Costo del Producto:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, -1, -1));

        CostoTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(CostoTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 180, 430, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Nombre del Proveedor:");
        if(userActual.getRol().equals("Proveedor")){
            jLabel4.setVisible(false);
        }
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, -1, -1));

        if(userActual.getRol().equals("Proveedor")){
            ProveedorTextField.setVisible(false);
        }
        ProveedorTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(ProveedorTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 300, 400, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Cantidad del Producto:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        CantidadTextField.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jPanel1.add(CantidadTextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 220, 400, -1));

        CategoriaComboBox.setBackground(new java.awt.Color(109, 157, 197));
        CategoriaComboBox.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        CategoriaComboBox.setForeground(new java.awt.Color(255, 255, 255));
        CategoriaComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Telefono", "Laptop", "USB", "Teclado", "Monitor", "Auriculares", "Mouse", "Otro" }));
        jPanel1.add(CategoriaComboBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 260, 220, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Categoria del Producto:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 700, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void AgregarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarButtonActionPerformed
        boolean existe = false;
        boolean aumentarCantidad = false;
        int pos = 0;
        String nombre = NombreTextField.getText();

        for (int i = 0; i < inventory.size(); i++) {
            if (nombre.equalsIgnoreCase(inventory.get(i).getNombre())) {
                aumentarCantidad = true;
                pos = i;
                break;
            }
        }

        String proveedor;
        if (userActual.getRol().equals("Proveedor")) {
            proveedor = userActual.getUser();
        } else {
            proveedor = ProveedorTextField.getText();
        }
        
        int codigo=0;
        for (int i = 0; i < users.size(); i++) {
            if (proveedor.equalsIgnoreCase(users.get(i).getUser()) && !users.get(i).getRol().equals("Cliente")) {
                existe = true;
                codigo=users.get(i).getCodigo();
            }
        }

        if (!existe) {
            JOptionPane.showMessageDialog(this, "El proveedor no existe.");
        } else {
            String marca = MarcaTextField.getText();
            String categoria = CategoriaComboBox.getSelectedItem().toString();

            try {
                int cantidad = Integer.parseInt(CantidadTextField.getText());
                if (cantidad > 0) {
                    double costo = Double.parseDouble(CostoTextField.getText());
                    double precio = costo * 0.3 + costo;
                    Date fecha = new Date();
                    java.sql.Date fechaSQL = new java.sql.Date(fecha.getTime());

                    if (!aumentarCantidad) {
                        Producto nuevoProducto = new Producto(
                                inventory.size() + 1, nombre, true,
                                (float) costo, categoria, marca, (float) precio
                        );
                        nuevoProducto.setCantidad(cantidad);
                        nuevoProducto.setFechaDeCreacion(fecha);
                        nuevoProducto.setFechaDeActualizacion(fecha);
                        nuevoProducto.addImage();

                        inventory.add(nuevoProducto);

                        try {
                            DataBaseFunctions db = new DataBaseFunctions();
                            db.insertInventario(nuevoProducto.getCodigo(), nombre, (float) costo,
                                    categoria, marca, (float) precio, "Activo", userActual.getUser(), cantidad);
                            db.insertAuditoria("ENTRADA", nombre, cantidad, BigDecimal.valueOf(costo), BigDecimal.valueOf(precio), userActual.getUser());
                            db.insertCompra(codigo, BigDecimal.valueOf(precio * cantidad), userActual.getUser());
                            db.insertDetalleCompra(nuevoProducto.getCodigo(), 2, nombre, cantidad, BigDecimal.valueOf(precio * cantidad), userActual.getUser());
                            db.insertAjuste("ENTRADA",BigDecimal.valueOf(precio * cantidad), userActual.getUser());
                            db.insertDetalleAjuste(nuevoProducto.getCodigo(), 3, nombre, cantidad);
                            db.shutdown();
                        } catch (Exception e) {
                            e.printStackTrace(); // <--- Imprime el error en consola
                            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
                        }
                        JOptionPane.showMessageDialog(this, "Se agrego el producto con exito. ");
                    } else {
                        int respuesta = JOptionPane.showConfirmDialog(this, "Este producto ya existe. ¿Desea aumentar su cantidad?", "Confirmar", JOptionPane.YES_NO_OPTION);
                        if (respuesta == JOptionPane.YES_OPTION) {
                            Producto productoExistente = inventory.get(pos);
                            productoExistente.setCantidad(productoExistente.getCantidad() + cantidad);

                            try {
                                DataBaseFunctions db = new DataBaseFunctions();
                                db.updateInventario(productoExistente.getCodigo(), productoExistente.isActivo(), productoExistente.getCantidad(), userActual.getUser());
                                db.insertAuditoria("ENTRADA", nombre, cantidad, BigDecimal.valueOf(costo), BigDecimal.valueOf(precio), userActual.getUser());
                                db.insertCompra(codigo, BigDecimal.valueOf(precio * cantidad), userActual.getUser());
                                db.insertDetalleCompra(inventory.get(pos).getCodigo(),2,nombre,cantidad,BigDecimal.valueOf(precio * cantidad),userActual.getUser());
                                db.insertAjuste("ENTRADA", BigDecimal.valueOf(precio * cantidad), userActual.getUser());
                                db.insertDetalleAjuste(productoExistente.getCodigo(), 3, nombre, cantidad);
                                db.shutdown();
                            } catch (Exception e) {
                                JOptionPane.showMessageDialog(this,  "Error: " + e.getMessage());
                            }
                            JOptionPane.showMessageDialog(this, "Se agrego la cantidad al producto con exito. ");
                        }
                    }
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Número inválido.");
            }
        }
    }//GEN-LAST:event_AgregarButtonActionPerformed

    private void CancelarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarButtonActionPerformed
        new MenuPrincipal().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_CancelarButtonActionPerformed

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
            java.util.logging.Logger.getLogger(AddProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddProducto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddProducto().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AgregarButton;
    private javax.swing.JButton CancelarButton;
    private javax.swing.JTextField CantidadTextField;
    private javax.swing.JComboBox<String> CategoriaComboBox;
    private javax.swing.JTextField CostoTextField;
    private javax.swing.JTextField MarcaTextField;
    private javax.swing.JTextField NombreTextField;
    private javax.swing.JTextField ProveedorTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
