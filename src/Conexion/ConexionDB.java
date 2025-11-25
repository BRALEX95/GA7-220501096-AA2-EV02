package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    
    // *** MODIFICA ESTAS CONSTANTES SEGÚN TU BASE DE DATOS ***
    private static final String URL = "jdbc:mysql://localhost:3306/prueba"; // Reemplaza 'prueba'
    private static final String USER = "root";                              // Tu usuario
    private static final String PASSWORD = "";                              // Tu contraseña (suele ser vacío "")
    // *******************************************************
    
    // Bloque estático: Se ejecuta solo una vez al cargar la clase para asegurar el Driver
    static {
        try {
            // Carga el Driver de MySQL (para versiones modernas)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error fatal: No se encontró el Driver de MySQL.");
            e.printStackTrace();
        }
    }

    // Método estático para obtener y devolver una nueva conexión
    public static Connection getConnection() throws SQLException {
        // Lanza una SQLException si la conexión falla (credenciales incorrectas, BD apagada, etc.)
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}