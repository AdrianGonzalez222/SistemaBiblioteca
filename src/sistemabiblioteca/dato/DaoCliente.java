/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca.dato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sistemabiblioteca.modelo.Cliente;
import sistemabiblioteca.ConexionDB;

/**
 *
 * @author Usuario
 */
public class DaoCliente {
    public boolean agregarCliente(Cliente cliente) {
       boolean insert = false;
        String sql = "INSERT INTO cliente (nombres, apellidos, cedula, correo, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getCedula());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getDireccion());

            int fila = ps.executeUpdate();
            if (fila > 0){
                insert = true;
                System.out.println("✅ Cliente agregado correctamente. -->" + cliente.getNombres() + cliente.getApellidos());
            }

        } catch (SQLException e) {
            System.err.println("❌ Error en el insert al agregar cliente: --> " + e.getMessage());
            e.printStackTrace();
        }
        return insert;
    }

    public List<Cliente> listarClientes(boolean estado) {
        List<Cliente> listaC = new ArrayList<>();

        String sql = "SELECT * FROM cliente WHERE estado = ?";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, estado);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getInt("id"));
                    cliente.setNombres(rs.getString("nombres"));
                    cliente.setApellidos(rs.getString("apellidos"));
                    cliente.setCedula(rs.getString("cedula"));
                    cliente.setCorreo(rs.getString("correo"));
                    cliente.setTelefono(rs.getString("telefono"));
                    cliente.setDireccion(rs.getString("direccion"));

                    if (rs.getTimestamp("fecha_registro") != null) {
                        cliente.setFecha_registro(rs.getTimestamp("fecha_registro").toLocalDateTime().toLocalDate());
                    }
                    cliente.setEstado(rs.getBoolean("estado"));

                    listaC.add(cliente);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error al listar clientes: " + e.getMessage());
            e.printStackTrace();
        }
        return listaC;
    }

    public boolean actualizarCliente(Cliente cliente) {
        boolean actualizar = false;
        String sql = """
                UPDATE cliente
                SET nombres=?, apellidos=?, correo=?, telefono=?, direccion=?
                WHERE id=?
            """;
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getDireccion());
            ps.setInt(6, (int)cliente.getId());

            int fila = ps.executeUpdate();
            if (fila > 0){
                actualizar = true;
                System.out.println("✅ Cliente actualizado correctamente. -->" + cliente.getNombres() + cliente.getNombres());
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar cliente: " + e.getMessage());
            e.printStackTrace();
        }
        return actualizar;
    }

    public boolean eliminarCliente(int id, boolean estado) {
        boolean update = false;
        String sql = "UPDATE cliente SET estado = ? WHERE id = ?";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, estado);
            ps.setInt(2, id);

            int fila = ps.executeUpdate();
            if (fila > 0) {
                update = true;
                System.out.println("✅ Cliente actualizado el estado. ID:" + id + ", Estado:" + estado);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar estado del cliente: " + e.getMessage());
            e.printStackTrace();
        }
        return update;
    }

    public boolean actualizarEstadoCliente(int idCliente, boolean nuevoEstado) {
        String sql = "UPDATE cliente SET estado = ? WHERE id = ?";

        try (Connection con = ConexionDB.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, nuevoEstado);
            ps.setInt(2, idCliente);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizando estado: " + e.getMessage());
            return false;
        }
    }

    public boolean existeCedula(String cedula, int id) {
        String sql = "SELECT COUNT(*) FROM cliente WHERE cedula = ? AND id != ?";
        int count = 0;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cedula);
            ps.setInt(2, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al verificar cédula única: " + e.getMessage());
            e.printStackTrace();
        }
        return count > 0;
    }

    public List<Cliente> listarClienteInactivos(){
        return listarClientes(false);
    }

    public List<Cliente> buscarPorCedula(String texto) {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente WHERE estado = true AND cedula LIKE ?";

        try (Connection con = ConexionDB.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, texto + "%"); // empieza con...

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setCedula(rs.getString("cedula"));
                c.setNombres(rs.getString("nombres"));
                c.setApellidos(rs.getString("apellidos"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setDireccion(rs.getString("direccion"));
                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public List<Cliente> buscarPorNombres(String texto) {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente WHERE estado = true AND (nombres LIKE ? OR apellidos LIKE ?)";

        try (Connection con = ConexionDB.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setCedula(rs.getString("cedula"));
                c.setNombres(rs.getString("nombres"));
                c.setApellidos(rs.getString("apellidos"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setDireccion(rs.getString("direccion"));
                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }


}
