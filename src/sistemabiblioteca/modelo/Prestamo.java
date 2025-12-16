package sistemabiblioteca.modelo;

import java.time.LocalDate;
import java.util.List;

/**
 * Clase Modelo que representa la entidad "Préstamo" en el sistema.
 * Contiene la información general de la transacción, como el cliente,
 * las fechas relevantes y el estado actual.
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class Prestamo {

    private int idPrestamo;
    private int idCliente;
    private LocalDate fechaPrestamo;    // Fecha de creación (automática en BD)
    private LocalDate fechaVencimiento; // Fecha límite para devolver
    private LocalDate fechaDevolucion;  // Fecha real de devolución
    private String estado;              // Ej: "PENDIENTE", "DEVUELTO"
    private boolean hayMulta;           // Indica si se generó multa al cerrar

    /** Lista de libros asociados a este préstamo (Detalle). */
    private List<DetallePrestamo> detalles;
    
    /** Constructor vacío por defecto. */
    public Prestamo() {
    }

    /**
     * Constructor con todos los atributos para instanciación completa.
     * @param idPrestamo ID único del préstamo.
     * @param idCliente ID del cliente que realiza el préstamo.
     * @param fechaPrestamo Fecha de registro.
     * @param fechaVencimiento Fecha tope de devolución.
     * @param fechaDevolucion Fecha en que se devolvieron los libros.
     * @param estado Estado actual del préstamo.
     * @param hayMulta Indicador de penalización.
     * @param detalles Lista de libros incluidos.
     */
    public Prestamo(int idPrestamo, int idCliente, LocalDate fechaPrestamo, LocalDate fechaVencimiento, LocalDate fechaDevolucion, String estado, boolean hayMulta, List<DetallePrestamo> detalles) {
        this.idPrestamo = idPrestamo;
        this.idCliente = idCliente;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaVencimiento = fechaVencimiento;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
        this.hayMulta = hayMulta;
        this.detalles = detalles;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate feachaVencimiento) {
        this.fechaVencimiento = feachaVencimiento;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean getHayMulta() {
        return hayMulta;
    }

    public void setHayMulta(boolean hayMulta) {
        this.hayMulta = hayMulta;
    }

    public List<DetallePrestamo> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePrestamo> detalles) {
        this.detalles = detalles;
    }

}
