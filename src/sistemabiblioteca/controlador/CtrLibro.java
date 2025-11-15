package sistemabiblioteca.controlador;

import java.util.List;
import sistemabiblioteca.dato.DaoLibro;
import sistemabiblioteca.modelo.Libro;

/**
 *
 * @author Gonzalez Astudillo Adrian Enrique
 */
public class CtrLibro {

    private final DaoLibro daoLibro;

    public CtrLibro() {
        this.daoLibro = new DaoLibro();
    }

    public String guardarLibro(String nombre, String descripcion, String autor, String editorial, String categoria, String copiasStr) {
        String msj;
        int copias;

        if (nombre == null || nombre.trim().isEmpty()) {
            msj = "ERROR --> EL NOMBRE DEL LIBRO NO PUEDE ESTAR VACIO";
            System.err.println(msj);
            return msj;
        }

        if (autor == null || autor.trim().isEmpty() || autor.trim().equalsIgnoreCase("Seleccione")) {
            msj = "ERROR --> DEBE SELECCIONAR UN AUTOR VÁLIDO";
            System.err.println(msj);
            return msj;
        }

        try {
            if (copiasStr == null || copiasStr.trim().isEmpty()) {
                copias = 0;
            } else {
                copias = Integer.parseInt(copiasStr.trim()); // CONVERTIR STRING A NUMERO
            }
        } catch (NumberFormatException e) {
            msj = "ERROR --> LA CANTIDAD DE COPIAS DEBE SER UN NUMERO VALIDO";
            System.err.println("ERROR COPIA INVALIDA --> " + e.getMessage());
            return msj;
        }

        if (copias <= 0) {
            msj = "ERROR --> DEBE INGRESAR AL MENOS UNA COPIA";
            System.err.println(msj);
            return msj;
        }

        // VALIDAR LIBRO
        if (daoLibro.libroUnico(nombre.trim(), autor.trim(), 0)) {
            msj = "ERROR --> YA EXISTE UN LIBRO CON ESE NOMBRE Y AUTOR";
            System.err.println(msj);
            return msj;
        }

        Libro libro = new Libro();
        libro.setNombre(nombre);
        libro.setDescripcion(descripcion);
        libro.setAutor(autor);
        libro.setEditorial(editorial);
        libro.setCategoria(categoria);
        libro.setCopias(copias);
        libro.setEstado(true);

        if (daoLibro.insertLibro(libro)) {
            msj = "LIBRO GUARDADO CORRECTAMENTE\n" + libro.toString();
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO GUARDAR EL LIBRO";
            System.err.println(msj);
        }

        return msj;
    }

    public String actualizarLibro(String idStr, String nombre, String descripcion, String autor, String editorial, String categoria, String copiasIngresarStr, String copiasDisponiblesStr) {
        String msj;
        int id;
        int copiasDisponibles;
        int copiasIngresar;
        int copiasTotales;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                return "ERROR --> ID DE LIBRO NO ENCONTRADO. NO SE PUEDE ACTUALIZAR.";
            }
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            return "ERROR --> ID DE LIBRO NO ES VÁLIDO.";
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            msj = "ERROR --> EL NOMBRE DEL LIBRO NO PUEDE ESTAR VACIO";
            System.err.println(msj);
            return msj;
        }

        if (autor == null || autor.trim().isEmpty() || autor.trim().equalsIgnoreCase("Seleccione")) {
            msj = "ERROR --> DEBE SELECCIONAR UN AUTOR VÁLIDO";
            System.err.println(msj);
            return msj;
        }

        try {
            if (copiasDisponiblesStr == null || copiasDisponiblesStr.trim().isEmpty()) {
                copiasDisponibles = 0;
            } else {
                copiasDisponibles = Integer.parseInt(copiasDisponiblesStr.trim());
            }

            if (copiasIngresarStr == null || copiasIngresarStr.trim().isEmpty()) {
                copiasIngresar = 0;
            } else {
                copiasIngresar = Integer.parseInt(copiasIngresarStr.trim());
            }

            copiasTotales = copiasDisponibles + copiasIngresar;
        } catch (NumberFormatException e) {
            msj = "ERROR --> LA CANTIDAD DE COPIAS DEBE SER UN NUMERO VALIDO";
            System.err.println("ERROR COPIA INVALIDA --> " + e.getMessage());
            return msj;
        }

        if (copiasTotales < 0) {
            msj = "ERROR --> EL TOTAL DE COPIAS NO PUEDE SER MENOR A CERO";
            System.err.println(msj);
            return msj;
        }

        if (daoLibro.libroUnico(nombre.trim(), autor.trim(), id)) {
            msj = "ERROR --> YA EXISTE UN LIBRO CON ESE NOMBRE Y AUTOR";
            System.err.println(msj);
            return msj;
        }

        Libro libro = new Libro();
        libro.setId(id);
        libro.setNombre(nombre);
        libro.setDescripcion(descripcion);
        libro.setAutor(autor);
        libro.setEditorial(editorial);
        libro.setCategoria(categoria);
        libro.setCopias(copiasTotales);
        libro.setEstado(true);

        if (daoLibro.updateLibro(libro)) {
            msj = "LIBRO ACTUALIZADO CORRECTAMENTE\n" + libro.toString();
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO ACTUALIZAR EL LIBRO";
            System.err.println(msj);
        }

        return msj;
    }

    public Object[][] listaLibros(boolean estado) {
        List<Libro> libros = daoLibro.selectLibros(estado);

        if (libros == null || libros.isEmpty()) {
            return new Object[0][7];
        }

        // TRANSFORMAR LISTA<MODELO> a OBJECT[][]
        Object[][] datos = new Object[libros.size()][7];
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = libros.get(i);
            datos[i][0] = libro.getId();
            datos[i][1] = libro.getNombre();
            datos[i][2] = libro.getDescripcion();
            datos[i][3] = libro.getAutor();
            datos[i][4] = libro.getEditorial();
            datos[i][5] = libro.getCategoria();
            datos[i][6] = libro.getCopias();
        }

        return datos;
    }

    public List<String> listaAutores() {
        return daoLibro.selectDistinct("autor");
    }

    public List<String> listaCategorias() {
        return daoLibro.selectDistinct("categoria");
    }

    public List<String> listaEditoriales() {
        return daoLibro.selectDistinct("editorial");
    }

    public String actualizarEstadoLibro(String idStr, boolean estado) {
        String msj;
        int id;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                return "ERROR --> DEBE SELECCIONAR UN LIBRO DE LA TABLA.";
            }
            
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            return "ERROR --> ID DE LIBRO NO ES VALIDO.";
        }

        if (daoLibro.updateEstadoLibro(id, estado)) {
            if (estado) {
                msj = "LIBRO RESTAURADO";
            } else {
                msj = "LIBRO DADO DE BAJA";
            }
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO ACTUALIZAR EL ESTADO DEL LIBRO";
            System.err.println(msj);
        }
        
        return msj;
    }

}
