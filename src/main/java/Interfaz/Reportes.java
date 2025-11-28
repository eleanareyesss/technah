package Interfaz;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import Clases.Producto;
import Clases.Venta;
import static Interfaz.LogIn.inventory;
import static Interfaz.LogIn.sales;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.itextpdf.text.Document;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import javax.swing.JOptionPane;
/**
 *
 * @author elean
 */
public class Reportes extends javax.swing.JFrame {

    public Reportes() {
        initComponents();
        setLocationRelativeTo(null);
    }
    
    DefaultListModel<String> modelList1=new DefaultListModel();
    DefaultListModel<String> modelList2=new DefaultListModel();
    DefaultListModel<String> modelList3=new DefaultListModel();
    ArrayList<Producto> activeInventory=new ArrayList();

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jList3 = new javax.swing.JList<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        ExcelButton = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        CancelarButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(19, 64, 116));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        for(int i=0;i<inventory.size();i++){
            if(inventory.get(i).isActivo()){
                activeInventory.add(inventory.get(i));
            }
        }
        jList1.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jList1.setModel(modelList1);
        for(int i=0;i<activeInventory.size();i++){
            if(activeInventory.get(i).getCategoria().equals("Comestible")){
                String element="Nombre: "+activeInventory.get(i).getNombre()+", Marca: "+activeInventory.get(i).getMarca()+", Precio: "+String.valueOf(activeInventory.get(i).getPrecio())+", Cantidad: "+String.valueOf(activeInventory.get(i).getCantidad());
                modelList1.addElement(element);
            }
        }
        jScrollPane1.setViewportView(jList1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 70, 680, -1));

        jComboBox1.setBackground(new java.awt.Color(109, 157, 197));
        jComboBox1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jComboBox1.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Telefono", "Laptop", "USB", "Teclado", "Monitor", "Auriculares", "Mouse", "Otro" }));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 200, -1));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Existencia De Productos");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 50, 290, -1));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Reportes");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jList2.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jList2.setModel(modelList2);
        modelList2.addElement("\nDebajo de existencia minima:");
        for(int i=0;i<activeInventory.size();i++){
            if(activeInventory.get(i).getCantidad()<=3){
                String element="Nombre: "+activeInventory.get(i).getNombre()+", Marca: "+activeInventory.get(i).getMarca()+", Precio: $"+String.valueOf(String.format("%.2f", activeInventory.get(i).getPrecio()))+", Cantidad: "+String.valueOf(activeInventory.get(i).getCantidad());
                modelList2.addElement(element);
            }
        }
        modelList2.addElement("\nEncima de existencia maxima:");
        for(int i=0;i<activeInventory.size();i++){
            if(activeInventory.get(i).getCantidad()>=12){
                String element="Nombre: "+activeInventory.get(i).getNombre()+", Marca: "+activeInventory.get(i).getMarca()+", Precio: $"+String.valueOf(String.format("%.2f", activeInventory.get(i).getPrecio()))+", Cantidad: "+String.valueOf(activeInventory.get(i).getCantidad());
                modelList2.addElement(element);
            }
        }
        jScrollPane2.setViewportView(jList2);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 260, 670, 150));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Punto De Re-Orden");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 240, 250, -1));

        jList3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jList3.setModel(modelList3);
        for(int i=0;i<sales.size();i++){
            String element="Código: "+String.valueOf(sales.get(i).getCodigo())+", Nombre: "+sales.get(i).getNombre()+", Fecha de Venta: "+sales.get(i).getFechaDeVenta();
            modelList3.addElement(element);
        }
        jScrollPane3.setViewportView(jList3);

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 490, 670, 160));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Ventas Por Mes");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 470, 210, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Filtrar Por Año");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 500, -1, -1));

        jComboBox2.setBackground(new java.awt.Color(109, 157, 197));
        jComboBox2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jComboBox2.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025", "2026", "2027", "2028", "2029", "2030" }));
        jComboBox2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox2ItemStateChanged(evt);
            }
        });
        jPanel1.add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 530, 160, -1));

        ExcelButton.setBackground(new java.awt.Color(109, 157, 197));
        ExcelButton.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        ExcelButton.setForeground(new java.awt.Color(255, 255, 255));
        ExcelButton.setText("Generar Reportes");
        ExcelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExcelButtonActionPerformed(evt);
            }
        });
        jPanel1.add(ExcelButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 660, -1, -1));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Filtrar Por Categoria");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        CancelarButton.setBackground(new java.awt.Color(109, 157, 197));
        CancelarButton.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        CancelarButton.setForeground(new java.awt.Color(255, 255, 255));
        CancelarButton.setText("«");
        CancelarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(CancelarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 10, 50, 47));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 700));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged
        modelList1.clear();
        for(int i=0;i<activeInventory.size();i++){
            if(activeInventory.get(i).getCategoria().equals(jComboBox1.getSelectedItem().toString())){
                String element="Nombre: "+activeInventory.get(i).getNombre()+", Marca: "+activeInventory.get(i).getMarca()+/*", Precio: $"+String.valueOf(String.format("%.2f", activeInventory.get(i).getPrecio()))+*/", Cantidad: "+String.valueOf(activeInventory.get(i).getCantidad());
                modelList1.addElement(element);
            }
        }
    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jComboBox2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox2ItemStateChanged
        modelList3.clear();
        for(int i=0;i<sales.size();i++){
            if(sales.get(i).getYearDeVenta()==Integer.parseInt(jComboBox2.getSelectedItem().toString())){
                String element="Código: "+String.valueOf(sales.get(i).getCodigo())+", Nombre: "+sales.get(i).getNombre()+", Fecha de Venta: "+sales.get(i).getFechaDeVenta();
                modelList3.addElement(element);
            }
        }
    }//GEN-LAST:event_jComboBox2ItemStateChanged

    private void ExcelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExcelButtonActionPerformed
        ReportesDeExistencia();
        ReportesPuntoOrden();
        ReportesDeVentaPorMes();
        ReportesPDF();
    }//GEN-LAST:event_ExcelButtonActionPerformed

    private void CancelarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarButtonActionPerformed
        new MenuPrincipal().setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_CancelarButtonActionPerformed

    void ReportesDeExistencia(){
        Workbook workbook=new XSSFWorkbook();
        Sheet sheet=workbook.createSheet("Reportes de Existencia de Productos");
        
        Row header=sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombre");
        header.createCell(2).setCellValue("Marca");
        header.createCell(3).setCellValue("Precio");
        header.createCell(4).setCellValue("Categoria");
        header.createCell(5).setCellValue("Cantidad");

        int rowNum = 1;
        for (Producto producto : activeInventory) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(producto.getCodigo());
            row.createCell(1).setCellValue(producto.getNombre());
            row.createCell(2).setCellValue(producto.getMarca());
            row.createCell(3).setCellValue(producto.getPrecio());
            row.createCell(4).setCellValue(producto.getCategoria());
            row.createCell(5).setCellValue(producto.getCantidad());
        }

        try (FileOutputStream fileOut = new FileOutputStream("Existencia_Productos.xlsx")) {
            workbook.write(fileOut);
            System.out.println("Archivo Excel creado con exito.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            workbook.close();
        } catch (IOException e) {
            //e.printStackTrace();
        }
    }
    
    void ReportesPuntoOrden(){
        Workbook workbook=new XSSFWorkbook();
        Sheet sheet=workbook.createSheet("Reporte Punto de Reorden");
        Row header=sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombre");
        header.createCell(2).setCellValue("Marca");
        header.createCell(3).setCellValue("Precio");
        header.createCell(4).setCellValue("Cantidad");
        header.createCell(5).setCellValue("Nivel de Existencia");

        int rowNum = 1;
        for (Producto producto : activeInventory) {
            if(producto.getCantidad()<=3){
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(producto.getCodigo());
                row.createCell(1).setCellValue(producto.getNombre());
                row.createCell(2).setCellValue(producto.getMarca());
                row.createCell(3).setCellValue(producto.getPrecio());
                row.createCell(4).setCellValue(producto.getCantidad());
                row.createCell(5).setCellValue("Debajo de existencia minima.");
            }else if(producto.getCantidad()>=12){
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(producto.getCodigo());
                row.createCell(1).setCellValue(producto.getNombre());
                row.createCell(2).setCellValue(producto.getMarca());
                row.createCell(3).setCellValue(producto.getPrecio());
                row.createCell(4).setCellValue(producto.getCantidad());
                row.createCell(5).setCellValue("Encima de existencia máxima.");
            }
        }

        try (FileOutputStream fileOut = new FileOutputStream("Punto_ReOrden.xlsx")) {
            workbook.write(fileOut);
            System.out.println("Archivo Excel creado con exito.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            workbook.close();
        } catch (IOException e) {
            //e.printStackTrace();
        }
    }
    
    void ReportesDeVentaPorMes(){
        Workbook workbook=new XSSFWorkbook();
        Sheet sheet=workbook.createSheet("Reporte de Ventas por Mes");
        
        Row header=sheet.createRow(0);
        header.createCell(0).setCellValue("ID de producto");
        header.createCell(1).setCellValue("Nombre de producto");
        header.createCell(2).setCellValue("Fecha de Venta");

        int rowNum=1;
        for(Venta venta : sales){
            Row row=sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(venta.getCodigo());
            row.createCell(1).setCellValue(venta.getNombre());
            row.createCell(2).setCellValue(venta.getFechaDeVenta());
        }

        try (FileOutputStream fileOut = new FileOutputStream("Ventas_Mes.xlsx")){
            workbook.write(fileOut);
            System.out.println("Archivo Excel creado con exito.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            workbook.close();
        } catch (IOException e) {
            //e.printStackTrace();
        }
    }
    
    void ReportesPDF(){
        Document document=new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream("Reportes.pdf"));
            document.open();

            Font titleFont=new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
            Paragraph title=new Paragraph("Reportes de Tienda Tecnologica Technah", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);
            //---- Sección 1 -----
            Paragraph sub1 = new Paragraph("Reportes de Existencia de Productos", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
            sub1.setSpacingAfter(10);
            document.add(sub1);
            PdfPTable table=new PdfPTable(6);
            table.setWidthPercentage(100);

            String[] headers1={"ID", "Nombre", "Marca", "Precio", "Categoria", "Cantidad"};
            for(String header : headers1){
                PdfPCell cell = new PdfPCell(new Phrase(header));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            for(Producto producto : activeInventory){
                table.addCell(String.valueOf(producto.getCodigo()));
                table.addCell(producto.getNombre());
                table.addCell(producto.getMarca());
                table.addCell(String.valueOf(producto.getPrecio()));
                table.addCell(producto.getCategoria());
                table.addCell(String.valueOf(producto.getCantidad()));
            }

            document.add(table);
            document.newPage();
            //---- Sección 2 -----
            Paragraph sub2 = new Paragraph("Reporte Punto de Reorden", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
            sub1.setSpacingAfter(10);
            document.add(sub2);
            table=new PdfPTable(6);
            table.setWidthPercentage(100);
            
            String[] headers2={"ID", "Nombre", "Marca", "Precio", "Cantidad", "Nivel de Existencia"};
            for(String header : headers2){
                PdfPCell cell = new PdfPCell(new Phrase(header));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }
            
            for(Producto producto : activeInventory){
                if(producto.getCantidad()<=3){
                    table.addCell(String.valueOf(producto.getCodigo()));
                    table.addCell(producto.getNombre());
                    table.addCell(producto.getMarca());
                    table.addCell(String.valueOf(producto.getPrecio()));
                    table.addCell(String.valueOf(producto.getCantidad()));
                    table.addCell("Debajo de existencia minima.");
                }else if(producto.getCantidad()>=12){
                    table.addCell(String.valueOf(producto.getCodigo()));
                    table.addCell(producto.getNombre());
                    table.addCell(producto.getMarca());
                    table.addCell(String.valueOf(producto.getPrecio()));
                    table.addCell(String.valueOf(producto.getCantidad()));
                    table.addCell("Encima de existencia maxima.");
                }
            }
            
            document.add(table);
            document.newPage();

            //---- Sección 3 -----
            Paragraph sub3 = new Paragraph("Reporte de Ventas por Mes", new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD));
            sub1.setSpacingAfter(10);
            document.add(sub3);
            table=new PdfPTable(3);
            table.setWidthPercentage(100);
            
            String[] headers3={"ID de Producto", "Nombre de Producto", "Fecha de Venta"};
            for(String header : headers3){
                PdfPCell cell = new PdfPCell(new Phrase(header));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }
            
            for(Venta venta : sales){
                table.addCell(String.valueOf(venta.getCodigo()));
                table.addCell(venta.getNombre());
                table.addCell(venta.getFechaDeVenta());
            }
            
            document.add(table);

            System.out.println("PDF Creado Exitosamente");
            JOptionPane.showMessageDialog(null, "Se han generaron los Reportes");

        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
    }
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
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Reportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Reportes().setVisible(false);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CancelarButton;
    private javax.swing.JButton ExcelButton;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JList<String> jList1;
    private javax.swing.JList<String> jList2;
    private javax.swing.JList<String> jList3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    // End of variables declaration//GEN-END:variables
}
