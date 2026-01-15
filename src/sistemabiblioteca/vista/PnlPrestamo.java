package sistemabiblioteca.vista;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import sistemabiblioteca.controlador.CtrPrestamo;

/**
 * Panel de Interfaz Gráfica para la gestión de Préstamos.
 * Permite registrar nuevos préstamos (seleccionando cliente y libros)
 * y finalizar préstamos existentes.
 *
 * @author Chavez Jimenez Andres Eliceo
 */
public class PnlPrestamo extends javax.swing.JPanel {

    private final CtrPrestamo ctrPrestamo;

    public PnlPrestamo() {
        initComponents();
        this.ctrPrestamo = new CtrPrestamo();
        initCustom();
    }
    /**
     * Inicialización personalizada de componentes visuales.
     * Configura los grupos de botones, formatos de fecha, modelos de combobox
     * y la visibilidad inicial de las tablas.
     */
    private void initCustom() {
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

        dtcFechaPrestamo.setDate(new Date());
        // Combo Multa
        cmbMulta.removeAllItems();
        cmbMulta.addItem("NO APLICA");
        cmbMulta.addItem("MULTA PREPARADA");

        ocultarColumnaID(tblLibro);
        ocultarColumnaID(tblLibroPrestar);
        ocultarColumnaID(tblClientes);

        setDetallesVisible(false);
    }
    
    /**
     * Controla la visibilidad de los componentes en la pestaña de consultas.
     * Se activa cuando el usuario selecciona un préstamo de la tabla.
     *
     * @param visible true para mostrar la tabla de detalles y botón finalizar, false para ocultar.
     */
    private void setDetallesVisible(boolean visible) {
        jScrollPane4.setVisible(visible);       // Tabla de libros
        lblMulta.setVisible(visible);           // Etiqueta Multa
        cmbMulta.setVisible(visible);           // Combo Multa
        btnFinalizarPrestamo.setVisible(visible); // Botón Finalizar
    }

    /**
     * Método utilitario para ocultar la columna 0 (ID) de una JTable.
     * El ID sigue existiendo en el modelo pero no es visible para el usuario.
     *
     * @param tabla La JTable a modificar.
     */
    private void ocultarColumnaID(javax.swing.JTable tabla) {
        if (tabla.getColumnModel().getColumnCount() > 0) {
            tabla.getColumnModel().getColumn(0).setMinWidth(0);
            tabla.getColumnModel().getColumn(0).setMaxWidth(0);
            tabla.getColumnModel().getColumn(0).setPreferredWidth(0);
        }
        tabla.getTableHeader().setReorderingAllowed(false);
    }

    /**
     * Carga todos los datos iniciales necesarios desde la base de datos.
     * Llena el ComboBox de clientes, la tabla de libros disponibles y
     * la tabla de historial de préstamos.
     */
    public void cargarDatosIniciales() {
        limpiarFormularioRegistro();
        limpiarFormularioConsulta();

        // Cargar Clientes Reales
        cmbClientes.setModel(ctrPrestamo.comboClientes());

        // Cargar Libros Reales
        DefaultTableModel modeloLibros = (DefaultTableModel) tblLibro.getModel();
        modeloLibros.setRowCount(0);
        Object[][] libros = ctrPrestamo.listaLibrosDisponibles();
        for (Object[] fila : libros) {
            modeloLibros.addRow(fila);
        }

        // Cargar Préstamos Reales
        DefaultTableModel modeloPrestamos = (DefaultTableModel) tblClientes.getModel();
        modeloPrestamos.setRowCount(0);
        Object[][] prestamos = ctrPrestamo.listaPrestamos("TODOS");
        for (Object[] fila : prestamos) {
            modeloPrestamos.addRow(fila);
        }
    }

    /**
     * Restablece los campos del formulario de "Registrar Préstamo" a su estado original.
     * Limpia selección de cliente, fechas, carrito de libros y filtros.
     */
    private void limpiarFormularioRegistro() {
        // 1. Resetear Cliente
        if (cmbClientes.getItemCount() > 0) {
            cmbClientes.setSelectedIndex(0);
        }

        // 2. Resetear Fecha
        dtcFechaVencimiento.setDate(null);

        // 3. Limpiar Búsqueda
        txtBuscarLibro.setText("");

        // 4. Vaciar la tabla de "Libros a Prestar" (El carrito)
        DefaultTableModel modeloPrestar = (DefaultTableModel) tblLibroPrestar.getModel();
        modeloPrestar.setRowCount(0);

        // 5. Resetear el filtro de la tabla de libros disponibles
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tblLibro.getRowSorter();
        if (sorter != null) {
            sorter.setRowFilter(null);
        }

        // Opcional: Resetear radio buttons al default
        rbNombreRegistrar.setSelected(true);
    }

    /**
     * Limpia los filtros y selecciones en la pestaña de "Consultar Préstamo".
     */
    private void limpiarFormularioConsulta() {
        txtBuscarCliente.setText("");
        dtcFechaPrestamo.setDate(null);
        if (cmbMulta.getItemCount() > 0) {
            cmbMulta.setSelectedIndex(0);
        }

        ((DefaultTableModel) tblLibrosConsultar.getModel()).setRowCount(0);

        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tblClientes.getRowSorter();
        if (sorter != null) {
            sorter.setRowFilter(null);
        }

        // Ocultar componentes nuevamente
        setDetallesVisible(false);
        tblClientes.clearSelection(); // Quitar selección de la tabla principal
    }

    /**
     * Aplica un filtro de búsqueda dinámico a una tabla.
     * * @param tabla La JTable a filtrar.
     * @param txt El JTextField de donde se obtiene el texto.
     * @param columnaIndice El índice de la columna sobre la cual buscar.
     */
    private void filtrarTabla(javax.swing.JTable tabla, javax.swing.JTextField txt, int columnaIndice) {
        // 1. Obtener el modelo
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        String textoFiltro = txt.getText().trim();

        // 2. Crear o recuperar el Sorter
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tabla.getRowSorter();
        if (sorter == null) {
            sorter = new TableRowSorter<>(modelo);
            tabla.setRowSorter(sorter);
        }

        // 3. Aplicar filtro
        if (textoFiltro.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            try {
                // "^(?i)" busca al inicio, ignorando mayúsculas
                RowFilter<DefaultTableModel, Object> rf = RowFilter.regexFilter("^(?i)" + textoFiltro, columnaIndice);
                sorter.setRowFilter(rf);
            } catch (java.util.regex.PatternSyntaxException e) {
                sorter.setRowFilter(null);
            }
        }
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
        txtBuscarLibro = new javax.swing.JTextField();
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
        txtBuscarCliente = new javax.swing.JTextField();
        lblFechaPrestamo = new javax.swing.JLabel();
        dtcFechaPrestamo = new com.toedter.calendar.JDateChooser();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        lblMulta = new javax.swing.JLabel();
        cmbMulta = new javax.swing.JComboBox<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblLibrosConsultar = new javax.swing.JTable();
        btnFinalizarPrestamo = new javax.swing.JButton();
        btnAmpliar = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(662, 565));

        tbpBackGround.setPreferredSize(new java.awt.Dimension(662, 748));

        lblFechaVen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaVen.setText("Fecha Vencimiento:");

        lblModuloLibro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblModuloLibro.setText("Modulo de Prestamo");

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

        btnAgregarLibro.setText("Agregar Libro");
        btnAgregarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarLibroActionPerformed(evt);
            }
        });

        txtBuscarLibro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarLibroKeyReleased(evt);
            }
        });

        rbNombreRegistrar.setText("Nombre");

        rbAutorRegistrar.setText("Autor");

        lblLibroPrestar.setText("LIBROS A PRESTAR");

        btnQuitarLibro.setText("Quitar Libro");
        btnQuitarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarLibroActionPerformed(evt);
            }
        });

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
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnRegistrarPrestamo.setText("Registrar Prestamo");
        btnRegistrarPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPrestamoActionPerformed(evt);
            }
        });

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
                        .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblFechaVen, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                            .addComponent(dtcFechaVencimiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlRegistraPrestamoLayout.createSequentialGroup()
                        .addGroup(pnlRegistraPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlRegistraPrestamoLayout.createSequentialGroup()
                                .addComponent(rbNombreRegistrar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rbAutorRegistrar)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(txtBuscarLibro))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAgregarLibro)
                        .addGap(201, 201, 201)))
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
                    .addComponent(txtBuscarLibro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        txtBuscarCliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarClienteKeyReleased(evt);
            }
        });

        lblFechaPrestamo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaPrestamo.setText("Fecha de Vencimiento");

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Cedula", "Cliente", "Fecha_Prestamo", "Fecha_Vencimiento", "Fecha_Devolucion", "Estado", "Multa"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClientesMouseClicked(evt);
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
        btnFinalizarPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarPrestamoActionPerformed(evt);
            }
        });

        btnAmpliar.setText("Ampliar");
        btnAmpliar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAmpliarActionPerformed(evt);
            }
        });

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
                        .addComponent(txtBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                                .addComponent(dtcFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAmpliar)))))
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
                        .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(dtcFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAmpliar)))
                    .addGroup(pnlConsultaPrestamoLayout.createSequentialGroup()
                        .addGroup(pnlConsultaPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbCedulaConsultar)
                            .addComponent(rbNombreConsultar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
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

    private void txtBuscarLibroKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarLibroKeyReleased

        int columnaBuscar = rbNombreRegistrar.isSelected() ? 1 : 2;
        filtrarTabla(tblLibro, txtBuscarLibro, columnaBuscar);

    }//GEN-LAST:event_txtBuscarLibroKeyReleased

    // --- Métodos de Eventos (Lógica Principal) ---

    /**
     * Acción del botón "Agregar Libro".
     * Mueve un libro de la tabla "Disponibles" a la tabla "A Prestar" (Carrito),
     * validando el stock y evitando duplicados.
     */
    private void btnAgregarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarLibroActionPerformed
        // 1. Verificar si seleccionó un libro
        int filaSel = tblLibro.getSelectedRow();
        if (filaSel == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un libro de la lista de disponibles.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Obtener modelos y convertir índices (por el filtro)
        int filaModelo = tblLibro.convertRowIndexToModel(filaSel);
        DefaultTableModel modeloDisponibles = (DefaultTableModel) tblLibro.getModel();
        DefaultTableModel modeloPrestar = (DefaultTableModel) tblLibroPrestar.getModel();

        // 3. Obtener datos del libro seleccionado
        // Índices: 0:ID, 1:NOMBRE, 2:AUTOR, 3:EDITORIAL, 4:CATEGORIA, 5:COPIAS
        long idLibro = Long.parseLong(modeloDisponibles.getValueAt(filaModelo, 0).toString());
        String nombreLibro = modeloDisponibles.getValueAt(filaModelo, 1).toString();
        String autorLibro = modeloDisponibles.getValueAt(filaModelo, 2).toString();
        String editorial = modeloDisponibles.getValueAt(filaModelo, 3).toString();
        String categoria = modeloDisponibles.getValueAt(filaModelo, 4).toString();
        int stockActual = Integer.parseInt(modeloDisponibles.getValueAt(filaModelo, 5).toString());

        // 4. Validar Stock
        if (stockActual <= 0) {
            JOptionPane.showMessageDialog(this, "No hay copias disponibles de este libro.", "Sin Stock", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 5. Validar que NO esté ya en el carrito (Restricción de 1 solo ejemplar)
        for (int i = 0; i < modeloPrestar.getRowCount(); i++) {
            long idEnCarrito = Long.parseLong(modeloPrestar.getValueAt(i, 0).toString());
            if (idEnCarrito == idLibro) {
                JOptionPane.showMessageDialog(this, "Ya has agregado este libro a la lista.\nSolo se permite un ejemplar por préstamo.", "Libro Duplicado", JOptionPane.WARNING_MESSAGE);
                return; // Salimos sin hacer nada
            }
        }

        // 6. Agregar al carrito (Cantidad siempre es 1)
        // Columnas Carrito: 0:ID, 1:NOMBRE, 2:AUTOR, 3:EDITORIAL, 4:CATEGORIA, 5:CANTIDAD
        modeloPrestar.addRow(new Object[]{idLibro, nombreLibro, autorLibro, editorial, categoria, 1});

        // 7. Restar 1 al stock visualmente
        modeloDisponibles.setValueAt(stockActual - 1, filaModelo, 5);
    }//GEN-LAST:event_btnAgregarLibroActionPerformed

    /**
     * Acción del botón "Registrar Préstamo".
     * Recopila los datos de la vista y llama al controlador para guardar la transacción.
     */
    private void btnQuitarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarLibroActionPerformed
        int filaSel = tblLibroPrestar.getSelectedRow();
        if (filaSel == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un libro de la lista 'A Prestar' para quitarlo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DefaultTableModel modeloPrestar = (DefaultTableModel) tblLibroPrestar.getModel();
        DefaultTableModel modeloDisponibles = (DefaultTableModel) tblLibro.getModel();

        // 1. Obtener ID del libro que se va a quitar
        long idLibro = Long.parseLong(modeloPrestar.getValueAt(filaSel, 0).toString());

        // 2. Eliminar la fila del carrito
        modeloPrestar.removeRow(filaSel);

        // 3. Devolver el stock a la tabla de arriba
        // Buscamos el libro en la tabla de disponibles para sumarle 1
        for (int i = 0; i < modeloDisponibles.getRowCount(); i++) {
            long idDisp = Long.parseLong(modeloDisponibles.getValueAt(i, 0).toString());
            if (idDisp == idLibro) {
                int stockActual = Integer.parseInt(modeloDisponibles.getValueAt(i, 5).toString());
                modeloDisponibles.setValueAt(stockActual + 1, i, 5);
                break;
            }
        }
    }//GEN-LAST:event_btnQuitarLibroActionPerformed

    
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // Verificar si el usuario realmente quiere limpiar
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea limpiar todos los campos del formulario?",
                "Confirmar Limpieza",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        // Si dice que SÍ, procedemos a limpiar
        if (confirmacion == JOptionPane.YES_OPTION) {
            limpiarFormularioRegistro();
        }
    }//GEN-LAST:event_btnLimpiarActionPerformed

    /**
     * Acción del botón "Registrar Préstamo".
     * Recopila los datos de la vista y llama al controlador para guardar la transacción.
     */
    private void btnRegistrarPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPrestamoActionPerformed
        // 1. Obtener Cliente seleccionado del ComboBox
        Object clienteSeleccionado = cmbClientes.getSelectedItem();
        // 2. Obtener Fecha de Vencimiento del JDateChooser
        LocalDate fechaVenc = null;
        if (dtcFechaVencimiento.getDate() != null) {
            // Convertir Date (antiguo) a LocalDate (moderno)
            fechaVenc = dtcFechaVencimiento.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        // 3. Obtener el modelo de la tabla "Carrito" (Libros a Prestar)
        DefaultTableModel modeloPrestar = (DefaultTableModel) tblLibroPrestar.getModel();
        // 4. LLAMADA AL CONTROLADOR
        // Le pasamos los datos crudos, el controlador se encarga de validar la lógica de negocio
        String msj = ctrPrestamo.registrarPrestamo(clienteSeleccionado, fechaVenc, modeloPrestar);
        // 5. Manejar la respuesta
        if (msj.contains("ERROR")) {
            // Si algo falló (validación o base de datos), mostramos error
            JOptionPane.showMessageDialog(this, msj, "Error de Registro", JOptionPane.ERROR_MESSAGE);
        } else {
            // Si fue exitoso
            JOptionPane.showMessageDialog(this, msj, "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);

            // Recargamos todo para:
            // - Limpiar el formulario
            // - Actualizar el stock en la tabla de libros disponibles
            // - Mostrar el nuevo préstamo en la tabla de consultas
            cargarDatosIniciales();

            // Opcional: Cambiar automáticamente a la pestaña de consultas para ver el préstamo creado
            tbpBackGround.setSelectedIndex(1);
        }
    }//GEN-LAST:event_btnRegistrarPrestamoActionPerformed

    private void txtBuscarClienteKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarClienteKeyReleased
        int columnaBuscar = rbCedulaConsultar.isSelected() ? 1 : 2;
        filtrarTabla(tblClientes, txtBuscarCliente, columnaBuscar);
    }//GEN-LAST:event_txtBuscarClienteKeyReleased

    /**
     * Acción del botón "Finalizar Préstamo".
     * Marca el préstamo como devuelto y gestiona la multa si aplica.
     */
    private void btnFinalizarPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarPrestamoActionPerformed
        int filaSel = tblClientes.getSelectedRow();
        if (filaSel == -1) {
            JOptionPane.showMessageDialog(this, "SELECCIONE UN PRÉSTAMO PARA FINALIZAR", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int filaModelo = tblClientes.convertRowIndexToModel(filaSel);
        String idPrestamo = tblClientes.getModel().getValueAt(filaModelo, 0).toString();
        boolean hayMulta = cmbMulta.getSelectedItem().toString().equalsIgnoreCase("MULTA PREPARADA"); // O "SI", según como llenes tu combo

        int confirm = JOptionPane.showConfirmDialog(this, "¿DESEA FINALIZAR EL PRÉSTAMO?", "Confirmar Devolución", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            String msj = ctrPrestamo.finalizarPrestamo(idPrestamo, hayMulta);

            JOptionPane.showMessageDialog(this, msj);

            if (!msj.contains("ERROR")) {
                cargarDatosIniciales();
            }
        }
    }//GEN-LAST:event_btnFinalizarPrestamoActionPerformed
    
    /**
     * Acción al hacer clic en la tabla de Préstamos (Historial).
     * Carga los detalles (libros) del préstamo seleccionado en la tabla inferior.
     */
    private void tblClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMouseClicked
        // 1. Verificar selección
        int fila = tblClientes.getSelectedRow();
        if (fila == -1) {
            return;
        }

        try {
            // --- A. OBTENER ID DEL PRÉSTAMO ---
            // (Convertimos índice visual a modelo por si hay filtros activados)
            int filaModelo = tblClientes.convertRowIndexToModel(fila);
            String idStr = tblClientes.getModel().getValueAt(filaModelo, 0).toString();
            long idPrestamo = Long.parseLong(idStr);

            // --- B. CARGAR DETALLES (LIBROS) EN LA TABLA CORRECTA ---
            // CORRECCIÓN: Usamos 'tblLibrosConsultar', no 'tblLibroPrestar'
            DefaultTableModel modeloDetalles = (DefaultTableModel) tblLibrosConsultar.getModel();
            modeloDetalles.setRowCount(0); // Limpiar tabla

            // Llamar al controlador
            Object[][] detalles = ctrPrestamo.listaDetallesPrestamo(idPrestamo);

            // Llenar tabla
            if (detalles != null) {
                for (Object[] det : detalles) {
                    modeloDetalles.addRow(det);
                }
            }

            // --- C. CARGAR FECHA EN EL CALENDARIO ---
            // Usamos la columna 4 (Fecha Vencimiento) para mostrarla en el calendario
            // Columna 4 según tu modelo: [0]ID, [1]Cedula, [2]Nombre, [3]F.Prestamo, [4]F.Vencimiento
            Object valorFecha = tblClientes.getModel().getValueAt(filaModelo, 4); 

            if (valorFecha != null) {
                java.util.Date fechaConvertida = null;
                if (valorFecha instanceof String) {
                    try {
                        fechaConvertida = java.sql.Date.valueOf(valorFecha.toString());
                    } catch (Exception e) {}
                } else if (valorFecha instanceof java.util.Date) {
                    fechaConvertida = (java.util.Date) valorFecha;
                } else if (valorFecha instanceof java.time.LocalDate) {
                    // Conversión extra por si tu modelo guarda LocalDates
                    java.time.LocalDate ld = (java.time.LocalDate) valorFecha;
                    fechaConvertida = java.sql.Date.valueOf(ld);
                }

                if (fechaConvertida != null) {
                    dtcFechaPrestamo.setDate(fechaConvertida);
                }
            }

            // --- D. HABILITAR INTERFAZ ---
            // Mostrar botones, combo de multa y la tabla de abajo
            setDetallesVisible(true);

        } catch (Exception e) {
            System.err.println("Error al cargar préstamo: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_tblClientesMouseClicked

    private void btnAmpliarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAmpliarActionPerformed
        // 1. Validar que haya una fila seleccionada
        int fila = tblClientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Primero debe seleccionar un préstamo pendiente de la tabla.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // 2. Obtener el ID del préstamo (Columna 0, aunque esté oculta)
            String idStr = tblClientes.getValueAt(fila, 0).toString();
            int idPrestamo = Integer.parseInt(idStr);

            // 3. Validar que se haya escogido una fecha en el calendario
            if (dtcFechaPrestamo.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una nueva fecha en el calendario.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 4. Convertir la fecha del JDateChooser (Date) a LocalDate (que usa tu controlador)
            java.time.LocalDate nuevaFecha = dtcFechaPrestamo.getDate().toInstant()
                    .atZone(java.time.ZoneId.systemDefault()).toLocalDate();

            // 5. Llamar al controlador para guardar
            // (Asegúrate de haber agregado el método 'ampliarPlazo' en CtrPrestamo como te indiqué antes)
            String mensaje = ctrPrestamo.ampliarPlazo(idPrestamo, nuevaFecha);

            // 6. Mostrar resultado
            if (mensaje.contains("EXITO") || mensaje.contains("CORRECTAMENTE")) {
                JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);

                // 7. Refrescar la tabla para ver el cambio
                cargarDatosIniciales(); 

                // NOTA: Al cargar datos, se pierde la selección.
                // Es normal que se oculten los botones de abajo. 
                // Limpiamos el calendario para el siguiente uso.
                dtcFechaPrestamo.setDate(null);

            } else {
                // Si hubo error (ej. fecha pasada), mostramos error y NO recargamos la tabla
                JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            System.err.println("Error al leer ID: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error general en botón ampliar: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnAmpliarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarLibro;
    private javax.swing.JButton btnAmpliar;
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
    private javax.swing.JTextField txtBuscarCliente;
    private javax.swing.JTextField txtBuscarLibro;
    // End of variables declaration//GEN-END:variables
}
