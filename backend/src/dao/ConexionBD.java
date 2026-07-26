package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Clase encargada SOLO de dar conexiones a la base de datos (responsabilidad única).
// Usamos H2 en modo archivo: no necesitas instalar un servidor de base de datos,
// el archivo se crea solo en la carpeta del proyecto (clinica.mv.db).
public class ConexionBD {

    private static final String URL = "jdbc:h2:file:./clinica";
    private static final String USUARIO = "sa";
    private static final String CLAVE = "";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    // Crea la tabla si no existe. Se llama una vez al iniciar la app.
    public static void inicializarBD() {
        String sql = "CREATE TABLE IF NOT EXISTS mascota (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "nombre VARCHAR(100)," +
                "especie VARCHAR(50)," +
                "raza VARCHAR(50)," +
                "edad INT," +
                "dueno_id INT" +
                ")";
        try (Connection con = obtenerConexion();
             Statement st = con.createStatement()) {
            st.execute(sql);
            System.out.println("Base de datos lista.");
        } catch (SQLException e) {
            System.out.println("Error creando la base de datos: " + e.getMessage());
        }
    }
}
