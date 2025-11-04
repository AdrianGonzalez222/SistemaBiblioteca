package sistemabiblioteca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    private static final String BD_SERVER = "localhost";
    private static final String BD_PORT = "3306";
    private static final String BD_NAME = "sistema_biblioteca";
    private static final String BD_USER = "root";
    private static final String BD_PASSWORD = "root";
    
    private static final String URL = "jdbc:mysql://" + BD_SERVER + ":" + BD_PORT + "/" + BD_NAME + "?serverTimezone=UTC";
    
    private ConexionBD() {}

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, BD_USER, BD_PASSWORD);
    }
}
