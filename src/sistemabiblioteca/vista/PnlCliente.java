package sistemabiblioteca.vista;

import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import sistemabiblioteca.controlador.CtrCliente;
import sistemabiblioteca.controlador.Validacion;

/**
 * Panel de Gestión de Clientes (Vista).
 * <p>
 * Provee la interfaz gráfica para registrar, editar, listar y dar de baja clientes.
 * Incluye validaciones de entrada y manejo de eventos de usuario.
 * </p>
 *
 * @author Ortuño Sanche Juliet Diocelin
 */
public class PnlCliente extends javax.swing.JPanel {

    private final CtrCliente ctrCliente;
    private final Validacion val;

    /**
     * Constructor del panel.
     * Inicializa componentes, configura las tablas y carga los datos iniciales.
     */
    public PnlCliente() {
        initComponents();
        this.ctrCliente = new CtrCliente();
        this.val = new Validacion();

        configurarTabla();
        cargarTablaClientes(true);
        cargarTablaClientesInactivos();
        agregarListeners();
        configurarBotonesBusqueda();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tbnClienteC = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        txtBuscar = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        txtNombres = new javax.swing.JTextField();
        txtApellidos = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jrCedula = new javax.swing.JRadioButton();
        jrNombres = new javax.swing.JRadioButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCliente = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblClienteI = new javax.swing.JTable();
        btnRestaurar = new javax.swing.JButton();

        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        txtTelefono.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtTelefonoKeyTyped(evt);
            }
        });

        jLabel8.setText("Telefono : ");

        jLabel9.setText("Email :");

        jLabel10.setText("Dirección : ");

        txtCedula.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCedulaKeyTyped(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel11.setText("MODULO CLIENTE");

        jLabel12.setText("Cédula : ");

        jLabel13.setText("Nombres: ");

        jLabel14.setText("Apellidos :");

        jrCedula.setSelected(true);
        jrCedula.setText("Cédula");
        jrCedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrCedulaActionPerformed(evt);
            }
        });

        jrNombres.setText("Nombres");
        jrNombres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jrNombresActionPerformed(evt);
            }
        });

        tblCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "nombres", "apellidos", "cedula", "correo", "telefono", "direccion", "fecha_registro", "estado"
            }
        ));
        jScrollPane2.setViewportView(tblCliente);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel1.setText("Buscar");

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Dar de Baja");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                            .addComponent(jLabel13)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel14)
                                                .addComponent(jLabel9))
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addGap(6, 6, 6)
                                                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                    .addGap(71, 71, 71))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(btnGuardar)
                                    .addGap(38, 38, 38)))
                            .addGap(21, 21, 21)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel10)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel8))
                                .addComponent(btnLimpiar))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTelefono)
                                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGap(180, 180, 180)
                            .addComponent(jLabel11))
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jrCedula)
                            .addGap(18, 18, 18)
                            .addComponent(jrNombres)
                            .addGap(29, 29, 29)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtBuscar)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(0, 68, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnGuardar)
                            .addComponent(btnLimpiar)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jrNombres)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrCedula))
                .addGap(14, 14, 14)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditar)
                    .addComponent(btnEliminar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        tbnClienteC.addTab("CLIENTE MENU", jPanel3);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("LISTADO DE CLIENTES INACTIVOS");

        tblClienteI.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "nombres", "apellidos", "cedula", "correo", "telefono", "direccion", "fecha_registro", "estado"
            }
        ));
        jScrollPane3.setViewportView(tblClienteI);

        btnRestaurar.setText("Restaurar");
        btnRestaurar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestaurarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(71, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(218, 218, 218))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnRestaurar, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(61, 61, 61))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel2)
                .addGap(17, 17, 17)
                .addComponent(btnRestaurar)
                .addGap(27, 27, 27)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(185, Short.MAX_VALUE))
        );

        tbnClienteC.addTab("PAPELERA", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(tbnClienteC, javax.swing.GroupLayout.PREFERRED_SIZE, 664, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tbnClienteC)
        );
    }// </editor-fold>//GEN-END:initComponents


    private void jrCedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrCedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrCedulaActionPerformed

    private void jrNombresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jrNombresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jrNombresActionPerformed

    /**
     * Acción del botón "Guardar".
     * Recoge los datos del formulario y los envía al controlador para registrarlos.
     * Muestra el resultado de la operación en un cuadro de diálogo.
     */
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        String nombres = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        String cedula = txtCedula.getText();
        String correo = txtEmail.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();
        String mensaje = ctrCliente.guardarCliente(nombres, apellidos, cedula, correo, telefono, direccion);
        mostrarResultado(mensaje);
    }//GEN-LAST:event_btnGuardarActionPerformed

    /**
     * Acción del botón "Editar".
     * Envía los datos modificados de un cliente seleccionado al controlador para su actualización.
     * Requiere que se haya seleccionado una fila de la tabla previamente.
     */
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        int fila = tblCliente.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente para editar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel modelo = (DefaultTableModel) tblCliente.getModel();

        // Obtener el ID del cliente (Columna 0, oculta)
        String idStr = modelo.getValueAt(fila, 0).toString();

        // Obtener los datos actualizados
        String nombres = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        String cedula = txtCedula.getText();
        String correo = txtEmail.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();

        String mensaje = ctrCliente.actualizarCliente(idStr, nombres, apellidos, cedula, correo, telefono, direccion);

        mostrarResultado(mensaje);
    }//GEN-LAST:event_btnEditarActionPerformed

    /**
     * Acción del botón "Dar de Baja".
     * Realiza un borrado lógico del cliente seleccionado, moviéndolo a la "Papelera" (lista de inactivos).
     */
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        int fila = tblCliente.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente para dar de baja.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de dar de baja a este cliente?", "Confirmar Baja", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            DefaultTableModel modelo = (DefaultTableModel) tblCliente.getModel();

            // Obtener el ID (Columna 0, oculta)
            String idStr = modelo.getValueAt(fila, 0).toString();

            // Llamada al Controlador con estado 'false' (baja)
            String mensaje = ctrCliente.actualizarEstadoCliente(idStr, false);

            mostrarResultado(mensaje);
        }

    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    /**
     * Acción del botón "Restaurar" (Pestaña Papelera).
     * Reactiva un cliente que estaba dado de baja, devolviéndolo a la lista principal.
     */
    private void btnRestaurarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestaurarActionPerformed
        // TODO add your handling code here:
        int fila = tblClienteI.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un cliente inactivo para restaurar.",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // 2. Confirmar acción
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de restaurar a este cliente?",
                "Confirmar restauración",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // 3. Obtener el ID desde la tabla de inactivos (columna 0)
        DefaultTableModel modelo = (DefaultTableModel) tblClienteI.getModel();
        String idStr = modelo.getValueAt(fila, 0).toString();

        String mensaje = ctrCliente.actualizarEstadoCliente(idStr, true);

        mostrarResultado(mensaje);

        cargarTablaClientesInactivos();

    }//GEN-LAST:event_btnRestaurarActionPerformed

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        // TODO add your handling code here:
        aplicarBusqueda();
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void txtCedulaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaKeyTyped
        val.validarNumero(evt);
        val.validarLongitud(evt,10);
    }//GEN-LAST:event_txtCedulaKeyTyped

    private void txtTelefonoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTelefonoKeyTyped
        val.validarNumero(evt);
        val.validarLongitud(evt,10);
    }//GEN-LAST:event_txtTelefonoKeyTyped

    //metodos para configuracion y conexion.
    protected void setTpnC() {
        tbnClienteC.setSelectedIndex(0);
    }

    /**
     * Método para inicializar el modelo de la tabla de clientes.
     * Define las columnas y oculta la columna ID (índice 0) para que no sea visible al usuario.
     */
    private void configurarTabla() {
        String[] encabezados = {"ID", "Cédula", "Nombres", "Apellidos", "Correo", "Teléfono", "Dirección"};

        DefaultTableModel modelo = new DefaultTableModel(null, encabezados) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        // CORREGIDO: Usar tblCliente
        tblCliente.setModel(modelo);

        // Ocultar la columna ID (índice 0)
        tblCliente.getColumnModel().getColumn(0).setMaxWidth(0);
        tblCliente.getColumnModel().getColumn(0).setMinWidth(0);
        tblCliente.getColumnModel().getColumn(0).setPreferredWidth(0);
    }

    /**
     * Configura los botones de radio para los filtros de búsqueda.
     */
    private void configurarBotonesBusqueda() {
        ButtonGroup grupoBusqueda = new ButtonGroup();
        // CORREGIDO: Usar jrCedula y jrNombres
        grupoBusqueda.add(jrCedula);
        grupoBusqueda.add(jrNombres);

        btnEditar.setText("Editar");
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }

    private void agregarListeners() {
        tblCliente.getSelectionModel().addListSelectionListener(this::tablaSelectionChanged);
    }

    /**
     * Carga los datos en la tabla principal de clientes.
     *
     * @param estado Filtro de estado para la carga (true = Activos).
     */
    public void cargarTablaClientes(boolean estado) {
        // Acceder al modelo directamente desde la tabla
        // CORREGIDO: Usar tblCliente
        DefaultTableModel modelo = (DefaultTableModel) tblCliente.getModel();

        modelo.setRowCount(0);

        Object[][] datos = ctrCliente.listaClientes(estado);

        if (datos != null && datos.length > 0) {
            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        }
    }

    /**
     * Carga los datos en la tabla de la pestaña "Papelera" (Clientes inactivos).
     */
    private void cargarTablaClientesInactivos() {
        Object[][] datos = ctrCliente.listaClientesInactivos();

        String[] columnas = {
            "ID", "Cédula", "Nombres", "Apellidos",
            "Correo", "Teléfono", "Dirección"
        };

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas);
        tblClienteI.setModel(modelo);

        // Ocultar ID si quieres
        tblClienteI.getColumnModel().getColumn(0).setMinWidth(0);
        tblClienteI.getColumnModel().getColumn(0).setMaxWidth(0);
    }

    /**
     * Listener para detectar cambios en la selección de la tabla.
     * Llena los campos de texto con la información de la fila seleccionada para facilitar la edición.
     */
    private void tablaSelectionChanged(ListSelectionEvent evt) {
        if (evt.getValueIsAdjusting() || tblCliente.getSelectedRow() == -1) {
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tblCliente.getModel();

        int fila = tblCliente.getSelectedRow();
        if (fila != -1) {
            txtCedula.setText(modelo.getValueAt(fila, 1).toString());
            txtNombres.setText(modelo.getValueAt(fila, 2).toString());
            txtApellidos.setText(modelo.getValueAt(fila, 3).toString());
            txtEmail.setText(modelo.getValueAt(fila, 4).toString());
            txtTelefono.setText(modelo.getValueAt(fila, 5).toString());
            txtDireccion.setText(modelo.getValueAt(fila, 6).toString());
            txtCedula.setEnabled(false);
            btnGuardar.setEnabled(false);
            // CORREGIDO: Usar btnEditar
            btnEditar.setEnabled(true);
            btnEliminar.setEnabled(true);
        }
    }

    /**
     * Muestra un mensaje emergente con el resultado de una operación.
     * Si es exitoso, limpia el formulario y recarga las tablas.
     *
     * @param mensaje Mensaje retornado por el controlador.
     */
    private void mostrarResultado(String mensaje) {
        if (mensaje.startsWith("ERROR")) {
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarTablaClientes(true);
            cargarTablaClientesInactivos();
        }
    }

    /**
     * Ejecuta la búsqueda de clientes según el filtro seleccionado (Cédula o Nombre).
     */
    private void aplicarBusqueda() {
        String texto = txtBuscar.getText().trim();
        // Si está vacío, mostramos todos los activos
        if (texto.isEmpty()) {
            cargarTablaClientes(true);
            return;
        }
        Object[][] datos;

        if (jrCedula.isSelected()) {
            datos = ctrCliente.buscarClientesPorCedula(texto);
        } else { // jrNombres
            datos = ctrCliente.buscarClientesPorNombres(texto);
        }
        DefaultTableModel modelo = (DefaultTableModel) tblCliente.getModel();
        modelo.setRowCount(0); // limpiar

        if (datos != null && datos.length > 0) {
            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        }
    }

    /**
     * Restablece el formulario a su estado inicial.
     * Limpia los campos de texto y reactiva el botón de guardar.
     */
    private void limpiarCampos() {
        txtNombres.setText("");
        txtApellidos.setText("");
        txtCedula.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        txtDireccion.setText("");
        txtBuscar.setText("");

        // Restablecer el estado de edición
        txtCedula.setEnabled(true);
        btnGuardar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
        tblCliente.clearSelection();
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRestaurar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JRadioButton jrCedula;
    private javax.swing.JRadioButton jrNombres;
    private javax.swing.JTable tblCliente;
    private javax.swing.JTable tblClienteI;
    private javax.swing.JTabbedPane tbnClienteC;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables

}
