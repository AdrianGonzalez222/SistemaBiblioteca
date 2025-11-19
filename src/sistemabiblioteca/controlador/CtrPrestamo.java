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
        // 1. Validar Cliente
        if(clienteSeleccionado == null || clienteSeleccionado.toString().equalsIgnoreCase("Seleccione") || clienteSeleccionado.toString().trim().isEmpty()){
            return "ERROR --> DEBE SELECCIONAR UN CLIENTE";
        }
        
        long idCliente;
        try{
            // Parseamos el ID del cliente de la cadena "ID - CEDULA - NOMBRE"
            String[] parts = clienteSeleccionado.toString().split(" - ");
            idCliente = Long.parseLong(parts[0]);
        } catch (Exception e){
            return "ERROR --> CLIENTE SELECCIONADO NO VÁLIDO";
        }
        
        // 2. Validar Fecha
        if(fechaVencimiento == null) {
             return "ERROR --> DEBE SELECCIONAR UNA FECHA DE VENCIMIENTO";
        }
        if(!fechaVencimiento.isAfter(LocalDate.now())) {
            return "ERROR --> LA FECHA DE VENCIMIENTO DEBE SER MAYOR A LA FECHA ACTUAL";
        }
        
        // 3. Validar Carrito
        if (dtmDetalles.getRowCount() == 0) {
            return "ERROR --> DEBE AGREGAR AL MENOS UN LIBRO AL PRÉSTAMO";
        }
        
        // 4. Crear Objeto Prestamo
        Prestamo prestamo = new Prestamo();
        prestamo.setIdCliente((int)idCliente); // Casteo seguro a int si tu modelo usa int
        prestamo.setFechaVencimiento(fechaVencimiento);
        prestamo.setEstado("PENDIENTE");
        prestamo.setHayMulta(false);
        
        // 5. Procesar Detalles (AQUÍ ESTABA EL ERROR)
        List<DetallePrestamo> detalles = new ArrayList<>();
        
        for(int i = 0; i < dtmDetalles.getRowCount(); i++ ){
            try {
                // FORMA SEGURA: Obtener como String y luego parsear
                // Esto evita el ClassCastException Long -> Integer
                String idStr = dtmDetalles.getValueAt(i, 0).toString();
                String nomStr = dtmDetalles.getValueAt(i, 1).toString();
                String cantStr = dtmDetalles.getValueAt(i, 5).toString(); // Columna 5 es Cantidad
                
                int idLibro = (int) Long.parseLong(idStr); // Parseamos a Long y casteamos a int
                int cantidad = Integer.parseInt(cantStr);
                
                detalles.add(new DetallePrestamo(idLibro, cantidad, nomStr));
                
            } catch (Exception e) {
                System.err.println("ERROR AL LEER DETALLE DE TABLA: " + e.getMessage());
                return "ERROR INTERNO AL PROCESAR LIBROS (FILA " + (i+1) + ")";
            }
        }
        prestamo.setDetalles(detalles);
        
        // 6. Guardar en BD
        if(daoPrestamo.insertPrestamo(prestamo)){
            return "PRÉSTAMO REGISTRADO EXITOSAMENTE";
        } else {
            return "ERROR --> NO SE PUDO REGISTRAR EL PRÉSTAMO EN LA BASE DE DATOS";
        }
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