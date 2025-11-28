package Clases;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
/**
 *
 * @author elean
 */
public class Producto {

    int codigo, cantidad;
    String nombre, categoria, marca, imageName;
    double costo, precio;
    boolean activo;
    Date fechaDeCreacion;
    Date fechaDeActualizacion;

    public Producto(int codigo, String nombre, boolean estado, float costo, String categoria, String marca, float precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.marca = marca;
        this.costo = costo;
        this.precio = precio;
        this.activo = estado; // ejemplo para convertir String a boolean
        this.cantidad = 0; // o el valor que tengas disponible
        this.fechaDeCreacion = null;
        this.fechaDeActualizacion = null;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getImageName() {
        return imageName;
    }

    public String getMarca() {
        return marca;
    }

    public double getCosto() {
        return costo;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void activoTrue() {
        activo = true;
    }

    public void activoFalse() {
        activo = false;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Date getFechaDeCreacion() {
        return fechaDeCreacion;
    }

    public Date getFechaDeActualizacion() {
        return fechaDeActualizacion;
    }

    public void cambiarCantidad(int numero) {
        cantidad = numero;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setImage(String imageName) {
        this.imageName = imageName;
    }

    public void setFechaDeActualizacion(Date fechaDeActualizacion) {
        this.fechaDeActualizacion = fechaDeActualizacion;
    }
    
    public void setFechaDeCreacion(Date fechaDeActualizacion){
        this.fechaDeCreacion = fechaDeCreacion;
    }

    private void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void addImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image files", "png", "jpg", "jpeg","gif"));
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            File imageFolder = new File("src/main/java/Imagenes");
            if (!imageFolder.exists()) {
                imageFolder.mkdirs();
            }
            File newFile = new File(imageFolder, selectedFile.getName());
            try {
                Files.copy(selectedFile.toPath(), newFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                setImageName(newFile.getName());
            } catch (IOException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al copiar la imagen: " + ex.getMessage());
            }
        }
    }

}
