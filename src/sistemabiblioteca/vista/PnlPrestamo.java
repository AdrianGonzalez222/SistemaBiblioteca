package sistemabiblioteca.vista;

import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import sistemabiblioteca.controlador.CtrPrestamo;
import sistemabiblioteca.controlador.Validacion;

/**
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class PnlPrestamo extends javax.swing.JPanel {

    private final CtrPrestamo ctrPrestamo;
    private final Validacion val;

    public PnlPrestamo() {
        initComponents();
        this.ctrPrestamo = new CtrPrestamo();
        this.val = new Validacion();
        initCustom();
    }

    private void initCustom(){
        // Grupos de Botones
        buttonGroup1.add(rbNombreRegistrar);
        buttonGroup1.add(rbAutorRegistrar);
        rbNombreRegistrar.setSelected(true);
        
        buttonGroup2.add(rbCedulaConsultar);
        buttonGroup2.add(rbNombreConsultar);
        rbCedulaConsultar.setSelected(true);

        // Fechas
        dtcFechaVencimiento.setDateFormatString("yyyy-MM-dd");
        dtcFechaPrestamo.setDateFormatString("yyyy-MM-dd");
        
        // Combo Multa
        cmbMulta.removeAllItems();
        cmbMulta.addItem("NO APLICA");
        cmbMulta.addItem("MULTA PREPARADA");
        
        
        // --- CONFIGURACIÓN DE TABLAS ---
        
        // 1. Tabla de Libros Disponibles (Con ID oculto)
        tblLibro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "NOMBRE LIBRO", "AUTOR", "EDITORIAL", "CATEGORIA", "COPIAS"}
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        });
        ocultarColumnaID(tblLibro);

        // 2. Tabla de Carrito (Con ID oculto y mismos campos)
        tblLibroPrestar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "NOMBRE LIBRO", "AUTOR", "EDITORIAL", "CATEGORIA", "CANTIDAD"}
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        });
        ocultarColumnaID(tblLibroPrestar);
        
        // 3. Tabla de Préstamos (Pendientes)
        ocultarColumnaID(tblClientes);
    }
    
    
    private void ocultarColumnaID(javax.swing.JTable tabla) {
        if (tabla.getColumnModel().getColumnCount() > 0) {
            tabla.getColumnModel().getColumn(0).setMinWidth(0);
            tabla.getColumnModel().getColumn(0).setMaxWidth(0);
            tabla.getColumnModel().getColumn(0).setPreferredWidth(0);
        }
        tabla.getTableHeader().setReorderingAllowed(false);
    }

    public void cargarDatosIniciales() {
        limpiarFormularioRegistro();
        limpiarFormularioConsulta();

        // Cargar Clientes Reales
        cmbClientes.setModel(ctrPrestamo.comboClientes());
        
        // Cargar Libros Reales
        DefaultTableModel modeloLibros = (DefaultTableModel) tblLibro.getModel();
        modeloLibros.setRowCount(0);
        Object[][] libros = ctrPrestamo.listaLibrosDisponibles();
        for (Object[] fila : libros) modeloLibros.addRow(fila);
        
        // Cargar Préstamos Reales
        DefaultTableModel modeloPrestamos = (DefaultTableModel) tblClientes.getModel();
        modeloPrestamos.setRowCount(0);
        Object[][] prestamos = ctrPrestamo.listaPrestamos("PENDIENTE");
        for (Object[] fila : prestamos) modeloPrestamos.addRow(fila);
    }
    
    private void limpiarFormularioRegistro() {
        if (cmbClientes.getItemCount() > 0) cmbClientes.setSelectedIndex(0);
        dtcFechaVencimiento.setDate(null);
        txtBuscar.setText("");
        ((DefaultTableModel) tblLibroPrestar.getModel()).setRowCount(0);
    }

    private void limpiarFormularioConsulta() {
        txtBusqueda.setText("");
        dtcFechaPrestamo.setDate(null);
        if (cmbMulta.getItemCount() > 0) cmbMulta.setSelectedIndex(0);
        ((DefaultTableModel) tblLibrosConsultar.getModel()).setRowCount(0);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        tbpBackGround = new javax.swing.JTabbedPane();
        pnlRegistraPrestamo = new javax.swing.JPanel();
        lblFechaVen = new javax.swing.JLabel();
        lblModuloLibro = new javax.swing.JLabel();
        cmbClientes = new javax.swing.JComboBox<>();
        lblCliente = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLibro = new javax.swing.JTable();
        btnAgregarLibro = new javax.swing.JButton();
        txtBuscar = new javax.swing.JTextField();
        rbNombreRegistrar = new javax.swing.JRadioButton();
        rbAutorRegistrar = new javax.swing.JRadioButton();
        dtcFechaVencimiento = new com.toedter.calendar.JDateChooser();
        lblLibroPrestar = new javax.swing.JLabel();
        btnQuitarLibro = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblLibroPrestar = new javax.swing.JTable();
        lblLibroDis = new javax.swing.JLabel();
        btnLimpiar = new javax.swing.JButton();
        btnRegistrarPrestamo = new javax.swing.JButton();
        pnlConsultaPrestamo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        rbCedulaConsultar = new javax.swing.JRadioButton();
        rbNombreConsultar = new javax.swing.JRadioButton();
        txtBusqueda = new javax.swing.JTextField();
        lblFechaPrestamo = new javax.swing.JLabel();
        dtcFechaPrestamo = new com.toedter.calendar.JDateChooser();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        lblMulta = new javax.swing.JLabel();
        cmbMulta = new javax.swing.JComboBox<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblLibrosConsultar = new javax.swing.JTable();
        btnFinalizarPrestamo = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(662, 565));

        tbpBackGround.setPreferredSize(new java.awt.Dimension(662, 748));

        lblFechaVen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaVen.setText("Fecha Vencimiento:");

        lblModuloLibro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblModuloLibro.setText("Modulo de Libro");

        cmbClientes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione", " " }));

        lblCliente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCliente.setText("Cliente:");

        tblLibro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NOMBRE LIBRO", "AUTOR", "EDITORIAL", "CATEGORIA", "CANT DISPONIBLE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblLibro);

        btnAgregarLibro.setText("Agregar");

        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        rbNombreRegistrar.setText("Nombre");

        rbAutorRegistrar.setText("Autor");

        lblLibroPrestar.setText("LIBROS A PRESTAR");

        btnQuitarLibro.setText("Quitar Libro");

        tblLibroPrestar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NOMBRE LIBRO", "AUTOR", "EDITORIAL", "CATEGORIA", "CANT COPIA"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblLibroPrestar);

        lblLibroDis.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblLibroDis.setText("Libros Disponibles");

        btnLimpiar.setText("Limpiar");

        btnRegistrarPrestamo.setText("Registrar Prestamo");

        javax.swing.GroupLayout pnlRegistraPrestamoLayout = new javax.swing.GroupLayout(pnlRegistraPrestamo);
        pnlRegistraPrestamo.setLayout(pnlRegistraPrestamoLayout);
        pnlRegistraPrestamoLayout.setHorizontalGroup(
            pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblLibroDis, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                        .addComponent(lblLibroPrestar)
                        .addGap(30, 30, 30)
                        .addComponent(btnQuitarLibro))
                    .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRegistrarPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 590, Short.MAX_VALUE)
                    .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                        .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                                        .addComponent(rbNombreRegistrar)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rbAutorRegistrar)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(txtBuscar))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAgregarLibro))
                            .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblFechaVen, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                            .addComponent(dtcFechaVencimiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(32, Short.MAX_VALUE))
            .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                    .addGap(44, 44, 44)
                    .addComponent(lblModuloLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(466, Short.MAX_VALUE)))
        );
        pnlRegistraPrestamoLayout.setVerticalGroup(
            pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                        .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFechaVen, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCliente))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbClientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(dtcFechaVencimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblLibroDis)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbNombreRegistrar)
                    .addComponent(rbAutorRegistrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregarLibro))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLibroPrestar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarLibro))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpiar)
                    .addComponent(btnRegistrarPrestamo))
                .addContainerGap(60, Short.MAX_VALUE))
            .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                    .addGap(10, 10, 10)
                    .addComponent(lblModuloLibro)
                    .addContainerGap(500, Short.MAX_VALUE)))
        );

        tbpBackGround.addTab("REGISTRAR PRESTAMO", pnlRegistraPrestamo);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Modulo de Prestamo");

        rbCedulaConsultar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rbCedulaConsultar.setText("Cédula");

        rbNombreConsultar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rbNombreConsultar.setText("Nombre");

        lblFechaPrestamo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaPrestamo.setText("Fecha de Prestamo");

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Cedula", "Cliente", "Fecha_Prestamo", "Fecha_Vencimiento", "Fecha_Devolucion", "Estado", "Multa"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblClientes);

        lblMulta.setText("Multa:");

        cmbMulta.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));

        tblLibrosConsultar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "NOMBRE LIBRO", "AUTOR", "EDITORIAL", "CATEGORIA", "CANT COPIA"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane4.setViewportView(tblLibrosConsultar);

        btnFinalizarPrestamo.setText("FINALIZAR PRESTAMO");

        javax.swing.GroupLayout pnlConsultaPrestamoLayout = new javax.swing.GroupLayout(pnlConsultaPrestamo);
        pnlConsultaPrestamo.setLayout(pnlConsultaPrestamoLayout);
        pnlConsultaPrestamoLayout.setHorizontalGroup(
            pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(lblMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                                    .addComponent(rbCedulaConsultar)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(rbNombreConsultar)
                                    .addGap(422, 422, 422))
                                .addComponent(btnFinalizarPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(59, Short.MAX_VALUE))
            .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 594, Short.MAX_VALUE)
                    .addComponent(jScrollPane4)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlConsultaPrestamoLayout.createSequentialGroup()
                        .addComponent(txtBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dtcFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlConsultaPrestamoLayout.setVerticalGroup(
            pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                        .addComponent(lblFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(dtcFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                        .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbCedulaConsultar)
                            .addComponent(rbNombreConsultar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbMulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnFinalizarPrestamo)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        tbpBackGround.addTab("CONSULTAR PRESTAMO", pnlConsultaPrestamo);
        pnlConsultaPrestamo.getAccessibleContext().setAccessibleDescription("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tbpBackGround, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tbpBackGround, javax.swing.GroupLayout.DEFAULT_SIZE, 565, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyReleased
        String texto = txtBuscar.getText().trim();
        DefaultTableModel modelo = (DefaultTableModel) tblLibro.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);
        tblLibro.setRowSorter(sorter);
        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            // 1:Nombre, 2:Autor
            int columnaBuscar = rbNombreRegistrar.isSelected() ? 1 : 2;
            try {
                // Explicación del filtro: "^(?i)"
                // ^    -> Busca desde el inicio de la palabra (ej: "Ma" encuentra "Maria" pero no "Omar")
                // (?i) -> Ignora mayúsculas y minúsculas (ej: "a" encuentra "A")
                RowFilter<DefaultTableModel, Object> filtro = RowFilter.regexFilter("^(?i)" + texto, columnaBuscar);
                sorter.setRowFilter(filtro);
            } catch (java.util.regex.PatternSyntaxException e) {
                // Si hay caracteres inválidos, no filtramos nada para evitar errores
                sorter.setRowFilter(null);
            }        
        }
    }//GEN-LAST:event_txtBuscarKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarLibro;
    private javax.swing.JButton btnFinalizarPrestamo;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnQuitarLibro;
    private javax.swing.JButton btnRegistrarPrestamo;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.JComboBox<String> cmbClientes;
    private javax.swing.JComboBox<String> cmbMulta;
    private com.toedter.calendar.JDateChooser dtcFechaPrestamo;
    private com.toedter.calendar.JDateChooser dtcFechaVencimiento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblFechaPrestamo;
    private javax.swing.JLabel lblFechaVen;
    private javax.swing.JLabel lblLibroDis;
    private javax.swing.JLabel lblLibroPrestar;
    private javax.swing.JLabel lblModuloLibro;
    private javax.swing.JLabel lblMulta;
    private javax.swing.JPanel pnlConsultaPrestamo;
    private javax.swing.JPanel pnlRegistraPrestamo;
    private javax.swing.JRadioButton rbAutorRegistrar;
    private javax.swing.JRadioButton rbCedulaConsultar;
    private javax.swing.JRadioButton rbNombreConsultar;
    private javax.swing.JRadioButton rbNombreRegistrar;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTable tblLibro;
    private javax.swing.JTable tblLibroPrestar;
    private javax.swing.JTable tblLibrosConsultar;
    private javax.swing.JTabbedPane tbpBackGround;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtBusqueda;
    // End of variables declaration//GEN-END:variables
}
