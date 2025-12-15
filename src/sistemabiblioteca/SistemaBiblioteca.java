package sistemabiblioteca;

import sistemabiblioteca.vista.FrmLogin;
import com.formdev.flatlaf.FlatIntelliJLaf;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
* Clase principal (Main Class) que actúa como punto de entrada de la aplicación.
* <p>
* Se encarga de la configuración inicial del entorno, incluyendo:
* <ul>
* <li>Establecer la apariencia visual (Look and Feel) con FlatLaf.</li>
* <li>Verificar la conectividad con la base de datos antes de iniciar.</li>
* <li>Lanzar la ventana de inicio de sesión (Login) si las verificaciones son exitosas.</li>
* </ul>
*
* @version 1.0
*/
public class SistemaBiblioteca {

    /**
     * Método principal que ejecuta la aplicación.
     * <p>
     * Flujo de ejecución:
     * <ol>
     * <li>Intenta cargar el tema visual {@code FlatIntelliJLaf} (Claro/IntelliJ).</li>
     * <li>Realiza una prueba de conexión a la base de datos usando {@link ConexionDB}.</li>
     * <li>Si la conexión es exitosa, instancia y muestra el formulario {@link FrmLogin}.</li>
     * <li>Si la conexión falla, muestra un mensaje de error crítico y termina la ejecución con código de salida 1.</li>
     * </ol>
     *
     * @param args Argumentos de la línea de comandos (no utilizados en esta versión).
     */
    public static void main(String[] args) {
        // 1. Configuración del Look and Feel (Apariencia)
        try {
            UIManager.setLookAndFeel(new FlatIntelliJLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("ERROR EN FLATLAF --> " + e.getMessage());
        }

        // 2. Verificación de Conexión a Base de Datos
        boolean conexionExitosa = false;
        try (Connection conn = ConexionDB.obtenerConexion()) {
            System.out.println("CONEXION EXITOSA!!");
            conexionExitosa = true;
        } catch (SQLException e) {
            System.err.println("ERROR EN BD --> ");
            e.printStackTrace();
        }
        
        // 3. Lanzamiento de la Aplicación o Cierre por Error
        if (conexionExitosa) {
            FrmLogin login = new FrmLogin();
            login.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL CONECTAR CON LA BASE DE DATOS \n"
                    + "VERIFIQUE PARAMETROS DE CONEXION",
                    "Error de Conexion",
                    JOptionPane.ERROR_MESSAGE
            );

            System.exit(1); // Terminar programa con error
        }

    }

}
