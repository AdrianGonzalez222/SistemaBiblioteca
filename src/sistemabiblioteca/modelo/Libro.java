package sistemabiblioteca.modelo;

/**
 *
 * @author Gonzalez Astudillo Adrian Enrique
 */
public class Libro {

    private int id;
    private String nombre;
    private String descripcion;
    private String autor;
    private String editorial;
    private String categoria;
    private int copias;
    private boolean estado;

    public Libro() {
    }

    public Libro(int id, String nombre, String descripcion, String autor, String editorial, String categoria, int copias, boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.autor = autor;
        this.editorial = editorial;
        this.categoria = categoria;
        this.copias = copias;
        this.estado = estado;
    }
    
    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getCopias() {
        return copias;
    }

    public void setCopias(int copias) {
        this.copias = copias;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "===== Libro =====\n"
                + "nombre --> " + nombre + "\n"
                + "autor --> " + autor + "\n"
                + "editorial --> " + editorial + "\n"
                + "categoria --> " + categoria + "\n"
                + "copias --> " + copias + "\n"
                + "estado --> " + estado + "\n"
                + "====================";
    }

}
