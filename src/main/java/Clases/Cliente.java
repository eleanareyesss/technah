package Clases;
/**
 *
 * @author elean
 */
public class Cliente {
    int codigo;
    String nombre,telefono,rtn;

    public Cliente(int codigo, String nombre, String telefono, String rtn) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.telefono = telefono;
        this.rtn = rtn;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getRTN() {
        return rtn;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setRTN(String rtn) {
        this.rtn = rtn;
    }
    
}
