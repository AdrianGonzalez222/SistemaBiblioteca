/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package sistemabiblioteca.controlador;

import java.time.LocalDate;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
// Importaciones de JUnit 4
import org.junit.Test;
import static org.junit.Assert.*;
import sistemabiblioteca.controlador.CtrPrestamo;

/**
 *
 * @author Andre
 */
public class CtrPrestamoTest {
    
    private final CtrPrestamo instance = new CtrPrestamo();
    
    public CtrPrestamoTest() {
    }

    @Test
    public void testRegistrarPrestamoCorrecto() {
        System.out.println("Test: Registrar Prestamo - Correcto");

        Object clienteSeleccionado = "5 - 0991234565 - Luis Alberto";
        LocalDate fechaVencimiento = LocalDate.now().plusDays(5);

        DefaultTableModel tablaLibro = new DefaultTableModel();
        tablaLibro.addColumn("ID"); 
        tablaLibro.addColumn("LIBRO");
        tablaLibro.addColumn("AUTOR");
        tablaLibro.addColumn("EDITORIAL");
        tablaLibro.addColumn("CATEGORIA");
        tablaLibro.addColumn("CANTIDAD");
        tablaLibro.addRow(new Object[]
        {"10", "Libro Test", "Autor X", "Ed", "Cat", "1"});

        String result = instance.registrarPrestamo(clienteSeleccionado, fechaVencimiento, tablaLibro);
        assertEquals("PRÉSTAMO REGISTRADO EXITOSAMENTE", result);
    }

    @Test
    public void testRegistrarPrestamoError_FechaPasada() {
        System.out.println("Test: Registrar Prestamo - Error");

        Object clienteSeleccionado = "5 - 0991234565 - Luis Alberto";
        LocalDate fechaVencimiento = LocalDate.now().minusDays(5);

        DefaultTableModel tablaLibro = new DefaultTableModel();
        tablaLibro.addColumn("ID"); 
        tablaLibro.addColumn("LIBRO");
        tablaLibro.addColumn("AUTOR");
        tablaLibro.addColumn("EDITORIAL");
        tablaLibro.addColumn("CATEGORIA");
        tablaLibro.addColumn("CANTIDAD");
        tablaLibro.addRow(new Object[]
        {"10", "Libro Test", "Autor X", "Ed", "Cat", "1"});

        String result = instance.registrarPrestamo(clienteSeleccionado, fechaVencimiento, tablaLibro);
        assertEquals("ERROR --> LA FECHA DE VENCIMIENTO DEBE SER MAYOR A LA FECHA ACTUAL", result);
    }
    
    @Test
    public void testFinalizarPrestamoCorrecto() {
        System.out.println("Test: FinalizarPrestamo - Correcto");
        String idPrestamo = "5";
        boolean hayMulta = false;
        
        String expResult = "PRESTAMO FINALIZADO EXITOSAMENTE";
        
        String result = instance.finalizarPrestamo(idPrestamo, hayMulta);
        assertEquals(expResult, result);
     
    }

    @Test
    public void testFinalizarPrestamo_Error_IdInvalido() {
        System.out.println("Test: Finalizar Prestamo - Error ID Invalido");

        String idInvalido = "abc"; // Esto no es un número
        boolean multa = false;
        
        String expResult = "ERROR --> ID DE PRÉSTAMO NO ES VÁLIDO.";
        String result = instance.finalizarPrestamo(idInvalido, multa);
        assertEquals(expResult, result);
    }
    
}
