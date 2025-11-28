package Clases;

import java.util.ArrayList;
import java.util.Date;
/**
 *
 * @author elean
 */
public class Contacto {

    private int id, idProveedor;
    private String nombre;
    private String tipo;
    private String genero;
    private boolean principal;
    private boolean estado;
    Date fechaDeCreacion, fechaDeActualizacion;
    private ArrayList<String> telefonos;

    public Contacto(int id, int idProveedor, String tipo, String nombre, String genero, boolean principal, boolean estado, Date fechaDeCreacion, Date fechaDeActualizacion) {
        this.id = id;
        this.idProveedor = idProveedor;
        this.tipo = tipo;
        this.nombre = nombre;
        this.genero = genero;
        this.principal = principal;
        this.estado = estado;
        this.fechaDeCreacion = fechaDeCreacion;
        this.fechaDeActualizacion = fechaDeActualizacion;
        telefonos = new ArrayList();
    }

    public int getId() {
        return id;
    }

    public boolean isPrincipal() {
        return principal;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public ArrayList<String> getTelefonos() {
        return telefonos;
    }

    public boolean getEstado() {
        return estado;
    }

    public boolean changeEstado() {
        return estado;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean setPrincipal(boolean principal) {
        return this.principal = principal;
    }

    public void setTelefonos(ArrayList<String> telefonos) {
        this.telefonos = telefonos;
    }

    
}
