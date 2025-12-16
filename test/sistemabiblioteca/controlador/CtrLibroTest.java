package sistemabiblioteca.controlador;

import java.util.List;
import org.junit.BeforeClass;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
import org.junit.Test;
import sistemabiblioteca.dato.DaoLibro;
import sistemabiblioteca.modelo.Libro;

/**
 *
 * @author Gonzalez Astudillo Adrian Enrique
 */
public class CtrLibroTest {

    public CtrLibroTest() {
    }

    @BeforeClass
    public static void setUpClass() {
    }

    @AfterClass
    public static void tearDownClass() {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    @Test
    public void testGuardarLibroExitoso() {
        DaoLibro daoFalso = new DaoLibro() {
            @Override
            public boolean libroUnico(String nombre, String autor, int idLibro) {
                return false;
            }

            @Override
            public boolean insertLibro(Libro libro) {
                return true;
            }
        };

        CtrLibro ctr = new CtrLibro(daoFalso);
        String resultado = ctr.guardarLibro("Cien Años", "Novela", "Gabo", "Edit", "Cat", "10");
        assertTrue(resultado.contains("LIBRO GUARDADO CORRECTAMENTE"));
    }

    @Test
    public void testActualizarLibroIdInvalido() {
        CtrLibro ctr = new CtrLibro(new DaoLibro());
        String resultado = ctr.actualizarLibro("texto_basura", "Nombre", "Desc", "Autor", "Edit", "Cat", "0", "0");
        System.out.println(">> Mensaje de error recibido: " + resultado);
        assertEquals("ERROR --> ID DE LIBRO NO VALIDO.", resultado);
        System.out.println(">> ESTADO DEL TEST: ¡APROBADO!\n");
    }

    /**
     * Test of guardarLibro method, of class CtrLibro.
     */
    @Test
    public void testGuardarLibro() {
        System.out.println("guardarLibro");
        String nombre = "";
        String descripcion = "";
        String autor = "";
        String editorial = "";
        String categoria = "";
        String copiasStr = "";
        CtrLibro instance = new CtrLibro();
        String expResult = "";
        String result = instance.guardarLibro(nombre, descripcion, autor, editorial, categoria, copiasStr);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of actualizarLibro method, of class CtrLibro.
     */
    @Test
    public void testActualizarLibro() {
        System.out.println("actualizarLibro");
        String idStr = "";
        String nombre = "";
        String descripcion = "";
        String autor = "";
        String editorial = "";
        String categoria = "";
        String copiasIngresarStr = "";
        String copiasDisponiblesStr = "";
        CtrLibro instance = new CtrLibro();
        String expResult = "";
        String result = instance.actualizarLibro(idStr, nombre, descripcion, autor, editorial, categoria, copiasIngresarStr, copiasDisponiblesStr);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listaLibros method, of class CtrLibro.
     */
    @Test
    public void testListaLibros() {
        System.out.println("listaLibros");
        boolean estado = false;
        CtrLibro instance = new CtrLibro();
        List expResult = List.of();
        List result = instance.listaLibros(estado);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of listaAutores method, of class CtrLibro.
     */
    @Test
    public void testListaAutores() {
        System.out.println("listaAutores");
        CtrLibro instance = new CtrLibro();
        List<String> expResult = null;
        List<String> result = instance.listaAutores();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listaCategorias method, of class CtrLibro.
     */
    @Test
    public void testListaCategorias() {
        System.out.println("listaCategorias");
        CtrLibro instance = new CtrLibro();
        List<String> expResult = null;
        List<String> result = instance.listaCategorias();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listaEditoriales method, of class CtrLibro.
     */
    @Test
    public void testListaEditoriales() {
        System.out.println("listaEditoriales");
        CtrLibro instance = new CtrLibro();
        List<String> expResult = null;
        List<String> result = instance.listaEditoriales();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of actualizarEstadoLibro method, of class CtrLibro.
     */
    @Test
    public void testActualizarEstadoLibro() {
        System.out.println("actualizarEstadoLibro");
        String idStr = "";
        boolean estado = false;
        CtrLibro instance = new CtrLibro();
        String expResult = "";
        String result = instance.actualizarEstadoLibro(idStr, estado);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

}
