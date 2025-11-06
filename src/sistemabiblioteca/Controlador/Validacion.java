package sistemabiblioteca.Controlador;

import javax.swing.JOptionPane;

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

}
