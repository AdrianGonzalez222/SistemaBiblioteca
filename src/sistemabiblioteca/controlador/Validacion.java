package sistemabiblioteca.controlador;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import java.awt.Image;
import java.awt.Window;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.JToggleButton;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class Validacion {

    public void salirApp() {
        int respuesta = JOptionPane.showConfirmDialog(null,
                "Desea salir del Programa?",
                "Salir",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public void cambiarTema(JToggleButton tgbTema) {
        try {
            String temaClaroIcon = "/sistemabiblioteca/Recursos/img/tema_claro.png";
            String temaOscuroIcon = "/sistemabiblioteca/Recursos/img/tema_oscuro.png";

            if (tgbTema.isSelected()) {
                UIManager.setLookAndFeel(new FlatDarculaLaf()); // OSCURO
                tgbTema.setIcon(new javax.swing.ImageIcon(getClass().getResource(temaOscuroIcon)));
            } else {
                UIManager.setLookAndFeel(new FlatIntelliJLaf()); // CLARO
                tgbTema.setIcon(new javax.swing.ImageIcon(getClass().getResource(temaClaroIcon)));
            }

            // ACTUALIZAR TODAS LAS VENTANAS
            for (Window window : Window.getWindows()) {
                SwingUtilities.updateComponentTreeUI(window);
            }

        } catch (UnsupportedLookAndFeelException e) {
            System.err.println("ERROR AL CARGAR TEMA --> " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ERROR AL CARGAR IMAGEN --> " + e.getMessage());
        }
    }

    public void ocultarTabPlacement(JTabbedPane tpn) {
        tpn.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int runCount, int maxTabHeight) {
                return 0;
            }
        });
    }

    public void validarNumero(KeyEvent e) {
        char c = e.getKeyChar();
        if (!Character.isDigit(c)) {
            e.consume();
        }
    }
    
    public void cargarIcono(JFrame frame) {
        try {
            String libroIcon = "/sistemabiblioteca/Recursos/img/libro_icono.png";
            ImageIcon icon = new ImageIcon(frame.getClass().getResource(libroIcon));
            Image image = icon.getImage();
            frame.setIconImage(image);
        } catch (Exception e) {
            System.err.println("ERROR AL CARGAR ICONO --> " + e.getMessage());
        }
    }

    public void validarLongitud(KeyEvent e, int longitud) {
        javax.swing.text.JTextComponent componente = (javax.swing.text.JTextComponent) e.getSource();
        if (componente.getText().length() >= longitud) {
            e.consume();
        }
    }

}
