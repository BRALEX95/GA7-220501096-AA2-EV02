package DAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Importamos las clases necesarias de los otros paquetes
import Conexion.ConexionDB;
import Modelo.Usuario;      

public class UsuarioDAO {

    public List<Usuario> obtenerTodos() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        // Consulta SQL para seleccionar todos los usuarios
        String sql = "SELECT id, username FROM usuario"; 

        // try-with-resources: Asegura el cierre automático de todos los recursos
        try (Connection conexion = ConexionDB.getConnection();
             Statement statement = conexion.createStatement();
             ResultSet resultado = statement.executeQuery(sql)) {

            // Itera sobre el conjunto de resultados
            while (resultado.next()) {
                // Crea un nuevo objeto Usuario con los datos de cada fila
                int id = resultado.getInt("id"); 
                String username = resultado.getString("username");
                usuarios.add(new Usuario(id, username));
            }
            
        } // Los recursos se cierran aquí automáticamente

        // Si ocurre un error de SQL, la excepción se propaga (throws SQLException)
        return usuarios;
    }
}