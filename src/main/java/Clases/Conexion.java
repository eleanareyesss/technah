package Clases;

/**
 *
 * @author elean
 */
import java.sql.*;

public class Conexion {
    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mariadb://localhost:3306/technah", "root", "eleanareyes");
            System.out.println("Conectado exitosamente");
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}

