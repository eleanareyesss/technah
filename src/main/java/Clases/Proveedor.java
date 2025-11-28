package Clases;

import java.util.ArrayList;
/**
 *
 * @author elean
 */
public class Proveedor {
    int codigo;
    String nombre,direccion;
    ArrayList<Contacto> contacts;

    public Proveedor(int codigo, String nombre, String direccion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        contacts=new ArrayList();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Contacto> getContacts() {
        return contacts;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setContacts(ArrayList<Contacto> contacts) {
        this.contacts = contacts;
    }
    
}