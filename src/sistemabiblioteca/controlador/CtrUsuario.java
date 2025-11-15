package sistemabiblioteca.controlador;

import sistemabiblioteca.dato.DaoUsuario;
import sistemabiblioteca.modelo.Usuario;

public class CtrUsuario {

    private final DaoUsuario daoUsuario;
    
    public CtrUsuario() {
        this.daoUsuario = new DaoUsuario();
    }
    
    public String login(String username, String password) {
        String msj;
        if (username == null || username.trim().isEmpty()) {
            msj = "ERROR --> USUARIO VACIO O NULO";
            System.err.println(msj);
            return msj;
        }
        if (password == null || password.isEmpty()) {
            msj = "ERROR --> PASSWORD VACIO O NULO";
            System.err.println(msj);
            return msj;
        }
        
        // SQL
        Usuario usuario = daoUsuario.selectUsuario(username, password);
        
        if (usuario != null) {
            int id = usuario.getId();
            msj = String.valueOf(id);
            System.out.println("R --> " + msj);
            return msj; 
        } else {
            msj = "ERROR --> USUARIO NO VALIDO"; 
            System.err.println(msj);
            return msj; 
        }
    }
    
}
