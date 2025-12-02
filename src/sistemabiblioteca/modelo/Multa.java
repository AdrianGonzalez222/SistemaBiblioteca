package sistemabiblioteca.modelo;

import java.time.LocalDateTime;

/**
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
    private String nombreCliente;
    private String cedulaCliente;

    public Multa() {
    }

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

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public LocalDateTime getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCedulaCliente() {
        return cedulaCliente;
    }

    public void setCedulaCliente(String cedulaCliente) {
        this.cedulaCliente = cedulaCliente;
    }
}
