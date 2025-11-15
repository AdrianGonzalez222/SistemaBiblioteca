package sistemabiblioteca;

import sistemabiblioteca.vista.FrmLogin;
import com.formdev.flatlaf.FlatIntelliJLaf;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class SistemaBiblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            UIManager.setLookAndFeel(new FlatIntelliJLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("ERROR EN FLATLAF --> " + e.getMessage());
        }

        // CONEXION BD
        boolean conexionExitosa = false;
        try (Connection conn = ConexionBD.obtenerConexion()) {
            System.out.println("CONEXION EXITOSA!!");
            conexionExitosa = true;
        } catch (SQLException e) {
            System.err.println("ERROR EN BD --> ");
            e.printStackTrace();
        }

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

            System.exit(1);
        }

    }

}
