package sistemabiblioteca.vista;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import sistemabiblioteca.controlador.CtrMulta;
import sistemabiblioteca.controlador.CtrPrestamo;
import sistemabiblioteca.controlador.Validacion;

/**
 * Panel de Interfaz Gráfica (Vista) para la gestión del módulo de Multas.
 * Permite al usuario registrar nuevas sanciones, visualizar el historial,
 * realizar pagos y anulaciones, y filtrar la información.
 *
 * @author Aguilar Villafuerte Daniel Mateo
 */
public class PnlMulta extends javax.swing.JPanel {

    private final CtrMulta ctrMulta;
    private final CtrPrestamo ctrPrestamo;
    private final Validacion val;

    /**
     * Constructor del panel. Inicializa los componentes visuales, instancia los
     * controladores y configura la vista inicial.
     */
    public PnlMulta() {
        initComponents();
        ctrMulta = new CtrMulta();
        ctrPrestamo = new CtrPrestamo();
        this.val = new Validacion();
        initCustom();
    }

    /**
     * Configuración personalizada de componentes que no se maneja en el
     * diseñador visual. Carga los combos, configura la tabla (oculta ID) y
     * bloquea el reordenamiento de columnas.
     */
    private void initCustom() {
        cmbCliente.setModel(ctrPrestamo.comboClientes());
        cmbFiltroEstado.setSelectedItem("TODAS");
        cargarTabla();

        // Ocultar columna ID
        if (tblMultas.getColumnModel().getColumnCount() > 0) {
            tblMultas.getColumnModel().getColumn(0).setMinWidth(0);
            tblMultas.getColumnModel().getColumn(0).setMaxWidth(0);
            tblMultas.getColumnModel().getColumn(0).setPreferredWidth(0);
        }
        // Bloquear reordenamiento
        tblMultas.getTableHeader().setReorderingAllowed(false);
    }

    /**
     * Obtiene los datos desde el controlador y rellena la tabla de multas
     * (tblMultas). Aplica el filtro seleccionado en el ComboBox de estado.
     */
    private void cargarTabla() {
        String estado = cmbFiltroEstado.getSelectedItem().toString();
        DefaultTableModel modelo = (DefaultTableModel) tblMultas.getModel();
        modelo.setRowCount(0);

        Object[][] datos = ctrMulta.listarMultas(estado);
        if (datos != null) {
            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        }
    }

    /**
     * Restablece los campos del formulario de registro a su estado inicial.
     */
    private void limpiarFormulario() {
        cmbCliente.setSelectedIndex(0);
        cmbPrestamo.removeAllItems();
        txtMonto.setText("");
        txtMotivo.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlListado = new javax.swing.JTabbedPane();
        pnlRegistro = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmbPrestamo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtMotivo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbFiltroEstado = new javax.swing.JComboBox<>();
        btnRefrescar = new javax.swing.JButton();
        btnAnular = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnPagar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMultas = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(662, 565));

        pnlListado.setPreferredSize(new java.awt.Dimension(674, 565));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Cliente:");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel11.setText("MODULO MULTA");

        cmbCliente.setEditable(true);
        cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        cmbCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbClienteActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Préstamo Asociado:");

        cmbPrestamo.setEditable(true);
        cmbPrestamo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        cmbPrestamo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cmbPrestamoKeyTyped(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Monto ($):");

        txtMotivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMotivoActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Motivo:");

        txtMonto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtMontoKeyTyped(evt);
            }
        });

        btnGuardar.setText("REGISTRAR MULTA");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("LIMPIAR FORMULARIO");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlRegistroLayout = new javax.swing.GroupLayout(pnlRegistro);
        pnlRegistro.setLayout(pnlRegistroLayout);
        pnlRegistroLayout.setHorizontalGroup(
            pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegistroLayout.createSequentialGroup()
                .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlRegistroLayout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(78, 78, 78)
                        .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel2)
                                .addComponent(cmbPrestamo, 0, 204, Short.MAX_VALUE)
                                .addComponent(jLabel4)
                                .addComponent(txtMotivo))
                            .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlRegistroLayout.createSequentialGroup()
                        .addGap(251, 251, 251)
                        .addComponent(jLabel11)))
                .addContainerGap(88, Short.MAX_VALUE))
        );
        pnlRegistroLayout.setVerticalGroup(
            pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegistroLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel11)
                .addGap(48, 48, 48)
                .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlRegistroLayout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jLabel4))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlRegistroLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addComponent(jLabel3)))
                .addGap(18, 18, 18)
                .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMotivo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 197, Short.MAX_VALUE)
                .addGroup(pnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnLimpiar))
                .addGap(75, 75, 75))
        );

        pnlListado.addTab("REGISTRAR MULTA", pnlRegistro);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Buscar (Cliente/Cédula):");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel12.setText("MODULO MULTA");

        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Filtrar Estado:");

        cmbFiltroEstado.setEditable(true);
        cmbFiltroEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODAS", "PENDIENTE", "PAGADA", "ANULADA" }));
        cmbFiltroEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFiltroEstadoActionPerformed(evt);
            }
        });

        btnRefrescar.setText("Refrescar");
        btnRefrescar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefrescarActionPerformed(evt);
            }
        });

        btnAnular.setText("Anular");
        btnAnular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnularActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnPagar.setText("Registrar Pago");
        btnPagar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPagarActionPerformed(evt);
            }
        });

        tblMultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Cedula", "Cliente", "ID Prestamo", "Fecha Generacion", "Monto", "Estado", "Fecha Pago"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblMultas);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnRefrescar)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(102, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(257, 257, 257)
                                .addComponent(jLabel12))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(151, 151, 151)
                                .addComponent(btnAnular)
                                .addGap(50, 50, 50)
                                .addComponent(btnModificar)
                                .addGap(51, 51, 51)
                                .addComponent(btnPagar)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel12)
                .addGap(48, 48, 48)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnRefrescar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAnular)
                    .addComponent(btnModificar)
                    .addComponent(btnPagar))
                .addGap(23, 23, 23))
        );

        pnlListado.addTab("GESTIONAR MULTAS", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlListado, javax.swing.GroupLayout.DEFAULT_SIZE, 662, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlListado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlListado.getAccessibleContext().setAccessibleName("MULTA MENU");

        getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents
    /**
     * Evento al teclear en el combo Prestamo (Autocompletado). Carga
     * dinámicamente los préstamos asociados al cliente seleccionado.
     */
    private void cmbPrestamoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbPrestamoKeyTyped
        String cliente = (String) cmbCliente.getSelectedItem();
        cmbPrestamo.removeAllItems();
        if (cliente != null && !cliente.equals("Seleccione")) {
            List<String> prestamos = ctrMulta.cargarPrestamos(cliente);
            if (prestamos != null) {
                for (String p : prestamos) {
                    cmbPrestamo.addItem(p);
                }
            }
        }
    }//GEN-LAST:event_cmbPrestamoKeyTyped
    /**
     * Evento al seleccionar un Cliente de la lista. Actualiza el combo de
     * préstamos con los registros pertenecientes a ese cliente.
     */
    private void cmbClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbClienteActionPerformed
        String cliente = (String) cmbCliente.getSelectedItem();
        cmbPrestamo.removeAllItems();
        if (cliente != null && !cliente.equals("Seleccione")) {
            List<String> prestamos = ctrMulta.cargarPrestamos(cliente);
            if (prestamos != null) {
                for (String p : prestamos) {
                    cmbPrestamo.addItem(p);
                }
            }
        }
    }//GEN-LAST:event_cmbClienteActionPerformed
    /**
     * Acción del botón Guardar. Recolecta los datos de la vista, invoca al
     * controlador para registrar y muestra el mensaje resultante (Éxito o
     * Error).
     */
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String cliente = (String) cmbCliente.getSelectedItem();
        String prestamo = (String) cmbPrestamo.getSelectedItem();
        String monto = txtMonto.getText();
        String motivo = txtMotivo.getText();

        String res = ctrMulta.registrarMulta(cliente, prestamo, monto, motivo);

        if (res.contains("ERROR")) {
            JOptionPane.showMessageDialog(this, res, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, res, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            cargarTabla();
        }
    }//GEN-LAST:event_btnGuardarActionPerformed
    /**
     * Acción del botón Limpiar. Borra el contenido de los campos de texto y
     * reinicia los combos.
     */
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void txtMotivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMotivoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMotivoActionPerformed
    /**
     * Acción del botón Refrescar. Vuelve a cargar los datos de la tabla desde
     * la base de datos.
     */
    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        cargarTabla();
    }//GEN-LAST:event_btnRefrescarActionPerformed
    /**
     * Acción del botón Anular. Verifica que la fila seleccionada no esté ya
     * pagada y solicita confirmación antes de realizar el borrado lógico.
     */
    private void btnAnularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnularActionPerformed
        int fila = tblMultas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una multa", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String estado = tblMultas.getValueAt(fila, 6).toString();
        if (estado.equals("PAGADA")) {
            JOptionPane.showMessageDialog(this, "No se puede anular una multa PAGADA", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int modelRow = tblMultas.convertRowIndexToModel(fila);
        String id = tblMultas.getModel().getValueAt(modelRow, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro desea ANULAR esta multa?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String res = ctrMulta.anularMulta(id);
            JOptionPane.showMessageDialog(this, res);
            cargarTabla();
        }
    }//GEN-LAST:event_btnAnularActionPerformed
    /**
     * Acción del botón Modificar. Permite editar el monto y motivo de una
     * multa, solo si su estado es PENDIENTE. Utiliza cuadros de diálogo
     * (InputDialog) para capturar los nuevos valores.
     */
    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        int fila = tblMultas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una multa", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String estado = tblMultas.getValueAt(fila, 6).toString();
        if (!estado.equals("PENDIENTE")) {
            JOptionPane.showMessageDialog(this, "Solo se modifican multas PENDIENTES", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = tblMultas.convertRowIndexToModel(fila);
        String id = tblMultas.getModel().getValueAt(modelRow, 0).toString();
        String montoActual = tblMultas.getValueAt(fila, 5).toString().replace("$ ", "").replace(",", ".");

        String nuevoMonto = JOptionPane.showInputDialog(this, "Nuevo Monto:", montoActual);
        if (nuevoMonto != null && !nuevoMonto.trim().isEmpty()) {
            String nuevoMotivo = JOptionPane.showInputDialog(this, "Nuevo Motivo:", "Modificar", JOptionPane.QUESTION_MESSAGE);
            if (nuevoMotivo != null) {
                String res = ctrMulta.modificarMulta(id, nuevoMonto, nuevoMotivo);
                JOptionPane.showMessageDialog(this, res);
                cargarTabla();
            }
        }
    }//GEN-LAST:event_btnModificarActionPerformed
    /**
     * Acción del botón Pagar. Registra el pago de una multa seleccionada
     * cambiando su estado a PAGADA.
     */
    private void btnPagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagarActionPerformed
        int fila = tblMultas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una multa de la tabla", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String estado = tblMultas.getValueAt(fila, 6).toString();
        if (!estado.equals("PENDIENTE")) {
            JOptionPane.showMessageDialog(this, "Solo se pueden pagar multas PENDIENTES", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = tblMultas.convertRowIndexToModel(fila);
        String id = tblMultas.getModel().getValueAt(modelRow, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "¿Desea registrar el pago?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String res = ctrMulta.procesarPago(id);
            JOptionPane.showMessageDialog(this, res);
            cargarTabla();
        }
    }//GEN-LAST:event_btnPagarActionPerformed
    /**
     * Evento al escribir en el campo de búsqueda. Filtra dinámicamente la tabla
     * basándose en una expresión regular (Cédula o Cliente).
     */
    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyReleased
        DefaultTableModel model = (DefaultTableModel) tblMultas.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        tblMultas.setRowSorter(sorter);
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + txtBuscar.getText(), 1, 2));
    }//GEN-LAST:event_txtBuscarKeyReleased
    /**
     * Evento al cambiar el ComboBox de filtro de estado. Recarga la tabla
     * mostrando solo las multas que coinciden con el estado seleccionado.
     */
    private void cmbFiltroEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroEstadoActionPerformed
        cargarTabla();
    }//GEN-LAST:event_cmbFiltroEstadoActionPerformed
    /**
     * Validación de entrada para el campo Monto. Solo permite escribir
     * caracteres numéricos.
     */
    private void txtMontoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMontoKeyTyped
        val.validarNumero(evt);
    }//GEN-LAST:event_txtMontoKeyTyped

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnular;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnPagar;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JComboBox<String> cmbFiltroEstado;
    private javax.swing.JComboBox<String> cmbPrestamo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane pnlListado;
    private javax.swing.JPanel pnlRegistro;
    private javax.swing.JTable tblMultas;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtMotivo;
    // End of variables declaration//GEN-END:variables
}

class ItemCombo {

    private int id;
    private String texto; // Aquí guardaremos "Cédula - Nombre"

    public ItemCombo(int id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    public int getId() {
        return id;
    }

    // ESTO ES LO QUE VERÁ EL USUARIO (Solo el texto, sin ID)
    @Override
    public String toString() {
        return texto;
    }
}
