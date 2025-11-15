package sistemabiblioteca.dato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sistemabiblioteca.ConexionDB;
import sistemabiblioteca.modelo.Libro;

/**
 *
 * @author Gonzalez Astudillo Adrian Enrique
 */
public class DaoLibro {

    public boolean insertLibro(Libro libro) {
        boolean insert = false;
        String sql = """
            INSERT INTO libro (nombre, descripcion, autor, editorial, categoria, copias)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, libro.getNombre());
            ps.setString(2, libro.getDescripcion());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getEditorial());
            ps.setString(5, libro.getCategoria());
            ps.setInt(6, libro.getCopias());

            int fila = ps.executeUpdate();
            if (fila > 0) {
                insert = true;
                System.out.println("LIBRO INSERTADO --> " + libro.getNombre());
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL INSERT LIBRO --> " + e.getMessage());
            e.printStackTrace();
        }

        return insert;
    }

    public List<Libro> selectLibros(boolean estado) {
        List<Libro> lista = new ArrayList<>();
        String sql = """
            SELECT id, nombre, descripcion, autor, editorial, categoria, copias, estado
            FROM libro
            WHERE estado = ? 
            ORDER BY nombre ASC
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, estado);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setNombre(rs.getString("nombre"));
                    libro.setDescripcion(rs.getString("descripcion"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setEditorial(rs.getString("editorial"));
                    libro.setCategoria(rs.getString("categoria"));
                    libro.setCopias(rs.getInt("copias"));
                    libro.setEstado(rs.getBoolean("estado"));

                    lista.add(libro);
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL SELECT LIBROS --> " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    public boolean updateLibro(Libro libro) {
        boolean update = false;
        String sql = """
            UPDATE libro
            SET nombre = ?, descripcion = ?, autor = ?, editorial = ?, categoria = ?, copias = ?
            WHERE id = ?
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, libro.getNombre());
            ps.setString(2, libro.getDescripcion());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getEditorial());
            ps.setString(5, libro.getCategoria());
            ps.setInt(6, libro.getCopias());
            ps.setInt(7, (int) libro.getId()); // ID

            int fila = ps.executeUpdate();
            if (fila > 0) {
                update = true;
                System.out.println("LIBRO ACTUALIZADO --> " + libro.getNombre());
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL UPDATE LIBRO --> " + e.getMessage());
            e.printStackTrace();
        }
        return update;
    }

    public List<String> selectDistinct(String columna) {
        List<String> valores = new ArrayList<>();

        // CONSULTA DINAMICA
        String sql = String.format("""
            SELECT DISTINCT %s 
            FROM libro 
            WHERE %s IS NOT NULL AND %s <> '' 
            ORDER BY %s ASC
            """, columna, columna, columna, columna);

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                valores.add(rs.getString(columna));
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL SELECT DISTINCT " + columna + " --> " + e.getMessage());
            e.printStackTrace();
        }

        return valores;
    }

    public boolean updateEstadoLibro(int id, boolean estado) {
        boolean update = false;
        String sql = """
            UPDATE libro
            SET estado = ?
            WHERE id = ?
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, estado);
            ps.setInt(2, id);

            int fila = ps.executeUpdate();
            if (fila > 0) {
                update = true;
                System.out.println("ESTADO ACTUALIZADO --> ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL UPDATE ESTADO LIBRO --> " + e.getMessage());
            e.printStackTrace();
        }

        return update;
    }

    public boolean libroUnico(String nombre, String autor, int idLibro) {
        boolean existe = false;
        String sql;

        if (idLibro <= 0) {
            sql = "SELECT COUNT(*) AS total FROM libro WHERE nombre = ? AND autor = ?"; // INSERT
        } else {
            sql = "SELECT COUNT(*) AS total FROM libro WHERE nombre = ? AND autor = ? AND id != ?"; // UPDATE
        }

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, autor);
            
            if (idLibro > 0) {
                ps.setInt(3, idLibro); // ID EN UPDATE
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    existe = rs.getInt("total") > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL LIBRO_UNICO --> " + e.getMessage());
            e.printStackTrace();
        }

        if (existe) {
            System.err.println("YA EXISTE UN LIBRO CON EL NOMBRE Y AUTOR --> " + nombre + ", " + autor);
        }

        return existe;
    }

}
