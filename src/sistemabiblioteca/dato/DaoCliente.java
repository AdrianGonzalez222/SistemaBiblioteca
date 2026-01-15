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
 * Clase de Acceso a Datos (DAO) para la entidad Cliente.
 * <p>
 * Provee métodos para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * y búsquedas específicas en la base de datos.
 * </p>
 *
 * @author Ortuño Sanche Juliet Diocelin
 */
public class DaoCliente {

    /**
     * Inserta un nuevo registro de cliente en la base de datos.
     *
     * @param cliente Objeto {@link Cliente} con la información a persistir.
     * @return true si la inserción fue exitosa (se afectó al menos una fila), false en caso contrario.
     */
    public boolean agregarCliente(Cliente cliente) {
        boolean insert = false;
        String sql = "INSERT INTO cliente (nombres, apellidos, cedula, correo, telefono, direccion) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getCedula());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getDireccion());

            int fila = ps.executeUpdate();
            if (fila > 0) {
                insert = true;
                System.out.println("Cliente agregado correctamente. -->" + cliente.getNombres() + cliente.getApellidos());
            }

        } catch (SQLException e) {
            System.err.println("Error en el insert al agregar cliente: --> " + e.getMessage());
            e.printStackTrace();
        }
        return insert;
    }

    /**
     * Obtiene una lista de clientes filtrados por su estado (Activos o Inactivos).
     *
     * @param estado true para listar clientes activos, false para los dados de baja.
     * @return Una {@link List} de objetos Cliente encontrados.
     */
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
            System.err.println("Error al listar clientes: " + e.getMessage());
            e.printStackTrace();
        }
        return listaC;
    }

    /**
     * Actualiza la información básica de un cliente existente.
     * No modifica la cédula (por seguridad) ni el estado.
     *
     * @param cliente Objeto Cliente con los nuevos datos y el ID del registro a modificar.
     * @return true si la actualización se realizó correctamente.
     */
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
            ps.setInt(6, (int) cliente.getId());

            int fila = ps.executeUpdate();
            if (fila > 0) {
                actualizar = true;
                System.out.println("Cliente actualizado correctamente. -->" + cliente.getNombres() + cliente.getNombres());
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
            e.printStackTrace();
        }
        return actualizar;
    }

    /**
     * Verifica si un cliente tiene préstamos activos o multas sin pagar según
     * el esquema de la base de datos.
     */
    public boolean tienePendientes(int idCliente) {
        // Consultas basadas en los nombres exactos de tus columnas
        String sqlPrestamos = "SELECT COUNT(*) FROM prestamo WHERE idCliente = ? AND estado = 'PENDIENTE'";
        String sqlMultas = "SELECT COUNT(*) FROM multa WHERE idCliente = ? AND estado = 'PENDIENTE'";

        try (Connection conn = ConexionDB.obtenerConexion()) {

            // 1. Revisar préstamos pendientes
            try (PreparedStatement psP = conn.prepareStatement(sqlPrestamos)) {
                psP.setInt(1, idCliente);
                try (ResultSet rsP = psP.executeQuery()) {
                    if (rsP.next() && rsP.getInt(1) > 0) {
                        return true;
                    }
                }
            }

            // 2. Revisar multas pendientes
            try (PreparedStatement psM = conn.prepareStatement(sqlMultas)) {
                psM.setInt(1, idCliente);
                try (ResultSet rsM = psM.executeQuery()) {
                    if (rsM.next() && rsM.getInt(1) > 0) {
                        return true;
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al validar deudas del cliente: " + e.getMessage());
        }
        return false;
    }

    /**
     * Realiza el borrado lógico o restauración de un cliente cambiando su campo 'estado'.
     *
     * @param id ID del cliente a modificar.
     * @param estado Nuevo estado (true = Restaurar, false = Dar de baja).
     * @return true si el cambio de estado fue exitoso.
     */
    public boolean eliminarCliente(int id, boolean estado) {
        // Si se intenta dar de baja (estado = false), verificamos impedimentos
        if (!estado) {
            if (tienePendientes(id)) {
                System.out.println("No se puede desactivar: El cliente tiene préstamos o multas pendientes.");
                return false;
            }
        }

        String sql = "UPDATE cliente SET estado = ? WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBoolean(1, estado);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar estado del cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Método alternativo para cambiar el estado de un cliente.
     * (Nota: Cumple función similar a 'eliminarCliente', mantenido por compatibilidad).
     *
     * @param idCliente ID del cliente.
     * @param nuevoEstado Nuevo valor booleano para el estado.
     * @return true si la actualización fue exitosa.
     */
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

    /**
     * Verifica si una cédula ya está registrada en la base de datos para otro usuario.
     * Se utiliza para validar duplicados antes de guardar o actualizar.
     *
     * @param cedula El número de cédula a verificar.
     * @param id El ID del cliente actual (en caso de actualización, para excluirse a sí mismo).
     * Enviar 0 si es un registro nuevo.
     * @return true si la cédula ya existe, false si está disponible.
     */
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
            System.err.println("Error al verificar cédula única: " + e.getMessage());
            e.printStackTrace();
        }
        return count > 0;
    }

    /**
     * Wrapper para listar clientes inactivos (Papelera).
     * @return Lista de clientes con estado = false.
     */
    public List<Cliente> listarClienteInactivos() {
        return listarClientes(false);
    }

    /**
     * Busca clientes activos cuya cédula comience con el texto proporcionado.
     * Utiliza SQL LIKE para búsqueda parcial.
     *
     * @param texto Fragmento inicial de la cédula a buscar.
     * @return Lista de clientes coincidentes.
     */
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

    /**
     * Busca clientes activos por coincidencia en Nombres o Apellidos.
     *
     * @param texto Texto a buscar dentro de nombres o apellidos.
     * @return Lista de clientes coincidentes.
     */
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
