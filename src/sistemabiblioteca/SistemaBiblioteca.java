package sistemabiblioteca;

import sistemabiblioteca.Vista.FrmLogin;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class SistemaBiblioteca {

    // DESIGN
    public static String UI_DESIGN = "Nimbus"; // Nimbus, Windows

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if (UI_DESIGN.equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("LOOK AND FEEL NO SOPORTADO --> " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("CLASE LOOK AND FEEL NO ENCONTRADA --> " + e.getMessage());
        } catch (InstantiationException e) {
            System.err.println("ERROR AL INSTANCIAR LOOK AND FEEL --> " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("ACCESO ILEGAL A LOOK AND FEEL --> " + e.getMessage());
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
