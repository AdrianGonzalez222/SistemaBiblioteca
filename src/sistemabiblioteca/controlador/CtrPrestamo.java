package sistemabiblioteca.controlador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import sistemabiblioteca.dato.DaoPrestamo;
import sistemabiblioteca.modelo.DetallePrestamo;
import sistemabiblioteca.modelo.Prestamo;

/**
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class CtrPrestamo {
    private final DaoPrestamo daoPrestamo;
    
    public CtrPrestamo(){
        this.daoPrestamo = new DaoPrestamo();
    }
    
    public String registrarPrestamo(Object clienteSeleccionado, LocalDate fechaVencimiento, DefaultTableModel dtmDetalles){
        String msj;
        int idCliente;
        
        //Validacion de Cliente
        if( clienteSeleccionado == null || clienteSeleccionado.toString().equalsIgnoreCase("Seleccione")){
            msj = "ERROR --> DEBE SELECCIONAR UN CLIENTE";
            System.err.println(msj);
            return msj;
        }
        
        try{
            String[] parts = clienteSeleccionado.toString().split(" - ");
            idCliente = Integer.parseInt(parts[0]);
        } catch (Exception e){
            msj = "ERROR --> CLIENTE SELECCIONADO NO VÁLIDO";
            System.err.println(msj);
            return msj;
        }
        
        // Validacion de Fecha
        if(fechaVencimiento == null){
            msj = "ERROR --> DEBE SELECCIONAR UNA FECHA DE VENCIMIENTO";
            System.err.println(msj);
            return msj;
        }
        if(!fechaVencimiento.isAfter(LocalDate.now())) {
            msj = "ERROR --> FECHA VENCIMIENTO NO PUEDE SER IGUAL O ANTERIOR A LA FECHA ACTUAL";
            System.err.println(msj);
            return msj;
        }
        
        //Validacion de Libros
        if (dtmDetalles.getRowCount() == 0) {
            msj = "ERROR --> DEBE AGREGAR AL MENOS UN LIBRO AL PRÉSTAMO";
            System.err.println(msj);
            return msj;
        }
        
        Prestamo prestamo = new Prestamo();
        prestamo.setIdCliente(idCliente);
        prestamo.setFechaVencimiento(fechaVencimiento);
        prestamo.setEstado("PENDIENTE");
        prestamo.setHayMulta(false);
        
        List<DetallePrestamo> detalles = new ArrayList<>();
        for(int i = 0; i <dtmDetalles.getRowCount(); i++ ){
            int idLibro = (Integer) dtmDetalles.getValueAt(i, 0);
            String nombreLibro = (String) dtmDetalles.getValueAt(i, 1);
            int cantidad = (int) dtmDetalles.getValueAt(i, 2);
            detalles.add(new DetallePrestamo(idLibro,cantidad,nombreLibro));
        }
        prestamo.setDetalles(detalles);
        
        if(daoPrestamo.insertPrestamo(prestamo)){
            msj = "PRÉSTAMO REGISTRADO EXITOSAMENTE";
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO REGISTRAR EN BASE DE DATOS";
            System.err.println(msj);
        }
        
        return msj;
    }

    public String finalizarPrestamo(String idPrestamo, boolean hayMulta){
        String msj;
        int id;
        
        try{
            if(idPrestamo == null || idPrestamo.trim().isEmpty()){
                return "ERROR --> DEBE SELECCIONAR UN PRÉSTAMO DE LA TABLA.";
            }
            id = Integer.parseInt(idPrestamo.trim());
        }catch (NumberFormatException e){
            return "ERROR --> ID DE PRÉSTAMO NO ES VÁLIDO.";
        }
        
        if(hayMulta == false) {
            hayMulta = false;
        }
        
        if (daoPrestamo.updateFinalizarPrestamo(id, hayMulta)) {
            msj = "PRESTAMO FINALIZADO EXITOSAMENTE";
            System.out.println(msj);
        } else {
            msj = "ERROR --> NO SE PUDO FINALIZAR EL PRÉSTAMO";
            System.err.println(msj);
        }
        
        return msj;
    }
    
    
    public DefaultComboBoxModel<String> comboClientes() {
        List<Object[]> clientes = daoPrestamo.selectClientesActivos();
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        
        modelo.addElement("Seleccione"); // Valor por defecto
        
        if (clientes != null) {
            for (Object[] cliente : clientes) {
                // Formato: "ID - CEDULA - NOMBRES"
                modelo.addElement(cliente[0].toString() + " - " + cliente[1].toString() + " - " + cliente[2].toString());
            }
        }
        return modelo;
    }

    public Object[][] listaLibrosDisponibles() {
        List<Object[]> libros = daoPrestamo.selectLibrosDisponibles();

        if (libros == null || libros.isEmpty()) {
            return new Object[0][0];
        }

        Object[][] datos = new Object[libros.size()][6];
        for (int i = 0; i < libros.size(); i++) {
            datos[i] = libros.get(i);
        }
        return datos;
    }
    
    public Object[][] listaPrestamos(String estado) {
        List<Object[]> prestamos = daoPrestamo.selectPrestamos(estado);

        if (prestamos == null || prestamos.isEmpty()) {
            return new Object[0][7];
        }

        Object[][] datos = new Object[prestamos.size()][7];
        for (int i = 0; i < prestamos.size(); i++) {
            datos[i] = prestamos.get(i);
        }
        return datos;
    }
    
    public Object[][] listaDetallesPrestamo(long idPrestamo) {
        List<Object[]> lista = daoPrestamo.selectDetallesPrestamo(idPrestamo);
        if (lista == null || lista.isEmpty()) {
            return new Object[0][0];
        }
        Object[][] datos = new Object[lista.size()][3];
        for (int i=0; i<lista.size(); i++) { 
            datos[i] = lista.get(i);
        }
        return datos;
    }
}