package Clases;

import java.util.ArrayList;
import java.util.Date;
/**
 *
 * @author elean
 */
public class Factura {
    int numero_factura;
    Date fecha;
    double subtotal, impuesto, descuento, total;
    double total_descuento;
    ArrayList<DetallesFactura> detalles=new ArrayList();

    public Factura(int numero_factura, double subtotal, int edad, ArrayList<DetallesFactura> detalles) {
        this.numero_factura = numero_factura;
        this.fecha = new Date();
        this.subtotal = Math.round(subtotal * 100.0) / 100.0;
        this.impuesto = Math.round(this.subtotal * 0.15 * 100.0) / 100.0;
        descuento = 0;
        total_descuento = 0;
        if (edad >= 60) {
            total_descuento = Math.round(this.subtotal * 0.25 * 100.0) / 100.0;
            descuento = 25;
        }
        total = this.subtotal + this.impuesto - total_descuento;
        total = Math.round(total * 100.0) / 100.0;

        this.detalles = detalles;
    }

    public int getNumero_factura() {
        return numero_factura;
    }

    public Date getFecha() {
        return fecha;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getImpuesto() {
        return impuesto;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getTotal() {
        return total;
    }

    public ArrayList<DetallesFactura> getDetalles() {
        return detalles;
    }
    
}
