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
 * Clase de Acceso a Datos (DAO) para la entidad Préstamo.
 * Maneja las operaciones CRUD y transacciones complejas que involucran
 * múltiples tablas (prestamo, prestamo_libro, libro).
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class DaoPrestamo {

    /**
     * Inserta un nuevo préstamo en la base de datos utilizando una TRANSACCIÓN.
     * <p>Pasos que realiza:</p>
     * <ol>
     * <li>Inserta la cabecera en la tabla "prestamo".</li>
     * <li>Obtiene el ID generado autoincremental.</li>
     * <li>Inserta cada libro en la tabla "prestamo_libro".</li>
     * <li>Actualiza (resta) el stock en la tabla "libro".</li>
     * </ol>
     * Si algo falla, se realiza un ROLLBACK para no dejar datos inconsistentes.
     *
     * @param prestamo Objeto con la información del préstamo y sus detalles.
     * @return true si todo el proceso es exitoso, false si ocurre un error.
     */
    public boolean insertPrestamo(Prestamo prestamo) {

        // 1. INSERT ajustado a tu imagen: idCliente, fechaVencimiento, estado, hayMulta
        // (fechaPrestamo se llena sola por defecto en BD)
        String sqlPrestamo = "INSERT INTO prestamo (idCliente, fechaVencimiento, estado, hayMulta) VALUES (?,?,?,?)";

        String sqlDetalle = "INSERT INTO prestamo_libro (idPrestamo, idLibro, cantidad) VALUES (?,?,?)";
        String sqlUpdateLibro = "UPDATE libro SET copias = copias - ? WHERE id=?";

        Connection conn = null;
        try {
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
            if (rs.next()) {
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
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
            }
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
            }
        }
    }

    public boolean actualizarFechaVencimiento(int idPrestamo, java.sql.Date nuevaFecha) {
    String sql = "UPDATE prestamo SET fechaVencimiento = ? WHERE id = ?";
    try (Connection conn = ConexionDB.obtenerConexion(); 
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setDate(1, nuevaFecha);
        ps.setInt(2, idPrestamo);
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("Error al ampliar plazo: " + e.getMessage());
        return false;
    }
}
    
    /**
     * Finaliza un préstamo (Devolución) mediante una TRANSACCIÓN.
     * <p>Pasos:</p>
     * <ol>
     * <li>Consulta los libros prestados para saber cuánto stock devolver.</li>
     * <li>Actualiza el estado del préstamo a 'DEVUELTO' y establece la fecha de devolución.</li>
     * <li>Suma la cantidad devuelta al stock de la tabla `libro`.</li>
     * </ol>
     *
     * @param idPrestamo ID del préstamo a finalizar.
     * @param motivoMulta true si se aplica multa, false en caso contrario.
     * @return true si la devolución se procesa correctamente.
     */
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
                if (conn != null) {
                    conn.rollback();
                }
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

    /**
     * Obtiene una lista de préstamos filtrados por estado para mostrar en la tabla.
     * Realiza un JOIN con la tabla Cliente para mostrar nombres en lugar de IDs.
     *
     * @param estado Estado a filtrar ("PENDIENTE", "DEVUELTO" o "TODOS").
     * @return Lista de arreglos de objetos con los datos formateados para la tabla.
     */
    public List<Object[]> selectPrestamos(String estado) {
        List<Object[]> lista = new ArrayList<>();
        String sql = """
                     SELECT p.id, c.nombres, c.cedula, p.fechaPrestamo, p.fechaVencimiento, p.fechaDevolucion, p.estado, p.hayMulta
                     FROM prestamo p
                     JOIN cliente c ON p.idCliente = c.id
                     """;

        // 2. Condición Dinámica: Solo agregamos el filtro si NO es "TODOS"
        if (!estado.equalsIgnoreCase("TODOS")) {
            sql += " WHERE p.estado = ? ";
        }

        // 3. Agregamos el ordenamiento al final
        sql += " ORDER BY p.fechaPrestamo DESC";

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            // 4. Solo seteamos el parámetro si la condición entró en el IF de arriba
            if (!estado.equalsIgnoreCase("TODOS")) {
                ps.setString(1, estado);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = new Object[8];
                    fila[0] = rs.getLong("id"); // getLong
                    fila[1] = rs.getString("cedula");
                    fila[2] = rs.getString("nombres");
                    fila[3] = rs.getObject("fechaPrestamo");
                    fila[4] = rs.getObject("fechaVencimiento");

                    Object fechaDev = rs.getObject("fechaDevolucion");
                    if (fechaDev == null) {
                        fila[5] = "SIN ASIGNAR";
                    } else {
                        fila[5] = fechaDev;
                    }
                    fila[6] = rs.getObject("estado");
                    fila[7] = rs.getBoolean("hayMulta") ? "MULTA PREPARADA" : "NO APLICA";
                    lista.add(fila);
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL SELECT PRESTAMOS --> " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Recupera los detalles (libros) de un préstamo específico.
     * Usado para mostrar qué libros tiene un préstamo cuando se selecciona en la tabla.
     *
     * @param idPrestamo ID del préstamo a consultar.
     * @return Lista de objetos con Nombre, Autor, Editorial, Categoría y Cantidad.
     */
    public List<Object[]> selectDetallesPrestamo(long idPrestamo) { // long
        List<Object[]> lista = new ArrayList<>();
        String sql = """
            SELECT l.nombre, l.autor, l.editorial, l.categoria, pl.cantidad
            FROM prestamo_libro pl
            JOIN libro l ON pl.idLibro = l.id
            WHERE pl.idPrestamo = ?
        """;

        try (Connection conn = ConexionDB.obtenerConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPrestamo); // setLong

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = new Object[5];
                    fila[0] = rs.getString("nombre");
                    fila[1] = rs.getString("autor");
                    fila[2] = rs.getString("editorial"); // Nuevo
                    fila[3] = rs.getString("categoria"); // Nuevo
                    fila[4] = rs.getInt("cantidad");
                    lista.add(fila);
                }
            }
        } catch (SQLException e) {
            System.err.println("ERROR SQL SELECT DETALLES PRESTAMO --> " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Obtiene la lista de clientes activos para llenar el ComboBox de la vista.
     * @return Lista de objetos con ID, Cédula y Nombres completos.
     */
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

    /**
     * Obtiene los libros disponibles (estado activo y stock > 0).
     * @return Lista de objetos con datos del libro para la tabla de selección.
     */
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
