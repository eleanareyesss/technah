package Clases;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author elean
 */
public class DataBaseFunctions {

    private Connection connection;
    private Statement statement;
    private ResultSet result;

    public DataBaseFunctions() {
        this.connection = Conexion.conectar();
        try {
            this.statement = connection.createStatement();
        } catch (SQLException e) {
            System.out.println("Error creando el Statement: " + e.getMessage());
        }
    }

    public ArrayList<Usuario> getUsers() throws SQLException {
        ArrayList<Usuario> users = new ArrayList<>();
        result = statement.executeQuery("SELECT * FROM USUARIO ORDER BY codigo_usuario");

        while (result.next()) {
            int codigo = result.getInt("codigo_usuario");
            String nombre = result.getString("nombre");
            String password = result.getString("contraseña");
            String rol = result.getString("rol");
            String direccion = result.getString("direccion");
            String telefono = result.getString("telefono");
            String rtn = result.getString("RTN");
            Date fechaCreacion = result.getDate("fecha_creacion");
            Date fechaUpdate = result.getDate("fecha_update");
            int edad = result.getInt("edad");
            String user = result.getString("usuario");

            Usuario u = new Usuario(
                    codigo, nombre,user,  password, edad, rol,
                    direccion, telefono, rtn,
                    fechaCreacion, fechaUpdate
            );
            if(rol.equals("Proveedor")||rol.equals("Ambos")){
                u.getRolProveedor().setContacts(getContactos(codigo));
            }
            users.add(u);
        }

        return users;
    }
    
    public ArrayList<Contacto> getContactos(int codigo)throws SQLException{
        ArrayList<Contacto> contactos=new ArrayList<>();
        String sql="SELECT * FROM CONTACTO WHERE codigo_proveedor = ? ORDER BY id_contacto";
        
        PreparedStatement ps=connection.prepareStatement(sql);
        ps.setInt(1,codigo);
        ResultSet rs=ps.executeQuery();

        while (rs.next()) {
            Contacto contacto = new Contacto(
                rs.getInt("id_contacto"),
                rs.getInt("codigo_proveedor"),
                rs.getString("tipo"),
                rs.getString("nombre"),
                rs.getString("genero"),
                rs.getBoolean("contacto_principal"),
                rs.getBoolean("estado"),
                rs.getDate("fecha_creacion"),
                rs.getDate("fecha_update")
            );
            contacto.setTelefonos(getTelefonos(contacto.getId()));
            contactos.add(contacto);
        }

        return contactos;
    }
    
    private ArrayList<String> getTelefonos(int codigo)throws SQLException{
        ArrayList<String> telefonos=new ArrayList<>();
        String sql="SELECT * FROM TELEFONO WHERE id_contacto = ?";
        
        PreparedStatement ps=connection.prepareStatement(sql);
        ps.setInt(1,codigo);
        ResultSet rs=ps.executeQuery();
        
        while(rs.next()){
            String telefono=rs.getString("numero_celular");
            telefonos.add(telefono);
        }
        return telefonos;
    }

    public void insertContacto(int codigoProveedor, boolean principal, boolean estado,
            String tipo, String genero, String nombre, String usuarioCreador) throws SQLException {
        String sql = "{CALL sp_insertar_contacto(?, ?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoProveedor);
            stmt.setBoolean(2, principal);

            // Si 'estado' es tipo VARCHAR en tu base:
            String estadoTexto = estado ? "Activado" : "Desactivado";
            stmt.setString(3, estadoTexto);

            stmt.setString(4, tipo);
            stmt.setString(5, genero);
            stmt.setString(6, nombre);
            stmt.setString(7, usuarioCreador); // nombre del usuario que realiza la operación

            stmt.execute();
        }
    }

    public void insertTelefono(String telefono, int idContacto) throws SQLException {
        String sql = "{CALL sp_insertar_telefono(?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, telefono);
            stmt.setInt(2, idContacto);
            stmt.execute();
        }
    }

    public void updateContacto(int idContacto, boolean principalContacto, boolean estadoContacto, Date newFechaActualizacion) throws SQLException {
        String sql = "{CALL sp_actualizar_contacto(?, ?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idContacto);
            stmt.setBoolean(2, principalContacto);

            // Si 'estado' en tu tabla es VARCHAR, convierte booleano a texto:
            String estadoTexto = estadoContacto ? "Activado" : "Desactivado";
            stmt.setString(3, estadoTexto);

            stmt.setDate(4, new java.sql.Date(newFechaActualizacion.getTime()));
            stmt.execute();
        }
    }

    public ArrayList<Producto> getInventory() throws SQLException {
        ArrayList<Producto> productos = new ArrayList<>();
        result = statement.executeQuery("SELECT * FROM PRODUCTO");
        while (result.next()) {
            int codigo = result.getInt("codigo_producto");
            String nombre = result.getString("nombre");
            boolean estado = result.getBoolean("estado"); // String que se convertirá a boolean
            float costo = result.getFloat("costo");
            String categoria = result.getString("categoria");
            String marca = result.getString("marca");
            float precio = result.getFloat("precio");
            Producto producto = new Producto(codigo, nombre, estado, costo, categoria, marca, precio);
            int cantidad = result.getInt("cantidad");
            producto.setCantidad(cantidad);
            productos.add(producto);
        }
        return productos;
    }

    public ArrayList<Venta> getSales() throws SQLException {
        ArrayList<Venta> ventas = new ArrayList<>();
        result = statement.executeQuery("SELECT * FROM VENTA");
        while (result.next()) {
            int numero = result.getInt("id_producto");
            String nombreProducto = result.getString("nombre_producto");
            Date fecha = result.getDate("fecha_creacion");
            float total = result.getFloat("total");
            Venta venta = new Venta(numero, nombreProducto, fecha, total);
            ventas.add(venta);
        }
        return ventas;
    }

    public void insertUser(int codigoUsuario, String usuario, String nombre, String contrasena,
            String rol, int edad, String direccion, String telefono, String rtn,
            java.sql.Date fechaCreacion, java.sql.Date fechaActualizacion) throws SQLException {
        String sql = "{CALL sp_insertar_usuario(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoUsuario);
            stmt.setString(2, usuario);
            stmt.setString(3, nombre);
            stmt.setString(4, contrasena);
            stmt.setString(5, rol);
            stmt.setInt(6, edad);
            stmt.setString(7, direccion);
            stmt.setString(8, telefono);
            stmt.setString(9, rtn);
            stmt.setDate(10, fechaCreacion);
            stmt.setDate(11, fechaActualizacion);
            stmt.execute();
        }
    }

    public void insertInventario(int codigo, String nombre, float costo, String categoria, String marca, float precio, String estado, String usuarioCreacion, int cantidad) throws SQLException {
        String sql = "{CALL sp_insertar_producto(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigo);
            stmt.setString(2, nombre);
            stmt.setString(3, estado);
            stmt.setFloat(4, costo);
            stmt.setString(5, categoria);
            stmt.setString(6, marca);
            stmt.setFloat(7, precio);
            stmt.setString(8, usuarioCreacion);
            stmt.setInt(9, cantidad);
            stmt.execute();
        }
    }

    public void insertAuditoria(String nombreOperacion, String producto, int cantidad,
            BigDecimal costo, BigDecimal precio, String usuarioCreacion) throws SQLException {
        String sql = "{CALL sp_insertar_auditoria(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, nombreOperacion);
            stmt.setString(2, producto);
            stmt.setInt(3, cantidad);
            stmt.setBigDecimal(4, costo);
            stmt.setBigDecimal(5, precio);
            stmt.setString(6, usuarioCreacion); // quien hizo la operación
            stmt.execute();
        }
    }

    public void insertCompra(int codigoProveedor, BigDecimal totalCompra, String usuarioCreacion) throws SQLException {
        String sql = "{CALL sp_insertar_compra(?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoProveedor);
            stmt.setBigDecimal(2, totalCompra);
            stmt.setString(3, usuarioCreacion);
            stmt.execute();
        }
    }
    
    public void insertDetalleCompra(int codigoProducto, int numeroDetalleCompra, String producto, int cantidad, BigDecimal subtotal, String usuarioCreacion) throws SQLException {
        String sql = "{CALL sp_insertar_detalle_compra(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoProducto);
            stmt.setInt(2, numeroDetalleCompra);
            stmt.setString(3, producto);
            stmt.setInt(4, cantidad);
            stmt.setBigDecimal(5, subtotal);
            stmt.setString(6, usuarioCreacion);
            stmt.execute();
        }
    }

    public int insertFactura(int codigoCliente, BigDecimal subtotal, BigDecimal impuesto,
                         BigDecimal descuento, BigDecimal total) throws SQLException {
    String sql = "{CALL insertar_factura(?, ?, ?, ?, ?, ?)}"; 

    int numeroFactura = -1;

    try (CallableStatement stmt = connection.prepareCall(sql)) {
        stmt.setInt(1, codigoCliente);
        stmt.setBigDecimal(2, subtotal);
        stmt.setBigDecimal(3, impuesto);
        stmt.setBigDecimal(4, descuento);
        stmt.setBigDecimal(5, total);
        stmt.registerOutParameter(6, Types.INTEGER); 

        stmt.execute();
        numeroFactura = stmt.getInt(6);
    }

    return numeroFactura;
}



    public void insertDetalleFactura(int numeroFactura, int codigoProducto, String nombreProducto, int cantidad, BigDecimal subtotal) throws SQLException {
    String sql = "{CALL insert_Detalle_Factura(?, ?, ?, ?)}";

    try (CallableStatement stmt = connection.prepareCall(sql)) {
        stmt.setInt(1, numeroFactura);
        stmt.setInt(2, codigoProducto);
        stmt.setString(3, nombreProducto);
        stmt.setInt(4, cantidad);

        stmt.execute();
    }
}


    public void insertAuditoriaInventario(int codigoInv, int codigoUsuario, int codigoProducto, Date fecha, int invDespues, int invAntes, float costo, String tipo, float precio, int cantidad, String usuarioCreacion) throws SQLException {
        String sql = "{CALL sp_insertar_auditoria_inventario(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoInv);
            stmt.setInt(2, codigoUsuario);
            stmt.setInt(3, codigoProducto);
            stmt.setDate(4, new java.sql.Date(fecha.getTime()));
            stmt.setInt(5, invDespues);
            stmt.setInt(6, invAntes);
            stmt.setFloat(7, costo);
            stmt.setString(8, tipo);
            stmt.setFloat(9, precio);
            stmt.setInt(10, cantidad);
            stmt.setString(11, usuarioCreacion);
            stmt.execute();
        }
    }

    public void insertAjuste(String tipoAjuste, BigDecimal totalProducto, String usuarioCreacion) throws SQLException {
        String sql = "{CALL sp_insertar_ajuste(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, tipoAjuste);
            stmt.setBigDecimal(2, totalProducto);
            stmt.setString(3, usuarioCreacion);
            stmt.execute();
        }
    }
    
    public void insertVenta(int idProducto, String nombreProducto, Date fechaCreacion, float total) throws SQLException {
    String sql = "{CALL insert_Venta(?, ?, ?, ?)}";
    try (CallableStatement stmt = connection.prepareCall(sql)) {
        stmt.setInt(1, idProducto);
        stmt.setString(2, nombreProducto);
        stmt.setDate(3, new java.sql.Date(fechaCreacion.getTime()));
        stmt.setFloat(4, total);
        stmt.execute();
    }
}

    public void insertDetalleAjuste(int codigoProducto, int numeroDetalleAjuste, String producto, int cantidad) throws SQLException {
        String sql = "{CALL sp_insertar_detalle_ajuste(?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoProducto);
            stmt.setInt(2, numeroDetalleAjuste);
            stmt.setString(3, producto);
            stmt.setInt(4, cantidad);
            stmt.execute();
        }
    }

    public void deleteFromInventario(int codigoProducto) throws SQLException {
        String sql = "{CALL sp_eliminar_producto(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoProducto);
            stmt.execute();
        }
    }

    public void updateInventario(int codigoProducto, boolean estado, int cantidad, String usuarioModificacion) throws SQLException {
        String sql = "{CALL sp_actualizar_producto(?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoProducto);
            stmt.setBoolean(2, estado); // Ej: "Activo" o "Inactivo"
            stmt.setInt(3, cantidad);
            stmt.setString(4, usuarioModificacion); // quien hace la modificación
            stmt.execute();
        }
    }

    public void updateUser(int codigoUsuario, String usuario,
            String nombre, String password, String rol, int edad, String direccion, String telefono, String rtn, String usuarioModifica
    ) throws SQLException {
        String sql = "{CALL sp_actualizar_usuario(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, codigoUsuario);
            stmt.setString(2, usuario);
            stmt.setString(3, nombre);
            stmt.setString(4, password);
            stmt.setString(5, rol);
            stmt.setInt(6, edad);
            stmt.setString(7, direccion);
            stmt.setString(8, telefono);
            stmt.setString(9, rtn);
            stmt.setString(10, usuarioModifica);
            stmt.execute();
        }
    }

    public void shutdown() {
        try {
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        } catch (Exception e) {
            System.out.println("Error during shutdown: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {
        DataBaseFunctions db = new DataBaseFunctions();
        db.statement.execute("SHUTDOWN");
    }
}
