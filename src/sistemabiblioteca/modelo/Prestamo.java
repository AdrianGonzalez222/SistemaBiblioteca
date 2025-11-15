/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca.modelo;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class Prestamo {
    private int idPrestamo;
    private int idCliente;
    private LocalDate fechaPrestamo;
    private LocalDate fechaVencimiento;
    private LocalDate fechaDevolucion;
    private String estado; //PENDIENTE, DEVUELTO
    private boolean hayMulta;
    
    private List<DetallePrestamo> detalles; // Representa la lista de libros a prestar 
    
    public Prestamo(){}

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
