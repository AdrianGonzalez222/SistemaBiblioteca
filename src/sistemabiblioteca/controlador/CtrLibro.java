package sistemabiblioteca.controlador;

import java.util.ArrayList;
import java.util.List;
import sistemabiblioteca.dato.DaoLibro;
import sistemabiblioteca.modelo.Libro;

/**
 *
 * @author Gonzalez Astudillo Adrian Enrique
 */
public class CtrLibro {

    private final DaoLibro daoLibro;

    /**
     * Constructor que crea el DaoLibro.
     */
    public CtrLibro() {
        this.daoLibro = new DaoLibro();
    }

    /**
     * Constructor para pruebas con JUnit.
     *
     * @param daoLibro variable para test
     */
    public CtrLibro(DaoLibro daoLibro) {
        this.daoLibro = daoLibro;
    }

    /**
     * METODO PARA GUARDAR UN NUEVO LIBRO.
     *
     * @param nombre Nombre del Libro
     * @param descripcion Detalles adicionales del Libro
     * @param autor Autor al que pertenece el Libro
     * @param editorial Editorial al que pertenece el Libro
     * @param categoria Categoria al que pertenece el Libro
     * @param copiasStr Copias existententes del Libro
     * @return Mensaje de guardado exitoso o error
     */
    public String guardarLibro(String nombre, String descripcion, String autor, String editorial, String categoria, String copiasStr) {
        String msj;
        int copias;

        if (nombre == null || nombre.trim().isEmpty()) {
            msj = "ERROR --> EL NOMBRE DEL LIBRO NO PUEDE ESTAR VACIO";
            System.err.println(msj);
            return msj;
        }

        if (autor == null || autor.trim().isEmpty() || "Seleccione".equalsIgnoreCase(autor.trim())) {
            msj = "ERROR --> DEBE SELECCIONAR UN AUTOR VALIDO";
            System.err.println(msj);
            return msj;
        }

        if (editorial == null || editorial.trim().isEmpty() || "Seleccione".equalsIgnoreCase(editorial.trim())) {
            msj = "ERROR --> DEBE SELECCIONAR UNA EDITORIAL VALIDA";
            System.err.println(msj);
            return msj;
        }
        
        if (categoria == null || categoria.trim().isEmpty() || "Seleccione".equalsIgnoreCase(categoria.trim())) {
            msj = "ERROR --> DEBE SELECCIONAR UNA CATEGORIA VALIDA";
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

    /**
     * METODO PARA ACTUALIZAR DATOS DE UN LIBRO EXISTENTE.
     *
     * @param idStr Id del libro a actualizar
     * @param nombre Nombre del Libro
     * @param descripcion Detalles adicionales del Libro
     * @param autor Autor al que pertenece el Libro
     * @param editorial Editorial al que pertenece el Libro
     * @param categoria Categoria al que pertenece el Libro
     * @param copiasIngresarStr Copias que se adicionan al inventario del Libro
     * @param copiasDisponiblesStr Copias actuales que contiene el Libro
     * @return Mensaje de actualizacion exitosa o error
     */
    public String actualizarLibro(String idStr, String nombre, String descripcion, String autor, String editorial, String categoria, String copiasIngresarStr, String copiasDisponiblesStr) {
        String msj;
        int id;
        int copiasDisponibles;
        int copiasIngresar;
        int copiasTotales;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                return "ERROR --> ID DE LIBRO NO ENCONTRADO.";
            }
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            msj = "ERROR --> ID DE LIBRO NO VALIDO.";
            System.err.println(msj);
            return msj;
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            msj = "ERROR --> EL NOMBRE DEL LIBRO NO PUEDE ESTAR VACIO";
            System.err.println(msj);
            return msj;
        }

        if (autor == null || autor.trim().isEmpty() || "Seleccione".equalsIgnoreCase(autor.trim())) {
            msj = "ERROR --> DEBE SELECCIONAR UN AUTOR VALIDO";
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

    /**
     * METODO PARA LISTAR LIBROS EXISTENTES
     *
     * @param estado Indica si la lista es de activos o inactivos
     * @return Lista donde cada elemento es un arreglo con datos de Libro
     */
    public List<Object[]> listaLibros(boolean estado) {
        List<Libro> libros = daoLibro.selectLibros(estado);
        List<Object[]> listaFilas = new ArrayList<>();

        if (libros != null && !libros.isEmpty()) {
            for (Libro libro : libros) {
                Object[] fila = new Object[]{
                    libro.getId(),
                    libro.getNombre(),
                    libro.getDescripcion(),
                    libro.getAutor(),
                    libro.getEditorial(),
                    libro.getCategoria(),
                    libro.getCopias()
                };

                listaFilas.add(fila);
            }
        }

        return listaFilas;
    }

    /**
     * METODO PARA CONSULTAR AUTORES REGISTRADOS
     *
     * @return Lista de autores disponibles
     */
    public List<String> listaAutores() {
        return daoLibro.selectDistinct("autor");
    }

    /**
     * METODO PARA CONSULTAR CATEGORIAS REGISTRADAS
     *
     * @return Lista de categorias disponibles
     */
    public List<String> listaCategorias() {
        return daoLibro.selectDistinct("categoria");
    }

    /**
     * METODO PARA CONSULTAR EDITORIALES REGISTRADAS
     *
     * @return Lista de editoriales disponibles
     */
    public List<String> listaEditoriales() {
        return daoLibro.selectDistinct("editorial");
    }

    /**
     * METODO PARA ACTUALIZAR ESTADO DE UN LIBRO
     *
     * @param idStr ID del libro como cadena
     * @param estado Valor de activo o inactivo segun sea el caso
     * @return Mensaje de actualizacion exitosa o error
     */
    public String actualizarEstadoLibro(String idStr, boolean estado) {
        String msj;
        int id;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                msj = "ERROR --> DEBE SELECCIONAR UN LIBRO DE LA TABLA.";
                System.err.println(msj);
                return msj;
            }

            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            msj = "ERROR --> ID DE LIBRO NO ES VALIDO: " + e;
            System.err.println(msj);
            return msj;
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
