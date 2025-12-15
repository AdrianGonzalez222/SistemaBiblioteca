package sistemabiblioteca.controlador;

import java.util.List;
import sistemabiblioteca.dato.DaoCliente;
import sistemabiblioteca.modelo.Cliente;

/**
 * Controlador encargado de gestionar la lógica de negocio relacionada con los Clientes.
 * 
 * Esta clase actúa como intermediario entre la vista (interfaz gráfica) y 
 * la capa de acceso a datos (DAO), validando la información antes de 
 * realizar operaciones CRUD.
 * 
 * @author Ortuño Sanche Juliet Diocelin
 * @version 1.5
 */
public class CtrCliente {

    /** Instancia del DAO para acceder a la base de datos. */
    private final DaoCliente daoCliente;

    /**
     * Constructor por defecto de la clase CtrCliente.
     * Inicializa la instancia del DAO de Cliente.
     */
    public CtrCliente() {
        this.daoCliente = new DaoCliente();
    }

    /**
     * Valida los datos y registra un nuevo cliente en el sistema.
     * Este método verifica que los campos obligatorios no estén vacíos y que 
     * la cédula no esté duplicada antes de enviar el objeto a la capa de datos.
     *
     * @param nombres   Nombres del cliente. No puede ser nulo ni vacío.
     * @param apellidos Apellidos del cliente. No puede ser nulo ni vacío.
     * @param cedula    Número de identificación único. No puede ser nulo ni vacío.
     * @param correo    Correo electrónico del cliente.
     * @param telefono  Número de teléfono del cliente.
     * @param direccion Dirección domiciliaria del cliente.
     * @return Una cadena de texto con el mensaje de éxito ("Cliente Guardado...") 
     * o un mensaje de error que comienza con "ERROR -->".
     */
    public String guardarCliente(String nombres, String apellidos, String cedula, String correo, 
                                String telefono, String direccion) {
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

        if (daoCliente.agregarCliente(cliente)) {
            msj = "Cliente Guardado\n" + cliente.getCedula() + cliente.getApellidos();
            System.out.println(msj);
        } else {
            msj = "ERROR AL GUARDAR\n";
            System.err.println(msj);
        }
        return msj;
    }

    /**
     * Actualiza la información de un cliente existente en la base de datos.
     * 
     * Este método valida que el ID sea numérico, que los campos obligatorios 
     * no estén vacíos y que la cédula no pertenezca a otro cliente antes de 
     * solicitar la actualización al DAO.
     * 
     *
     * @param idStr     ID único del cliente a actualizar (formato texto).
     * @param nombres   Nuevos nombres del cliente.
     * @param apellidos Nuevos apellidos del cliente.
     * @param cedula    Nueva cédula (o la misma). Se valida duplicidad.
     * @param correo    Nuevo correo electrónico.
     * @param telefono  Nuevo número de teléfono.
     * @param direccion Nueva dirección domiciliaria.
     * @return Un mensaje de texto indicando "CLIENTE ACTUALIZADO CORRECTAMENTE" 
     * o un mensaje de error explicativo ("ERROR --> ...").
     */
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
            msj = "CLIENTE ACTUALIZADO CORRECTAMENTE\n" + cliente.toString();
            System.out.println(msj);
        } else {
            msj = "ERROR --> No se pudo actualizar el cliente.";
            System.err.println(msj);
        }

        return msj;
    }

    /**
     * Obtiene una matriz de datos de los clientes filtrados por su estado 
     * para ser mostrados en una tabla (JTable).
     *
     * @param estado Estado del cliente a listar (true = Activos, false = Inactivos).
     * @return Una matriz de objetos {@code Object[][]} donde cada fila representa 
     * un cliente y las columnas sus atributos (ID, Cédula, Nombres, etc.).
     * Si no hay datos, retorna una matriz vacía.
     */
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
    /**
     * Obtiene una matriz exclusiva de los clientes que han sido dados de baja (Inactivos).
     * Este método es una especialización de listar clientes con estado false.
     *
     * @return Una matriz de objetos {@code Object[][]} con la información de 
     * los clientes inactivos para su visualización en la interfaz.
     */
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
    /**
     * Restaura un cliente que estaba en estado de baja lógica (Inactivo).
     * 
     * Cambia el estado del cliente a {@code true} (Activo) en la base de datos, 
     * permitiendo que vuelva a realizar préstamos y operaciones.
     * 
     *
     * @param idStr El ID del cliente a restaurar en formato de texto.
     * @return Un mensaje indicando el éxito ("Cliente restaurado correctamente") 
     * o un mensaje de error si falla la operación o el ID es inválido.
     */
    public String restaurarCliente(String idStr) {
        try {
            int id = Integer.parseInt(idStr);

            boolean actualizado = daoCliente.actualizarEstadoCliente(id, true);

            if (actualizado) {
                return "Cliente restaurado correctamente.";
            } else {
                return "ERROR: No se pudo restaurar el cliente.";
            }

        } catch (NumberFormatException e) {
            return "ERROR: " + e.getMessage();
        }
    }
    /**
     * Cambia el estado de un cliente (Activación o Baja Lógica).
     * Este método recibe el ID del cliente como texto, lo valida y llama al DAO
     * para actualizar su estado booleano en la base de datos.
     *
     * @param idStr  El ID único del cliente en formato de cadena de texto.
     * @param estado El nuevo estado para el cliente (true = Activo/Restaurado, false = Inactivo/Baja).
     * @return Una cadena de texto indicando si el cliente fue restaurado, dado de baja,
     * o si ocurrió un error de validación o base de datos.
     */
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
                msj = "CLIENTE RESTAURADO";
            } else {
                msj = "CLIENTE DADO DE BAJA";
            }
            System.out.println(msj);
        } else {
            msj = "ERROR --> No se pudo actualizar el estado del cliente.";
            System.err.println(msj);
        }

        return msj;
    }

/**
     * Busca clientes activos cuya cédula coincida parcial o totalmente con el texto proporcionado.
     *
     * @param texto La cadena de texto o números a buscar en el campo cédula.
     * @return Una matriz {@code Object[][]} con los clientes encontrados para llenar la tabla.
     */
    public Object[][] buscarClientesPorCedula(String texto) {
        List<Cliente> clientes = daoCliente.buscarPorCedula(texto);
        return convertirListaATabla(clientes);
    }

    /**
     * Busca clientes activos cuyos nombres o apellidos coincidan con el texto proporcionado.
     *
     * @param texto El nombre o apellido (parcial o completo) a buscar.
     * @return Una matriz {@code Object[][]} con los clientes encontrados para llenar la tabla.
     */
    public Object[][] buscarClientesPorNombres(String texto) {
        List<Cliente> clientes = daoCliente.buscarPorNombres(texto);
        return convertirListaATabla(clientes);
    }

    /**
     * Método auxiliar (Helper) para transformar una lista de objetos {@code Cliente} 
     * en una matriz de objetos {@code Object[][]}.
     * 
     * Se utiliza para adaptar los datos obtenidos de la base de datos al formato 
     * requerido por el modelo de tabla de Swing (DefaultTableModel).
     * 
     *
     * @param clientes La lista de clientes obtenida del DAO.
     * @return Una matriz de 7 columnas: [ID, Cédula, Nombres, Apellidos, Correo, Teléfono, Dirección].
     * Retorna una matriz vacía si la lista es nula o no tiene elementos.
     */    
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
