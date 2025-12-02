package sistemabiblioteca.controlador;

import java.util.List;
import sistemabiblioteca.dato.DaoMulta;
import sistemabiblioteca.modelo.Multa;

/**
 *
 * @author Aguilar Villafuerte Daniel Mateo
 */
public class CtrMulta {

    private final DaoMulta daoMulta;

    public CtrMulta() {
        this.daoMulta = new DaoMulta();
    }

    public String registrarMulta(String clienteStr, String prestamoStr, String montoStr, String motivo) {
        try {
            if (clienteStr == null || clienteStr.equals("Seleccione")) {
                return "ERROR: Seleccione un cliente";
            }
            if (prestamoStr == null || prestamoStr.equals("Seleccione")) {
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

    public String procesarPago(String idMultaStr) {
        int id = Integer.parseInt(idMultaStr);
        if (daoMulta.pagarMulta(id)) {
            return "Pago registrado exitosamente";
        }
        return "ERROR al registrar el pago";
    }

    public String anularMulta(String idMultaStr) {
        int id = Integer.parseInt(idMultaStr);
        if (daoMulta.anularMulta(id)) {
            return "Multa anulada correctamente";
        }
        return "ERROR al anular la multa";
    }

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

    public List<String> cargarPrestamos(String clienteStr) {
        if (clienteStr == null || clienteStr.equals("Seleccione")) {
            return null;
        }
        int idCliente = Integer.parseInt(clienteStr.split(" - ")[0]);
        return daoMulta.obtenerPrestamosCliente(idCliente);
    }
}
