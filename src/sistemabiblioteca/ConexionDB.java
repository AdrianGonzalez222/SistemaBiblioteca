package sistemabiblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 * Clase utilitaria encargada de establecer y gestionar la conexión con la base de datos MySQL.
 * Define las credenciales y la cadena de conexión necesarias para el sistema.
 */
public class ConexionDB {
    // Parámetros de configuración de la base de datos
    private static final String DB_SERVER = "localhost";
    private static final String DB_PORT = "3306";
    private static final String DB_NAME = "sistema_biblioteca";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";
    // Cadena de conexión JDBC con configuración de zona horaria
    private static final String URL = "jdbc:mysql://" + DB_SERVER + ":" + DB_PORT + "/" + DB_NAME + "?serverTimezone=UTC";
    /**
     * Constructor privado para evitar la instanciación de la clase,
     * ya que sus métodos son estáticos.
     */
    private ConexionDB() {}
    /**
     * Obtiene una nueva conexión a la base de datos utilizando el DriverManager.
     * * @return Un objeto {@link Connection} activo hacia la base de datos.
     * @throws SQLException Si ocurre un error de autenticación o de red al conectar.
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    }
}
