package model.BaseDatos;

import java.sql.Connection;
import java.sql.DriverManager;

// Conecta la aplicación con la base de datos MySQL.
// Las credenciales se leen de variables de entorno para no guardarlas en el repositorio.
public class ConexionBD {

    private static final String URL = env("DB_URL", "jdbc:mysql://localhost:3306/health");
    private static final String USER = env("DB_USER", "root");
    private static final String PASSWORD = env("DB_PASSWORD", "");

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
            return null;
        }
    }

    // Devuelve el valor de la variable de entorno o un valor por defecto si no existe
    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
}
