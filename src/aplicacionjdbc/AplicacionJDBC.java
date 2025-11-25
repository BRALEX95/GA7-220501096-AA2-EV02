package aplicacionjdbc;

import java.sql.SQLException;
import java.util.List;

// Importamos las clases DAO y Modelo para interactuar con ellas
import DAO.UsuarioDAO;  
import Modelo.Usuario;  

public class AplicacionJDBC {

    public static void main(String[] args) {
        
        // Creamos una instancia del DAO
        UsuarioDAO dao = new UsuarioDAO();

        try {
            // Llamamos al método DAO para obtener la lista de usuarios
            List<Usuario> usuarios = dao.obtenerTodos();
            
            System.out.println("✅ Conexión y consulta exitosa.");
            System.out.println("\n--- Lista de Usuarios ---");
            
            // Recorremos e imprimimos los objetos Usuario
            for (Usuario u : usuarios) {
                System.out.println("ID: " + u.getId() + ", Usuario: " + u.getUsername());
            }

        } catch (SQLException e) {
            // Capturamos cualquier error de SQL que venga del DAO o la Conexión
            System.err.println("❌ ERROR al obtener los usuarios: No se pudo conectar a la base de datos.");
            System.err.println("Detalle del error: " + e.getMessage());
            // e.printStackTrace(); // Descomentar para ver el error completo
        }
    }
}