package Clases;

import java.util.Date;
/**
 *
 * @author elean
 */
public class Usuario {

    private int codigo;
    private String nombre;
    private String usuario;
    private String password;
    private int edad;
    private String rol;
    private String RTN;
    private Date fechaCreacion;
    private Date fechaActualizacion;
    Proveedor rolProveedor;
    Cliente rolCliente;

    public Usuario(int codigo, String nombre, String usuario, String password, int edad, String rol, String direccion, String telefono, String RTN, Date fechaCreacion, Date fechaActualizacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
        this.edad = edad;
        this.RTN = RTN;
        switch (rol) {
            case "Proveedor" ->
                rolProveedor = new Proveedor(codigo, nombre, direccion);
            case "Cliente" ->
                rolCliente = new Cliente(codigo, nombre, telefono, RTN);
            default -> {
                rolProveedor = new Proveedor(codigo, nombre, direccion);
                rolCliente = new Cliente(codigo, nombre, telefono, RTN);
            }
        }
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUser() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public int getEdad() {
        return edad;
    }
    public String getRTN() {
        return RTN;
    }

    public void setRTN(String RTN) {
        this.RTN = RTN;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setUser(String usuario) {
        this.usuario = usuario;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Proveedor getRolProveedor() {
        return rolProveedor;
    }

    public Cliente getRolCliente() {
        return rolCliente;
    }

    public void setRolProveedor(Proveedor rolProveedor) {
        this.rolProveedor = rolProveedor;
    }

    public void setRolCliente(Cliente rolCliente) {
        this.rolCliente = rolCliente;
    }
}
