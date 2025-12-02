package sistemabiblioteca.controlador;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatIntelliJLaf;
import java.awt.Image;
import java.awt.Window;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JToggleButton;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class Validacion {

    public void validarNumero(KeyEvent e) {
        char c = e.getKeyChar();
        if (!Character.isDigit(c)) {
            e.consume();
        }
    }

    public void validarLongitud(KeyEvent e, int longitud) {
        javax.swing.text.JTextComponent componente = (javax.swing.text.JTextComponent) e.getSource();
        if (componente.getText().length() >= longitud) {
            e.consume();
        }
    }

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

    public void ocultarTabPlacement(JTabbedPane tpn) {
        tpn.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            // A. QUITAR DE LA VISTA
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int runCount, int maxTabHeight) {
                return 0;
            }

            // B. ANULAR EL CLIC DEL MOUSE
            @Override
            public int tabForCoordinate(javax.swing.JTabbedPane pane, int x, int y) {
                return -1;
            }
        });

        // 2. BLOQUEAR TECLADO Y MOUSE WHEEL
        javax.swing.InputMap im = tpn.getInputMap(javax.swing.JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        im.put(javax.swing.KeyStroke.getKeyStroke("UP"), "none");
        im.put(javax.swing.KeyStroke.getKeyStroke("DOWN"), "none");
        im.put(javax.swing.KeyStroke.getKeyStroke("LEFT"), "none");
        im.put(javax.swing.KeyStroke.getKeyStroke("RIGHT"), "none");
        im.put(javax.swing.KeyStroke.getKeyStroke("ctrl TAB"), "none");
        im.put(javax.swing.KeyStroke.getKeyStroke("ctrl shift TAB"), "none");

        tpn.addMouseWheelListener(e -> {
        });
    }

    public void cambiarTema(JToggleButton tgbTema) {
        try {
            String temaClaroIcon = "/sistemabiblioteca/recursos/img/tema_claro.png";
            String temaOscuroIcon = "/sistemabiblioteca/recursos/img/tema_oscuro.png";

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

    public void cargarIcono(JFrame frame) {
        try {
            String libroIcon = "/sistemabiblioteca/recursos/img/libro_icono.png";
            ImageIcon icon = new ImageIcon(frame.getClass().getResource(libroIcon));
            Image image = icon.getImage();
            frame.setIconImage(image);
        } catch (Exception e) {
            System.err.println("ERROR AL CARGAR ICONO --> " + e.getMessage());
        }
    }

    public void verPassword(JToggleButton tgbEye, JPasswordField txtPassword) {
        try {
            String ver = "/sistemabiblioteca/recursos/img/eye_on_claro.png";
            String ocultar = "/sistemabiblioteca/recursos/img/eye_off_claro.png";

            if (tgbEye.isSelected()) {
                tgbEye.setIcon(new javax.swing.ImageIcon(getClass().getResource(ver)));
                txtPassword.setEchoChar((char) 0);
            } else {
                tgbEye.setIcon(new javax.swing.ImageIcon(getClass().getResource(ocultar)));
                txtPassword.setEchoChar('*');
            }
        } catch (Exception e) {
            System.err.println("ERROR AL CARGAR IMAGEN --> " + e.getMessage());
        }
    }

}
