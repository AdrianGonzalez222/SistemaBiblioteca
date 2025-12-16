package sistemabiblioteca.dato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sistemabiblioteca.ConexionDB;
import sistemabiblioteca.modelo.Multa;

/**
 * Clase de Acceso a Datos (DAO) para la gestión de Multas en la base de datos.
 * Contiene los métodos para realizar operaciones CRUD y consultas relacionadas.
 *
 * @author Aguilar Villafuerte Daniel Mateo
 */
public class DaoMulta {

    /**
     * Inserta un nuevo registro de multa en la base de datos con estado
     * PENDIENTE.
     *
     * @param multa Objeto Multa que contiene la información a registrar
     * (cliente, préstamo, monto, motivo).
     * @return true si la inserción fue exitosa, false si ocurrió un error.
     */
    public boolean insertMulta(Multa multa) {
        String sql = "INSERT INTO multa (idCliente, idPrestamo, monto, motivo, fechaGeneracion, estado) VALUES (?, ?, ?, ?, NOW(), 'PENDIENTE')";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, multa.getIdCliente());
            ps.setInt(2, multa.getIdPrestamo());
            ps.setDouble(3, multa.getMonto());
            ps.setString(4, multa.getMotivo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Obtiene una lista de multas desde la base de datos, con opción de
     * filtrado por estado. Realiza un JOIN con la tabla de clientes para
     * obtener datos personales.
     *
     * @param estadoFiltro Estado por el cual filtrar ('TODAS', 'PENDIENTE',
     * 'PAGADA', 'ANULADA').
     * @return Lista de objetos Multa con la información recuperada.
     */
    public List<Multa> listarMultas(String estadoFiltro) {
        List<Multa> lista = new ArrayList<>();
        String sql = "SELECT m.*, c.nombres, c.apellidos, c.cedula FROM multa m "
                + "JOIN cliente c ON m.idCliente = c.id ";

        if (!estadoFiltro.equals("TODAS")) {
            sql += "WHERE m.estado = ? ";
        }
        sql += "ORDER BY m.fechaGeneracion DESC";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            if (!estadoFiltro.equals("TODAS")) {
                ps.setString(1, estadoFiltro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Multa m = new Multa();
                    m.setId(rs.getInt("id"));
                    m.setIdCliente(rs.getInt("idCliente"));
                    m.setIdPrestamo(rs.getInt("idPrestamo"));
                    m.setMonto(rs.getDouble("monto"));
                    m.setMotivo(rs.getString("motivo"));
                    m.setFechaGeneracion(rs.getTimestamp("fechaGeneracion").toLocalDateTime());
                    if (rs.getTimestamp("fechaPago") != null) {
                        m.setFechaPago(rs.getTimestamp("fechaPago").toLocalDateTime());
                    }
                    m.setEstado(rs.getString("estado"));
                    m.setNombreCliente(rs.getString("nombres") + " " + rs.getString("apellidos"));
                    m.setCedulaCliente(rs.getString("cedula"));
                    lista.add(m);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Actualiza el estado de una multa a 'PAGADA' y registra la fecha actual
     * como fecha de pago.
     *
     * @param idMulta ID único de la multa a pagar.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean pagarMulta(int idMulta) {
        String sql = "UPDATE multa SET estado = 'PAGADA', fechaPago = NOW() WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMulta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Realiza el borrado lógico de una multa cambiando su estado a 'ANULADA'.
     *
     * @param idMulta ID único de la multa a anular.
     * @return true si la anulación fue exitosa, false en caso contrario.
     */
    public boolean anularMulta(int idMulta) {
        String sql = "UPDATE multa SET estado = 'ANULADA' WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMulta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Modifica el monto y el motivo de una multa existente, siempre y cuando
     * esté en estado 'PENDIENTE'.
     *
     * @param idMulta ID único de la multa a modificar.
     * @param nuevoMonto Nuevo valor monetario de la multa.
     * @param nuevoMotivo Nueva descripción del motivo.
     * @return true si la modificación fue exitosa, false si falló o si la multa
     * no estaba pendiente.
     */
    public boolean modificarMulta(int idMulta, double nuevoMonto, String nuevoMotivo) {
        String sql = "UPDATE multa SET monto = ?, motivo = ? WHERE id = ? AND estado = 'PENDIENTE'";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuevoMonto);
            ps.setString(2, nuevoMotivo);
            ps.setInt(3, idMulta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Consulta los préstamos asociados a un cliente específico.
     *
     * @param idCliente ID del cliente del cual se buscan los préstamos.
     * @return Lista de Strings con el formato "ID - Fecha: YYYY-MM-DD".
     */
    public List<String> obtenerPrestamosCliente(int idCliente) {
        List<String> prestamos = new ArrayList<>();
        String sql = "SELECT id, fechaPrestamo FROM prestamo WHERE idCliente = ?";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                prestamos.add(rs.getInt("id") + " - Fecha: " + rs.getDate("fechaPrestamo"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return prestamos;
    }
}
