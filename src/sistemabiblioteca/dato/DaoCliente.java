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
        String sql = "UPDATE cliente SET estado = FALSE WHERE id = ?";
        
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(id, estado);
            ps.setInt(2, id);
            
            int fila = ps.executeUpdate();
            if (fila > 0) {
                update = true;
                System.out.println("✅ Cliente eliminado (baja lógica)." +id);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar cliente: " + e.getMessage());
            e.printStackTrace();
        }
        return update;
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
    
}
