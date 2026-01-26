package sistemabiblioteca.controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import sistemabiblioteca.dato.DaoPrestamo;
import sistemabiblioteca.modelo.DetallePrestamo;
import sistemabiblioteca.modelo.Prestamo;

/**
 * Controlador que gestiona la lógica de negocio para el módulo de Préstamos.
 * <p>
 * Actúa como intermediario entre la vista (GUI) y la capa de acceso a datos (DAO),
 * encargándose de validar las reglas de negocio antes de permitir el registro
 * o finalización de préstamos.
 * </p>
 * * @author Chavez Jimenez Andres Eliceo
 */
public class CtrPrestamo {

    private final DaoPrestamo daoPrestamo;
    /**
     * Constructor por defecto.
     * Inicializa la instancia del DAO de Préstamo para la persistencia de datos.
     */
    public CtrPrestamo() {
        this.daoPrestamo = new DaoPrestamo();
    }

    /**
     * Valida los datos y registra un nuevo préstamo en el sistema.
     * <p>
     * Realiza las siguientes validaciones de negocio:
     * <ul>
     * <li>El cliente seleccionado no puede ser nulo, vacío o "Seleccione".</li>
     * <li>La fecha de vencimiento debe ser obligatoria y posterior a la fecha actual.</li>
     * <li>El carrito de libros (tabla) debe contener al menos un ítem.</li>
     * </ul>
     * Si todas las validaciones pasan, construye el objeto {@link Prestamo} con su lista
     * de {@link DetallePrestamo} y lo envía al DAO.
     *
     * @param clienteSeleccionado Objeto seleccionado del ComboBox (formato esperado: "ID - CEDULA - NOMBRE").
     * @param fechaVencimiento    Fecha límite seleccionada para la devolución.
     * @param dtmDetalles         Modelo de la tabla que contiene los libros agregados al carrito.
     * @return Una cadena de texto indicando el éxito ("PRÉSTAMO REGISTRADO EXITOSAMENTE") 
     * o un mensaje de error que comienza con "ERROR -->".
     */
    public String registrarPrestamo(Object clienteSeleccionado, LocalDate fechaVencimiento, DefaultTableModel dtmDetalles) {
        long idCliente;
        
        if (clienteSeleccionado == null || 
            "Seleccione".equalsIgnoreCase(clienteSeleccionado.toString()) || 
            clienteSeleccionado.toString().trim().isEmpty()) {
            return "ERROR --> DEBE SELECCIONAR UN CLIENTE";
        }

        try {
            // Parseamos el ID del cliente de la cadena "ID - CEDULA - NOMBRE"
            String[] parts = clienteSeleccionado.toString().split(" - ");
            idCliente = Long.parseLong(parts[0]);
        } catch (NumberFormatException e) {
            return "ERROR --> CLIENTE SELECCIONADO NO VÁLIDO";
        }

        // 2. Validar Fecha
        if (fechaVencimiento == null) {
            return "ERROR --> DEBE SELECCIONAR UNA FECHA DE VENCIMIENTO";
        }
        if (!fechaVencimiento.isAfter(LocalDate.now())) {
            return "ERROR --> LA FECHA DE VENCIMIENTO DEBE SER MAYOR A LA FECHA ACTUAL";
        }

        // 3. Validar Carrito
        if (dtmDetalles.getRowCount() == 0) {
            return "ERROR --> DEBE AGREGAR AL MENOS UN LIBRO AL PRÉSTAMO";
        }

        // 4. Crear Objeto Prestamo
        Prestamo prestamo = new Prestamo();
        prestamo.setIdCliente((int) idCliente);
        prestamo.setFechaVencimiento(fechaVencimiento);
        prestamo.setEstado("PENDIENTE");
        prestamo.setHayMulta(false);

        // 5. Procesar Detalles (AQUÍ ESTABA EL ERROR)
        List<DetallePrestamo> detalles = new ArrayList<>();

        for (int i = 0; i < dtmDetalles.getRowCount(); i++) {
            try {
                String idStr = dtmDetalles.getValueAt(i, 0).toString();
                String nomStr = dtmDetalles.getValueAt(i, 1).toString();
                String cantStr = dtmDetalles.getValueAt(i, 5).toString();

                int idLibro = (int) Long.parseLong(idStr);
                int cantidad = Integer.parseInt(cantStr);

                detalles.add(new DetallePrestamo(idLibro, cantidad, nomStr));

            } catch (NumberFormatException e) {
                System.err.println("ERROR AL LEER DETALLE DE TABLA: " + e.getMessage());
                return "ERROR INTERNO AL PROCESAR LIBROS (FILA " + (i + 1) + ")";
            }
        }
        prestamo.setDetalles(detalles);

        // 6. Guardar en BD
        if (daoPrestamo.insertPrestamo(prestamo)) {
            return "PRÉSTAMO REGISTRADO EXITOSAMENTE";
        } else {
            return "ERROR --> NO SE PUDO REGISTRAR EL PRÉSTAMO EN LA BASE DE DATOS";
        }
    }

    public String ampliarPlazo(int idPrestamo, LocalDate nuevaFecha) {
        // Validación 1: Fecha nula
        if (nuevaFecha == null) {
            return "ERROR --> DEBE SELECCIONAR UNA NUEVA FECHA";
        }
        // Validación 2: Fecha debe ser mayor a hoy
        if (!nuevaFecha.isAfter(LocalDate.now())) {
            return "ERROR --> LA NUEVA FECHA DEBE SER MAYOR A LA ACTUAL";
        }

        // Convertir LocalDate a SQL Date
        java.sql.Date fechaSql = java.sql.Date.valueOf(nuevaFecha);

        if (daoPrestamo.actualizarFechaVencimiento(idPrestamo, fechaSql)) {
            return "PLAZO ACTUALIZADO EXITOSAMENTE";
        } else {
            return "ERROR --> NO SE PUDO ACTUALIZAR EN BASE DE DATOS";
        }
    }
    /**
     * Finaliza el ciclo de vida de un préstamo (Devolución).
     * <p>
     * Cambia el estado del préstamo a "DEVUELTO" y registra si hubo alguna incidencia
     * que generara multa. Valida que el ID del préstamo sea correcto antes de llamar al DAO.
     * </p>
     *
     * @param idPrestamo ID del préstamo a finalizar (como cadena de texto).
     * @param hayMulta   Indicador booleano (true = se aplicó multa, false = devolución limpia).
     * @return Mensaje de éxito "PRESTAMO FINALIZADO EXITOSAMENTE" o mensaje de error.
     */
    public String finalizarPrestamo(String idPrestamo, boolean hayMulta) {
        String msj;
        int id;

        try {
            if (idPrestamo == null || idPrestamo.trim().isEmpty()) {
                return "ERROR --> DEBE SELECCIONAR UN PRÉSTAMO DE LA TABLA.";
            }
            id = Integer.parseInt(idPrestamo.trim());
        } catch (NumberFormatException e) {
            return "ERROR --> ID DE PRÉSTAMO NO ES VÁLIDO.";
        }

        if (daoPrestamo.updateFinalizarPrestamo(id, hayMulta)) {
            msj = "PRESTAMO FINALIZADO EXITOSAMENTE";
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO FINALIZAR EL PRÉSTAMO";
            System.err.println(msj);
        }

        return msj;
    }
    
    /**
     * Genera un modelo de ComboBox con la lista de clientes activos.
     * Utilizado para poblar el selector de clientes en la vista de registro.
     *
     * @return Un {@link DefaultComboBoxModel} con cadenas formateadas "ID - Cédula - Nombre".
     * Incluye un elemento "Seleccione" por defecto al inicio.
     */
    public DefaultComboBoxModel<String> comboClientes() {
        List<Object[]> clientes = daoPrestamo.selectClientesActivos();
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();

        modelo.addElement("Seleccione"); // Valor por defecto

        if (clientes != null) {
            for (Object[] cliente : clientes) {
                // Formato: "CEDULA - NOMBRES"
                modelo.addElement(cliente[0].toString() + " - " + cliente[1].toString() + " - " + cliente[2].toString());
            }
        }
        return modelo;
    }

    /**
     * Obtiene la lista de libros disponibles (stock > 0) para mostrar en la tabla de selección.
     * Convierte la lista cruda del DAO en una matriz de objetos compatible con JTable.
     *
     * @return Matriz {@code Object[][]} con los datos de los libros. Retorna matriz vacía si no hay datos.
     */
    public Object[][] listaLibrosDisponibles() {
        List<Object[]> libros = daoPrestamo.selectLibrosDisponibles();

        if (libros == null || libros.isEmpty()) {
            return new Object[0][0];
        }

        Object[][] datos = new Object[libros.size()][6];
        for (int i = 0; i < libros.size(); i++) {
            datos[i] = libros.get(i);
        }
        return datos;
    }

    /**
     * Obtiene el historial de préstamos del sistema filtrado por estado.
     *
     * @param estado Filtro de estado ("PENDIENTE", "DEVUELTO" o "TODOS").
     * @return Matriz {@code Object[][]} con las columnas: 
     * [ID, Cédula, Cliente, F.Préstamo, F.Vencimiento, F.Devolución, Estado, Multa].
     */
    public Object[][] listaPrestamos(String estado) {
        List<Object[]> prestamos = daoPrestamo.selectPrestamos(estado);

        if (prestamos == null || prestamos.isEmpty()) {
            return new Object[0][8];
        }

        Object[][] datos = new Object[prestamos.size()][8];
        for (int i = 0; i < prestamos.size(); i++) {
            datos[i] = prestamos.get(i);
        }
        return datos;
    }

    /**
     * Recupera los detalles (libros prestados) de un préstamo específico.
     * Se utiliza para mostrar qué libros contiene un préstamo al seleccionarlo en el historial.
     *
     * @param idPrestamo ID del préstamo a consultar.
     * @return Matriz {@code Object[][]} con las columnas:
     * [Nombre Libro, Autor, Editorial, Categoría, Cantidad].
     */
    public Object[][] listaDetallesPrestamo(long idPrestamo) {
        List<Object[]> lista = daoPrestamo.selectDetallesPrestamo(idPrestamo);
        if (lista == null || lista.isEmpty()) {
            return new Object[0][5];
        }
        Object[][] datos = new Object[lista.size()][5];
        for (int i = 0; i < lista.size(); i++) {
            datos[i] = lista.get(i);
        }
        return datos;
    }
}
