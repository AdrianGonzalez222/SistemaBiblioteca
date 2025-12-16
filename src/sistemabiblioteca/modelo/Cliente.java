package sistemabiblioteca.modelo;

import java.time.LocalDate;

/**
 * Clase Modelo que representa la entidad "Cliente" en el sistema.
 * <p>
 * Contiene la información personal del usuario que solicita préstamos,
 * incluyendo sus datos de contacto y su estado (Activo/Inactivo).
 * </p>
 *
 * @author Ortuño Sanchez Juliet Diocelin
 */
public class Cliente {

    private int id;
    private String nombres;
    private String apellidos;
    private String cedula;
    private String correo;
    private String telefono;
    private String direccion;
    private LocalDate fecha_registro;
    private Boolean estado;

    /**
     * Constructor vacío por defecto.
     */
    public Cliente() {
    }

    /**
     * Constructor con todos los campos para instanciación completa.
     * @param id Identificador único del cliente (Primary Key).
     * @param nombres Nombres completos.
     * @param apellidos Apellidos completos.
     * @param cedula Número de cédula o identificación.
     * @param correo Dirección de correo electrónico.
     * @param telefono Número de contacto.
     * @param direccion Domicilio del cliente.
     * @param fecha_registro Fecha en la que se dio de alta al cliente.
     * @param estado Estado lógico del cliente en el sistema.
     */
    public Cliente(int id, String nombres, String apellidos, String cedula, String correo, String telefono, String direccion, LocalDate fecha_registro, Boolean estado) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.fecha_registro = fecha_registro;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(LocalDate fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Cliente\n"
                + "nombres --> " + nombres + "\n"
                + "apellidos --> " + apellidos + "\n"
                + "cedula --> " + cedula + "\n"
                + "correo --> " + correo + "\n"
                + "telefono --> " + telefono + "\n"
                + "direccion --> " + direccion + "\n"
                + "fecha_registro --> " + fecha_registro + "\n"
                + "estado --> " + estado + "\n";
    }

}
