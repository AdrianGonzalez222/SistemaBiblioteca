/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca.controlador;

import java.util.List;
import sistemabiblioteca.dato.DaoCliente;
import sistemabiblioteca.modelo.Cliente;

/**
 *
 * @author Usuario
 */
public class CtrCliente {
    private final DaoCliente daoCliente;

    public CtrCliente() {
        this.daoCliente = new DaoCliente();
    }

    public String guardarCliente(String nombres, String apellidos, String cedula, String correo, String telefono, String direccion) {
        String msj;

        if (nombres == null || nombres.trim().isEmpty()) {
            msj = "ERROR --> El nombre no puede estar vacío.";
            System.err.println(msj);
            return msj;
        }

        if (apellidos == null || apellidos.trim().isEmpty()) {
            msj = "ERROR --> El apellido no puede estar vacío.";
            System.err.println(msj);
            return msj;
        }

        if (cedula == null || cedula.trim().isEmpty()) {
            msj = "ERROR --> La cédula no puede estar vacía.";
            System.err.println(msj);
            return msj;
        }

        if (daoCliente.existeCedula(cedula.trim(), 0)) {
            msj = "ERROR --> Ya existe un cliente registrado con esa cédula.";
            System.err.println(msj);
            return msj;
        }

        Cliente cliente = new Cliente();
        cliente.setNombres(nombres.trim());
        cliente.setApellidos(apellidos.trim());
        cliente.setCedula(cedula.trim());
        cliente.setCorreo(correo != null ? correo.trim() : "");
        cliente.setTelefono(telefono != null ? telefono.trim() : "");
        cliente.setDireccion(direccion != null ? direccion.trim() : "");
        cliente.setEstado(true);

        if(daoCliente.agregarCliente(cliente)){
            msj = "Cliente Guardado\n" + cliente.getCedula()+cliente.getApellidos();
            System.out.println(msj);
        }else{
            msj = "ERROR AL GUARDAR\n";
            System.err.println(msj);
        }
        return msj;
    }

    public String actualizarCliente(String idStr, String nombres, String apellidos, String cedula, String correo, String telefono, String direccion) {
        String msj;
        int id;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                return "ERROR --> ID de cliente no encontrado. No se puede actualizar.";
            }
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            return "ERROR --> ID de cliente no es válido.";
        }

        if (nombres == null || nombres.trim().isEmpty() || apellidos == null || apellidos.trim().isEmpty()) {
            return "ERROR --> Nombre y Apellido no pueden estar vacíos.";
        }

        if (cedula == null || cedula.trim().isEmpty()) {
            return "ERROR --> La cédula no puede estar vacía.";
        }

        if (daoCliente.existeCedula(cedula.trim(), id)) {
            msj = "ERROR --> Ya existe un cliente registrado con esa cédula.";
            System.err.println(msj);
            return msj;
        }

        Cliente cliente = new Cliente();
        cliente.setId(id);
        cliente.setNombres(nombres.trim());
        cliente.setApellidos(apellidos.trim());
        cliente.setCedula(cedula.trim());
        cliente.setCorreo(correo != null ? correo.trim() : "");
        cliente.setTelefono(telefono != null ? telefono.trim() : "");
        cliente.setDireccion(direccion != null ? direccion.trim() : "");

        if (daoCliente.actualizarCliente(cliente)) {
            msj = "✅ CLIENTE ACTUALIZADO CORRECTAMENTE\n" + cliente.toString();
            System.out.println(msj);
        } else {
            msj = "❌ ERROR --> No se pudo actualizar el cliente.";
            System.err.println(msj);
        }

        return msj;
    }

    public Object[][] listaClientes(boolean estado) {
        List<Cliente> clientes = daoCliente.listarClientes(estado);

        if (clientes == null || clientes.isEmpty()) {
            return new Object[0][7];
        }

        Object[][] datos = new Object[clientes.size()][7];
        for (int i = 0; i < clientes.size(); i++) {
            Cliente cliente = clientes.get(i);

            datos[i][0] = cliente.getId();
            datos[i][1] = cliente.getCedula();
            datos[i][2] = cliente.getNombres();
            datos[i][3] = cliente.getApellidos();
            datos[i][4] = cliente.getCorreo();
            datos[i][5] = cliente.getTelefono();
            datos[i][6] = cliente.getDireccion();
        }

        return datos;
    }

     public Object[][] listaClientesInactivos() {
        List<Cliente> clientes = daoCliente.listarClienteInactivos();

        if (clientes == null || clientes.isEmpty()) {
            return new Object[0][7];
        }

        Object[][] datos = new Object[clientes.size()][7];
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            datos[i][0] = c.getId();
            datos[i][1] = c.getCedula();
            datos[i][2] = c.getNombres();
            datos[i][3] = c.getApellidos();
            datos[i][4] = c.getCorreo();
            datos[i][5] = c.getTelefono();
            datos[i][6] = c.getDireccion();
        }

        return datos;
    }

    public String restaurarCliente(String idStr) {
        try {
            int id = Integer.parseInt(idStr);

            boolean actualizado = daoCliente.actualizarEstadoCliente(id, true);

            if (actualizado) {
                return "Cliente restaurado correctamente.";
            } else {
                return "ERROR: No se pudo restaurar el cliente.";
            }

        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    public String actualizarEstadoCliente(String idStr, boolean estado) {
        String msj;
        int id;

        try {
            if (idStr == null || idStr.trim().isEmpty()) {
                return "ERROR --> Debe seleccionar un cliente de la tabla.";
            }
            id = Integer.parseInt(idStr.trim());
        } catch (NumberFormatException e) {
            return "ERROR --> ID de cliente no es válido.";
        }

        // Llamamos al método del DAO
        if (daoCliente.eliminarCliente(id, estado)) {
            if (estado) {
                msj = "✅ CLIENTE RESTAURADO";
            } else {
                msj = "✅ CLIENTE DADO DE BAJA";
            }
            System.out.println(msj);
        } else {
            msj = "❌ ERROR --> No se pudo actualizar el estado del cliente.";
            System.err.println(msj);
        }

        return msj;
    }

    public Object[][] buscarClientesPorCedula(String texto) {
        List<Cliente> clientes = daoCliente.buscarPorCedula(texto);
        return convertirListaATabla(clientes);
    }

    public Object[][] buscarClientesPorNombres(String texto) {
        List<Cliente> clientes = daoCliente.buscarPorNombres(texto);
        return convertirListaATabla(clientes);
    }

// Método reutilizable para convertir List<Cliente> a Object[][]
    private Object[][] convertirListaATabla(List<Cliente> clientes) {
        if (clientes == null || clientes.isEmpty()) {
            return new Object[0][7];
        }

        Object[][] datos = new Object[clientes.size()][7];

        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            datos[i][0] = c.getId();
            datos[i][1] = c.getCedula();
            datos[i][2] = c.getNombres();
            datos[i][3] = c.getApellidos();
            datos[i][4] = c.getCorreo();
            datos[i][5] = c.getTelefono();
            datos[i][6] = c.getDireccion();
        }

        return datos;
    }


}
