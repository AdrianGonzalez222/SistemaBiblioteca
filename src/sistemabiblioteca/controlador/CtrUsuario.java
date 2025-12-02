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

    public String actualizarUsuario(String idStr, String username, String password) {
        String msj;
        int id;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                return "ERROR --> ID DE USUARIO NO ENCONTRADO.";
            }
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            return "ERROR --> ID DE USUARIO NO VALIDO.";
        }

        if (username == null || username.trim().isEmpty()) {
            msj = "ERROR --> USERNAME INVALIDO";
            System.err.println(msj);
            return msj;
        }

        if (password == null || password.trim().isEmpty()) {
            msj = "ERROR --> PASSWORD INVALIDO";
            System.err.println(msj);
            return msj;
        }

        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setUsername(username);
        usuario.setPassword(password);

        if (daoUsuario.updateUsuario(usuario)) {
            msj = "USUARIO ACTUALIZADO CORRECTAMENTE\n" + usuario.toString();
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO ACTUALIZAR EL USUARIO";
            System.err.println(msj);
        }

        return msj;
    }

}
