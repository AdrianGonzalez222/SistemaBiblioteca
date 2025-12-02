package sistemabiblioteca.dato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import sistemabiblioteca.ConexionDB;
import sistemabiblioteca.modelo.Usuario;

public class DaoUsuario {

    public Usuario selectUsuario(String username, String password) {
        Usuario usuario = null;
        String sql = """
            SELECT id, username, estado
            FROM usuario
            WHERE username = ?
              AND password = ?
              AND estado = true
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println(ps);
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setId(rs.getInt("id"));
                    usuario.setUsername(rs.getString("username"));
                    usuario.setEstado(rs.getBoolean("estado"));
                    System.out.println(usuario.toString());
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL LOGIN --> " + e.getMessage());
            e.printStackTrace();
        }

        return usuario;
    }

    public boolean updateUsuario(Usuario usuario) {
        boolean update = false;
        String sql = "UPDATE usuario SET username = ?, password = ? WHERE id = ?";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.setInt(3, (int) usuario.getId());

            int fila = ps.executeUpdate();
            if (fila > 0) {
                update = true;
                System.out.println("USUARIO ACTUALIZADO --> " + usuario.getUsername());
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL UPDATE USUARIO --> " + e.getMessage());
            e.printStackTrace();
        }
        return update;
    }

}
