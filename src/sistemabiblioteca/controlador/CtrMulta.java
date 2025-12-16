package sistemabiblioteca.controlador;

import java.util.Collections;
import java.util.List;
import sistemabiblioteca.dato.DaoMulta;
import sistemabiblioteca.modelo.Multa;

/**
 * Controlador encargado de la lógica de negocio del módulo de Multas. Gestiona
 * el registro, listado, pago y anulación de sanciones.
 *
 * @author Aguilar Villafuerte Daniel Mateo
 */
public class CtrMulta {

    private final DaoMulta daoMulta;

    /**
     * Constructor que inicializa el objeto de acceso a datos (DAO).
     */
    public CtrMulta() {
        this.daoMulta = new DaoMulta();
    }

    /**
     * Registra una nueva multa en el sistema validando los datos de entrada.
     *
     * @param clienteStr Cadena con el ID y nombre del cliente.
     * @param prestamoStr Cadena con el ID del préstamo.
     * @param montoStr Monto de la multa en formato texto.
     * @param motivo Descripción del motivo de la multa.
     * @return Mensaje indicando el éxito o el error de la operación.
     */
    public String registrarMulta(String clienteStr, String prestamoStr, String montoStr, String motivo) {
        try {
            if (clienteStr == null || "Seleccione".equals(clienteStr)) {
                return "ERROR: Seleccione un cliente";
            }
            if (prestamoStr == null || "Seleccione".equals(prestamoStr)) {
                return "ERROR: Seleccione un préstamo";
            }

            int idCliente = Integer.parseInt(clienteStr.split(" - ")[0]);
            int idPrestamo = Integer.parseInt(prestamoStr.split(" - ")[0]);
            double monto = Double.parseDouble(montoStr);

            if (monto <= 0) {
                return "ERROR: El monto debe ser mayor a 0";
            }

            Multa multa = new Multa();
            multa.setIdCliente(idCliente);
            multa.setIdPrestamo(idPrestamo);
            multa.setMonto(monto);
            multa.setMotivo(motivo);

            if (daoMulta.insertMulta(multa)) {
                return "Multa registrada correctamente";
            } else {
                return "ERROR al registrar la multa en BD";
            }
        } catch (NumberFormatException e) {
            return "ERROR: El monto no es válido";
        } catch (Exception e) {
            return "ERROR: Datos inválidos";
        }
    }

    /**
     * Obtiene la lista de multas filtrada por estado para mostrar en la tabla.
     *
     * @param estado Estado por el cual filtrar (TODAS, PENDIENTE, etc).
     * @return Matriz de objetos con los datos de las multas.
     */
    public Object[][] listarMultas(String estado) {
        List<Multa> lista = daoMulta.listarMultas(estado);
        Object[][] datos = new Object[lista.size()][8];

        for (int i = 0; i < lista.size(); i++) {
            Multa m = lista.get(i);
            datos[i][0] = m.getId();
            datos[i][1] = m.getCedulaCliente();
            datos[i][2] = m.getNombreCliente();
            datos[i][3] = m.getIdPrestamo();
            datos[i][4] = m.getFechaGeneracion().toString().replace("T", " ");
            datos[i][5] = String.format("$ %.2f", m.getMonto());
            datos[i][6] = m.getEstado();
            datos[i][7] = (m.getFechaPago() != null) ? m.getFechaPago().toString().replace("T", " ") : "---";
        }
        return datos;
    }

    /**
     * Registra el pago de una multa pendiente.
     *
     * @param idMultaStr ID de la multa a pagar.
     * @return Mensaje de éxito o error.
     */
    public String procesarPago(String idMultaStr) {
        int id = Integer.parseInt(idMultaStr);
        if (daoMulta.pagarMulta(id)) {
            return "Pago registrado exitosamente";
        }
        return "ERROR al registrar el pago";
    }

    /**
     * Realiza la anulación lógica de una multa pendiente.
     *
     * @param idMultaStr ID de la multa a anular.
     * @return Mensaje de éxito o error.
     */
    public String anularMulta(String idMultaStr) {
        int id = Integer.parseInt(idMultaStr);
        if (daoMulta.anularMulta(id)) {
            return "Multa anulada correctamente";
        }
        return "ERROR al anular la multa";
    }

    /**
     * Modifica el monto y motivo de una multa existente.
     *
     * @param idMultaStr ID de la multa a modificar.
     * @param montoStr Nuevo monto.
     * @param motivo Nuevo motivo.
     * @return Mensaje de éxito o error.
     */
    public String modificarMulta(String idMultaStr, String montoStr, String motivo) {
        try {
            int id = Integer.parseInt(idMultaStr);
            double monto = Double.parseDouble(montoStr);
            if (monto <= 0) {
                return "ERROR: Monto inválido";
            }

            if (daoMulta.modificarMulta(id, monto, motivo)) {
                return "Multa modificada correctamente";
            }
            return "ERROR al modificar";
        } catch (Exception e) {
            return "ERROR: Datos numéricos inválidos";
        }
    }

    /**
     * Obtiene la lista de préstamos asociados a un cliente específico.
     *
     * @param clienteStr Cadena que contiene el ID del cliente seleccionado.
     * @return Lista de Strings con la información de los préstamos.
     */
    public List<String> cargarPrestamos(String clienteStr) {
        if (clienteStr == null || "Seleccione".equals(clienteStr)) {
            return Collections.emptyList();
        }
        int idCliente = Integer.parseInt(clienteStr.split(" - ")[0]);
        return daoMulta.obtenerPrestamosCliente(idCliente);
    }
}
