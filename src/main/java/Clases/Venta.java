package Clases;

import java.util.Date;
import java.util.Calendar;
import java.text.SimpleDateFormat;
/**
 *
 * @author elean
 */
public class Venta {

    int codigo;
    String nombreProducto;
    Date fechaDeVenta;
    float total;

    public Venta(int codigo, String nombreProducto, Date fechaDeVenta, float total) {
        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.fechaDeVenta = fechaDeVenta;
        this.total = total;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombreProducto;
    }

    public String getFechaDeVenta() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return formato.format(fechaDeVenta);
    }

    public int getMonthDeVenta() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaDeVenta);
        return cal.get(Calendar.MONTH) + 1;
    }

    public int getYearDeVenta() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaDeVenta);
        return cal.get(Calendar.YEAR);
    }

    public float getTotal() {
        return total;
    }
}
