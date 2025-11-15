package sistemabiblioteca.modelo;

/**
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class DetallePrestamo {
    private int idDetallePrestamo;
    private int idLibro;
    private int cantidad;
    
    private String nombreLibro;

    public DetallePrestamo() {
    }

    public DetallePrestamo(int idLibro, int cantidad, String nombreLibro) {
        this.idLibro = idLibro;
        this.cantidad = cantidad;
        this.nombreLibro = nombreLibro;
    }
    
    

    public DetallePrestamo(int idDetallePrestamo, int idLibro, int cantidad, String nombreLibro) {
        this.idDetallePrestamo = idDetallePrestamo;
        this.idLibro = idLibro;
        this.cantidad = cantidad;
        this.nombreLibro = nombreLibro;
    }

    public int getIdDetallePrestamo() {
        return idDetallePrestamo;
    }

    public void setIdDetallePrestamo(int idDetallePrestamo) {
        this.idDetallePrestamo = idDetallePrestamo;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getNombreLibro() {
        return nombreLibro;
    }

    public void setNombreLibro(String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }

    
    
    
}
