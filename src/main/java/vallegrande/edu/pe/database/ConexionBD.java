package vallegrande.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://recupera.c9ommyym0bum.us-east-1.rds.amazonaws.com:3306/inventario_computadoras";
    private static final String USER = "admin";
    private static final String PASS = "mariory050208";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            // ✅ Conexión exitosa
            JOptionPane.showMessageDialog(null, "Conexión a MySQL exitosa!", "Conexión", JOptionPane.INFORMATION_MESSAGE);
            return conn;
        } catch (SQLException e) {
            // ❌ Error de conexión
            JOptionPane.showMessageDialog(null, "No se pudo conectar a MySQL:\n" + e.getMessage(), "Error de Conexión", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
