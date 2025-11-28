package Clases;

import java.util.ArrayList;

public class Auditoria {
    int id,cantidad;
    String nombreOperacion;
    String producto;
    double costo, precio;
    ArrayList<Producto> inventarioAntes=new ArrayList();
    ArrayList<Producto> inventarioDespues=new ArrayList();

    public Auditoria(int id, int cantidad, String nombreOperacion, String producto, double costo, double precio) {
        this.id = id;
        this.cantidad = cantidad;
        this.nombreOperacion = nombreOperacion;
        this.producto = producto;
        this.costo = costo;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getNombreOperacion() {
        return nombreOperacion;
    }

    public String getProducto() {
        return producto;
    }

    public double getCosto() {
        return costo;
    }

    public double getPrecio() {
        return precio;
    }

    public ArrayList<Producto> getInventarioAntes() {
        return inventarioAntes;
    }

    public ArrayList<Producto> getInventarioDespues() {
        return inventarioDespues;
    }
    
    public void setInventarioAntes(ArrayList<Producto> inventarioAntes) {
        this.inventarioAntes = inventarioAntes;
    }

    public void setInventarioDespues(ArrayList<Producto> inventarioDespues) {
        this.inventarioDespues = inventarioDespues;
    }
}
