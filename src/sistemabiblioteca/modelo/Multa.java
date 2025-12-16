package sistemabiblioteca.modelo;

import java.time.LocalDateTime;

/**
 * Clase que representa la entidad Multa o Sanción dentro del sistema. Contiene
 * los datos relacionados con el cobro por retrasos o daños en los préstamos,
 * así como campos auxiliares para la visualización de datos del cliente.
 *
 * @author Aguilar Villafuerte Daniel Mateo
 */
public class Multa {

    private int id;
    private int idCliente;
    private int idPrestamo;
    private double monto;
    private String motivo;
    private LocalDateTime fechaGeneracion;
    private LocalDateTime fechaPago;
    private String estado;

    // Campos auxiliares para visualización (no necesariamente persisten en la tabla 'multa')
    private String nombreCliente;
    private String cedulaCliente;

    /**
     * Constructor vacío por defecto. Necesario para instanciación básica o
     * frameworks de mapeo.
     */
    public Multa() {
    }

    /**
     * Constructor parametrizado para crear una instancia con todos los datos
     * principales.
     *
     * @param id Identificador único de la multa.
     * @param idCliente Identificador del cliente sancionado.
     * @param idPrestamo Identificador del préstamo asociado a la multa.
     * @param monto Cantidad monetaria de la multa.
     * @param motivo Razón o descripción de la sanción.
     * @param fechaGeneracion Fecha y hora en que se creó la multa.
     * @param fechaPago Fecha y hora en que se pagó (puede ser null si está
     * pendiente).
     * @param estado Estado actual (ej. PENDIENTE, PAGADA, ANULADA).
     */
    public Multa(int id, int idCliente, int idPrestamo, double monto, String motivo, LocalDateTime fechaGeneracion, LocalDateTime fechaPago, String estado) {
        this.id = id;
        this.idCliente = idCliente;
        this.idPrestamo = idPrestamo;
        this.monto = monto;
        this.motivo = motivo;
        this.fechaGeneracion = fechaGeneracion;
        this.fechaPago = fechaPago;
        this.estado = estado;
    }

    // --- Getters y Setters ---
    /**
     * Obtiene el ID de la multa.
     *
     * @return Identificador entero.
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el ID de la multa.
     *
     * @param id Identificador entero.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el ID del cliente asociado.
     *
     * @return Identificador del cliente.
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el ID del cliente asociado.
     *
     * @param idCliente Identificador del cliente.
     */
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    /**
     * Obtiene el ID del préstamo asociado.
     *
     * @return Identificador del préstamo.
     */
    public int getIdPrestamo() {
        return idPrestamo;
    }

    /**
     * Establece el ID del préstamo asociado.
     *
     * @param idPrestamo Identificador del préstamo.
     */
    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    /**
     * Obtiene el monto de la multa.
     *
     * @return Valor double con el monto.
     */
    public double getMonto() {
        return monto;
    }

    /**
     * Establece el monto de la multa.
     *
     * @param monto Valor double con el monto.
     */
    public void setMonto(double monto) {
        this.monto = monto;
    }

    /**
     * Obtiene el motivo de la sanción.
     *
     * @return Cadena con la descripción.
     */
    public String getMotivo() {
        return motivo;
    }

    /**
     * Establece el motivo de la sanción.
     *
     * @param motivo Cadena con la descripción.
     */
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    /**
     * Obtiene la fecha de generación de la multa.
     *
     * @return Objeto LocalDateTime.
     */
    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }

    /**
     * Establece la fecha de generación de la multa.
     *
     * @param fechaGeneracion Objeto LocalDateTime.
     */
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    /**
     * Obtiene la fecha de pago de la multa.
     *
     * @return Objeto LocalDateTime o null si no se ha pagado.
     */
    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    /**
     * Establece la fecha de pago de la multa.
     *
     * @param fechaPago Objeto LocalDateTime.
     */
    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    /**
     * Obtiene el estado actual de la multa.
     *
     * @return Cadena con el estado (PENDIENTE, PAGADA, etc).
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Establece el estado actual de la multa.
     *
     * @param estado Cadena con el estado.
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Obtiene el nombre completo del cliente (dato auxiliar).
     *
     * @return Cadena con el nombre.
     */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /**
     * Establece el nombre completo del cliente.
     *
     * @param nombreCliente Cadena con el nombre.
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    /**
     * Obtiene la cédula del cliente (dato auxiliar).
     *
     * @return Cadena con la cédula.
     */
    public String getCedulaCliente() {
        return cedulaCliente;
    }

    /**
     * Establece la cédula del cliente.
     *
     * @param cedulaCliente Cadena con la cédula.
     */
    public void setCedulaCliente(String cedulaCliente) {
        this.cedulaCliente = cedulaCliente;
    }
}
