package Interfaz;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.File;
import java.net.URL;
import java.util.Date;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import Clases.DataBaseFunctions;
import Clases.Producto;
import static Interfaz.LogIn.inventory;
import static Interfaz.LogIn.userActual;
/**
 *
 * @author elean
 */
public class MenuInventario extends javax.swing.JFrame {

    public MenuInventario() {
        initComponents();
        setLocationRelativeTo(null);
    }
    int itemIndex = -1;
    DefaultListModel<String> model = new DefaultListModel<>();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ActivarProductoButton = new javax.swing.JButton();
        DesactivarProductoButton = new javax.swing.JButton();
        EliminarButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        InventoryList = new javax.swing.JList<>();
        ImageLabel = new javax.swing.JLabel();
        SalirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(19, 64, 116));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Inventario");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        ActivarProductoButton.setBackground(new java.awt.Color(109, 157, 197));
        ActivarProductoButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        ActivarProductoButton.setForeground(new java.awt.Color(255, 255, 255));
        ActivarProductoButton.setText("Activar Producto");
        ActivarProductoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ActivarProductoButtonActionPerformed(evt);
            }
        });
        jPanel1.add(ActivarProductoButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 260, 44));

        DesactivarProductoButton.setBackground(new java.awt.Color(109, 157, 197));
        DesactivarProductoButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        DesactivarProductoButton.setForeground(new java.awt.Color(255, 255, 255));
        DesactivarProductoButton.setText("Desactivar Producto");
        DesactivarProductoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DesactivarProductoButtonActionPerformed(evt);
            }
        });
        jPanel1.add(DesactivarProductoButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, 260, 44));

        EliminarButton.setBackground(new java.awt.Color(109, 157, 197));
        EliminarButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        EliminarButton.setForeground(new java.awt.Color(255, 255, 255));
        EliminarButton.setText("Eliminar Producto");
        EliminarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(EliminarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, 260, 44));

        InventoryList.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        InventoryList.setModel(model);
        for(int i=0;i<inventory.size();i++){
            String element="Codigo: "+String.valueOf(inventory.get(i).getCodigo())+", Nombre: "+inventory.get(i).getNombre()+", Categoria: "+inventory.get(i).getCategoria()+", Marca: "+inventory.get(i).getMarca()+", Costo: "+String.valueOf(inventory.get(i).getCosto())+", Precio: "+
            String.valueOf(inventory.get(i).getPrecio())+", Cantidad: "+String.valueOf(inventory.get(i).getCantidad());
            if(inventory.get(i).isActivo()){
                element+=", Estado: Activo";
            }else{
                element+=", Estado: Inactivo";
            }
            model.addElement(element);
        }
        InventoryList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                InventoryListValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(InventoryList);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 750, 168));
        jPanel1.add(ImageLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 280, 215, 168));

        SalirButton.setBackground(new java.awt.Color(109, 157, 197));
        SalirButton.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        SalirButton.setForeground(new java.awt.Color(255, 255, 255));
        SalirButton.setText("«");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });
        jPanel1.add(SalirButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 20, 80, 44));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ActivarProductoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ActivarProductoButtonActionPerformed
        if (itemIndex < 0 || itemIndex >= inventory.size()) {
            JOptionPane.showMessageDialog(this, "Escoja un producto del inventario.");
        } else {
            inventory.get(itemIndex).activoTrue();
            Date fecha = new Date();
            try {
                java.sql.Date fechaSQL = new java.sql.Date(fecha.getTime());
                DataBaseFunctions db = new DataBaseFunctions();
                db.updateInventario(
                        inventory.get(itemIndex).getCodigo(),
                        inventory.get(itemIndex).isActivo(),
                        inventory.get(itemIndex).getCantidad(),
                        userActual.getUser()
                );
                db.shutdown();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error.");
            }

            String element = "Codigo: " + inventory.get(itemIndex).getCodigo()
                    + ", Nombre: " + inventory.get(itemIndex).getNombre()
                    + ", Categoria: " + inventory.get(itemIndex).getCategoria()
                    + ", Marca: " + inventory.get(itemIndex).getMarca()
                    + ", Costo: " + inventory.get(itemIndex).getCosto()
                    + ", Precio: " + inventory.get(itemIndex).getPrecio()
                    + ", Cantidad: " + inventory.get(itemIndex).getCantidad()
                    + ", Estado: Activo";
            model.setElementAt(element, itemIndex);
        }

        itemIndex = -1;
        InventoryList.clearSelection();
    }//GEN-LAST:event_ActivarProductoButtonActionPerformed

    private void DesactivarProductoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DesactivarProductoButtonActionPerformed
        if (itemIndex < 0 || itemIndex >= inventory.size()) {
        JOptionPane.showMessageDialog(this, "Escoja un producto del inventario.");
    } else {
        inventory.get(itemIndex).activoFalse();
        Date fecha = new Date();

        try {
            java.sql.Date fechaSQL = new java.sql.Date(fecha.getTime());
            DataBaseFunctions db = new DataBaseFunctions();
            db.updateInventario(
                inventory.get(itemIndex).getCodigo(),
                inventory.get(itemIndex).isActivo(),
                inventory.get(itemIndex).getCantidad(),
                userActual.getUser()
            );
            db.shutdown();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar inventario.");
        }

        String element = "Codigo: " + inventory.get(itemIndex).getCodigo()
                + ", Nombre: " + inventory.get(itemIndex).getNombre()
                + ", Categoria: " + inventory.get(itemIndex).getCategoria()
                + ", Marca: " + inventory.get(itemIndex).getMarca()
                + ", Costo: " + inventory.get(itemIndex).getCosto()
                + ", Precio: " + inventory.get(itemIndex).getPrecio()
                + ", Cantidad: " + inventory.get(itemIndex).getCantidad()
                + ", Estado: Inactivo";
        model.setElementAt(element, itemIndex);
    }

    itemIndex = -1;
    InventoryList.clearSelection();
    }//GEN-LAST:event_DesactivarProductoButtonActionPerformed

    private void EliminarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarButtonActionPerformed
        if(itemIndex==-1){
            JOptionPane.showMessageDialog(this, "Escoja un producto del inventario.");
        }else{
            int respuesta=JOptionPane.showConfirmDialog(this, "¿Desea eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if(respuesta==JOptionPane.YES_OPTION){
                try{
                    DataBaseFunctions db=new DataBaseFunctions();
                    db.deleteFromInventario(inventory.get(itemIndex).getCodigo());
                    db.shutdown();
                }catch(Exception e){
                    JOptionPane.showMessageDialog(this, "Error.");
                }
                inventory.remove(itemIndex);
                model.removeElementAt(itemIndex);
            }
        }
        itemIndex=-1;
        InventoryList.clearSelection();
    }//GEN-LAST:event_EliminarButtonActionPerformed

    private void InventoryListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_InventoryListValueChanged
        if (!evt.getValueIsAdjusting()) {
            itemIndex = InventoryList.getSelectedIndex();

            if (itemIndex >= 0 && itemIndex < inventory.size()) {
                String imagen = inventory.get(itemIndex).getImageName();
                if (imagen != null && !imagen.isEmpty()) {
                    String ruta = "src/main/java/Imagenes/" + imagen;
                    File file = new File(ruta);
                    if (file.exists()) {
                        ImageIcon icon = new ImageIcon(ruta);
                        Image image = icon.getImage();
                        Image scaledImage = image.getScaledInstance(215, 168, Image.SCALE_SMOOTH);
                        icon = new ImageIcon(scaledImage);
                        ImageLabel.setIcon(icon);
                    } else {
                        ImageLabel.setIcon(null);
                        JOptionPane.showMessageDialog(this, "Imagen no encontrada: " + imagen);
                    }
                } else {
                    ImageLabel.setIcon(null);
                }
            }
        }
    }//GEN-LAST:event_InventoryListValueChanged

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.setVisible(false);
        new MenuPrincipal().setVisible(true);
    }//GEN-LAST:event_SalirButtonActionPerformed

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
            java.util.logging.Logger.getLogger(MenuInventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuInventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuInventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuInventario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuInventario().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ActivarProductoButton;
    private javax.swing.JButton DesactivarProductoButton;
    private javax.swing.JButton EliminarButton;
    private javax.swing.JLabel ImageLabel;
    private javax.swing.JList<String> InventoryList;
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
