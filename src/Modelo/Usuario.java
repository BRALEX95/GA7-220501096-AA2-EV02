package Modelo;

public class Usuario {
    private int id;
    private String username;

    // Constructor que usamos para crear objetos desde la base de datos
    public Usuario(int id, String username) {
        this.id = id;
        this.username = username;
    }
    
    // Constructor vacío (útil para frameworks)
    public Usuario() {
    }

    // Getters
    public int getId() {
        return id;
    }
    
    public String getUsername() {
        return username;
    }
    
    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}