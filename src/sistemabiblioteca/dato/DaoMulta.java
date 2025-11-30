package sistemabiblioteca.dato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sistemabiblioteca.ConexionDB;
import sistemabiblioteca.modelo.Multa;

public class DaoMulta {

    // Registrar Multa
    public boolean insertMulta(Multa multa) {
        String sql = "INSERT INTO multa (idCliente, idPrestamo, monto, motivo, fechaGeneracion, estado) VALUES (?, ?, ?, ?, NOW(), 'PENDIENTE')";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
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

    // Listar Multas
    public List<Multa> listarMultas(String estadoFiltro) {
        List<Multa> lista = new ArrayList<>();
        String sql = "SELECT m.*, c.nombres, c.apellidos, c.cedula FROM multa m " +
                     "JOIN cliente c ON m.idCliente = c.id ";
        
        if (!estadoFiltro.equals("TODAS")) {
            sql += "WHERE m.estado = ? ";
        }
        sql += "ORDER BY m.fechaGeneracion DESC";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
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

    // Pagar Multa
    public boolean pagarMulta(int idMulta) {
        String sql = "UPDATE multa SET estado = 'PAGADA', fechaPago = NOW() WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMulta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Anular Multa
    public boolean anularMulta(int idMulta) {
        String sql = "UPDATE multa SET estado = 'ANULADA' WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMulta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Modificar Multa
    public boolean modificarMulta(int idMulta, double nuevoMonto, String nuevoMotivo) {
        String sql = "UPDATE multa SET monto = ?, motivo = ? WHERE id = ? AND estado = 'PENDIENTE'";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuevoMonto);
            ps.setString(2, nuevoMotivo);
            ps.setInt(3, idMulta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String> obtenerPrestamosCliente(int idCliente) {
        List<String> prestamos = new ArrayList<>();
        String sql = "SELECT id, fechaPrestamo FROM prestamo WHERE idCliente = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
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