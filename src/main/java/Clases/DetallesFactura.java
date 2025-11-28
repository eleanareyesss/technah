package Clases;
/**
 *
 * @author elean
 */
public class DetallesFactura {
    int idProducto;
    String producto;
    int cantidad;
    double precioVenta;

    public DetallesFactura(int idProducto, String producto, int cantidad, double precioVenta) {
        this.idProducto = idProducto;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioVenta = precioVenta;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }
}
