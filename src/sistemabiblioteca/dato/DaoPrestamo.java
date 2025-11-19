package sistemabiblioteca.dato;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import sistemabiblioteca.ConexionDB;
import sistemabiblioteca.modelo.DetallePrestamo;
import sistemabiblioteca.modelo.Prestamo;

/**
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class DaoPrestamo {
    
    public boolean insertPrestamo(Prestamo prestamo){
        
        // 1. INSERT ajustado a tu imagen: idCliente, fechaVencimiento, estado, hayMulta
        // (fechaPrestamo se llena sola por defecto en BD)
        String sqlPrestamo = "INSERT INTO prestamo (idCliente, fechaVencimiento, estado, hayMulta) VALUES (?,?,?,?)";
        
        String sqlDetalle = "INSERT INTO prestamo_libro (idPrestamo, idLibro, cantidad) VALUES (?,?,?)";
        String sqlUpdateLibro = "UPDATE libro SET copias = copias - ? WHERE id=?";
        
        Connection conn = null;
        try{
            conn = ConexionDB.obtenerConexion();
            conn.setAutoCommit(false); // Iniciar Transacción
            
            PreparedStatement psPrestamo = conn.prepareStatement(sqlPrestamo, Statement.RETURN_GENERATED_KEYS);
            PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle);
            PreparedStatement psUpdateLibro = conn.prepareStatement(sqlUpdateLibro);
            
            // Asignar valores (4 parámetros)
            psPrestamo.setLong(1, prestamo.getIdCliente());
            psPrestamo.setObject(2, prestamo.getFechaVencimiento());
            psPrestamo.setString(3, prestamo.getEstado());
            psPrestamo.setBoolean(4, false); // Al crear, hayMulta es 0 (false)
            
            psPrestamo.executeUpdate();
            
            ResultSet rs = psPrestamo.getGeneratedKeys();
            long idPrestamo;
            if(rs.next()){
                idPrestamo = rs.getLong(1);
            } else {
                throw new SQLException("No se pudo obtener el ID del préstamo.");
            }
            
            // Detalles de libros
            for (DetallePrestamo detalle : prestamo.getDetalles()) {
                psDetalle.setLong(1, idPrestamo); 
                psDetalle.setLong(2, detalle.getIdLibro()); 
                psDetalle.setInt(3, detalle.getCantidad());
                psDetalle.addBatch();
                
                // Restar stock
                psUpdateLibro.setInt(1, detalle.getCantidad());
                psUpdateLibro.setLong(2, detalle.getIdLibro()); 
                psUpdateLibro.addBatch();
            }

            psDetalle.executeBatch();
            psUpdateLibro.executeBatch();
            
            conn.commit(); // Confirmar
            psDetalle.close();
            psUpdateLibro.close();
            
            System.out.println("PRÉSTAMO INSERTADO --> ID: " + idPrestamo);
            return true;
            
        } catch (SQLException e) {
            System.err.println("ERROR TRANSACCION PRESTAMO --> " + e.getMessage());
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { }
            return false;
        } finally {
            try { if (conn != null) { conn.setAutoCommit(true); conn.close(); } } catch (SQLException e) {}
        }
    }
    
    public boolean updateFinalizarPrestamo(long idPrestamo, boolean motivoMulta) { // long
        String sqlUpdatePrestamo = "UPDATE prestamo SET estado = 'DEVUELTO', fechaDevolucion = NOW(), hayMulta = ? WHERE id = ?";
        String sqlSelectDetalles = "SELECT idLibro, cantidad FROM prestamo_libro WHERE idPrestamo = ?";
        String sqlUpdateLibro = "UPDATE libro SET copias = copias + ? WHERE id = ?";

        Connection conn = null;
        try {
            conn = ConexionDB.obtenerConexion();
            conn.setAutoCommit(false); // Iniciar Transacción

            // 1. Obtener detalles
            List<DetallePrestamo> detalles = new ArrayList<>();
            try (PreparedStatement psSelect = conn.prepareStatement(sqlSelectDetalles)) {
                psSelect.setLong(1, idPrestamo); // setLong
                ResultSet rs = psSelect.executeQuery();
                while (rs.next()) {
                    DetallePrestamo d = new DetallePrestamo();
                    d.setIdLibro(rs.getInt("idLibro")); // getLong
                    d.setCantidad(rs.getInt("cantidad"));
                    detalles.add(d);
                }
            }

            if (detalles.isEmpty()) {
                throw new SQLException("Préstamo sin libros, no se puede finalizar.");
            }

            // 2. Actualizar 'prestamo'
            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdatePrestamo)) {
                psUpdate.setBoolean(1, motivoMulta);
                psUpdate.setLong(2, idPrestamo); // setLong
                psUpdate.executeUpdate();
            }
            
            // 3. Actualizar stock 'libro'
            try (PreparedStatement psUpdateLibro = conn.prepareStatement(sqlUpdateLibro)) {
                for (DetallePrestamo detalle : detalles) {
                    psUpdateLibro.setInt(1, detalle.getCantidad());
                    psUpdateLibro.setLong(2, detalle.getIdLibro()); // setLong
                    psUpdateLibro.addBatch();
                }
                psUpdateLibro.executeBatch();
            }

            conn.commit(); // Finalizar Transacción
            System.out.println("PRÉSTAMO FINALIZADO --> ID: " + idPrestamo);
            return true;

        } catch (SQLException e) {
            System.err.println("ERROR SQL FINALIZAR PRESTAMO (ROLLBACK) --> " + e.getMessage());
            e.printStackTrace();
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.err.println("ERROR AL HACER ROLLBACK --> " + ex.getMessage());
            }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("ERROR AL CERRAR CONEXIÓN --> " + e.getMessage());
            }
        }
    }
    
    public List<Object[]> selectPrestamos(String estado){
        List<Object[]> lista = new ArrayList<>();
        String sql = """
                     SELECT p.id, c.nombres, c.apellidos, p.fechaPrestamo, p.fechaVencimiento, p.fechaDevolucion, p.estado, p.hayMulta
                     FROM prestamo p
                     JOIN cliente c ON p.idCliente = c.id
                     WHERE p.estado = ?
                     ORDER BY p.fechaPrestamo DESC
                     """;
        
        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,estado);
            
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()){
                    Object[] fila = new Object[7];
                    fila[0] = rs.getLong("id"); // getLong
                    fila[1] = rs.getString("nombres") + " " + rs.getString("apellidos");
                    fila[2] = rs.getObject("fechaPrestamo");
                    fila[3] = rs.getObject("fechaVencimiento");
                    fila[4] = rs.getObject("fechaDevolucion");
                    fila[5] = rs.getObject("estado");
                    fila[6] = rs.getBoolean("hayMulta") ? "MULTA PREPARADA" : "NO APLICA";
                    lista.add(fila);
                }
            }
        }catch (SQLException e){
            System.err.println("ERROR SQL SELECT PRESTAMOS --> " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Object[]> selectDetallesPrestamo(long idPrestamo) { // long
        List<Object[]> lista = new ArrayList<>();
        String sql = """
            SELECT l.nombre, l.autor, pl.cantidad
            FROM prestamo_libro pl
            JOIN libro l ON pl.idLibro = l.id
            WHERE pl.idPrestamo = ?
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPrestamo); // setLong

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = new Object[3];
                    fila[0] = rs.getString("nombre");
                    fila[1] = rs.getString("autor");
                    fila[2] = rs.getInt("cantidad");
                    lista.add(fila);
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL SELECT DETALLES PRESTAMO --> " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Object[]> selectClientesActivos() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, cedula, nombres, apellidos FROM cliente WHERE estado = true ORDER BY nombres ASC";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Object[] fila = new Object[3];
                fila[0] = rs.getLong("id"); // getLong
                fila[1] = rs.getString("cedula");
                fila[2] = rs.getString("nombres") + " " + rs.getString("apellidos");
                lista.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL SELECT CLIENTES ACTIVOS --> " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }
    
    public List<Object[]> selectLibrosDisponibles() {
        List<Object[]> lista = new ArrayList<>();
        // Corregido para traer 6 columnas (incluyendo ID, Editorial, Categoria)
        String sql = "SELECT id, nombre, autor, editorial, categoria, copias FROM libro WHERE estado = true AND copias > 0 ORDER BY nombre ASC";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Object[] fila = new Object[6];
                fila[0] = rs.getLong("id");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("autor");
                fila[3] = rs.getString("editorial");
                fila[4] = rs.getString("categoria");
                fila[5] = rs.getInt("copias");
                lista.add(fila);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}
