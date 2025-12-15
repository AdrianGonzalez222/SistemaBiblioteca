package sistemabiblioteca.vista;

import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import sistemabiblioteca.controlador.CtrLibro;
import sistemabiblioteca.controlador.Validacion;

/**
 *
 * @author Gonzalez Astudillo Adrian Enrique
 */
public class PnlLibro extends javax.swing.JPanel {

    private final Validacion val;
    private final CtrLibro ctrLibro;

    public PnlLibro() {
        this.val = new Validacion();
        this.ctrLibro = new CtrLibro();
        initComponents();
        initCustom();
    }

    private void initCustom() {
        txtLibroId.setVisible(false);
        txtCopiasDisponibles.setEnabled(false);

        // BLOQUEAR TABLE
        tblActivo.getTableHeader().setReorderingAllowed(false);
        tblInactivo.getTableHeader().setReorderingAllowed(false);

        // TABLE ACTIVO
        tblActivo.getColumnModel().getColumn(0).setMinWidth(0);
        tblActivo.getColumnModel().getColumn(0).setMaxWidth(0);
        tblActivo.getColumnModel().getColumn(0).setWidth(0);
        tblActivo.getColumnModel().getColumn(0).setPreferredWidth(0);

        tblInactivo.getColumnModel().getColumn(0).setMinWidth(0);
        tblInactivo.getColumnModel().getColumn(0).setMaxWidth(0);
        tblInactivo.getColumnModel().getColumn(0).setWidth(0);
        tblInactivo.getColumnModel().getColumn(0).setPreferredWidth(0);

        // COMBOS
        cmbEditorial.setSelectedItem("Seleccione");
        cmbCategoria.setSelectedItem("Seleccione");
        cmbAutor.setSelectedItem("Seleccione");
    }

    protected void limpiar() {
        // RESETEAR ELEMENTOS
        txtLibroId.setText("");
        txtNombreLibro.setText("");
        txtDescripcion.setText("");
        txtCopiasDisponibles.setText("");
        txtCopiasIngresar.setText("");

        cmbEditorial.setSelectedItem("Seleccione");
        cmbCategoria.setSelectedItem("Seleccione");
        cmbAutor.setSelectedItem("Seleccione");

        txtBuscarActivo.setText("");
        rbNombreActivo.setSelected(true);
        txtBuscarInactivo.setText("");
        rbNombreInactivo.setSelected(true);

        // RESETEAR FILTRO
        TableRowSorter<DefaultTableModel> sorterOn = (TableRowSorter<DefaultTableModel>) tblActivo.getRowSorter();
        if (sorterOn != null) {
            sorterOn.setRowFilter(null); // ELIMINAR FILTRO
        }

        TableRowSorter<DefaultTableModel> sorterOff = (TableRowSorter<DefaultTableModel>) tblInactivo.getRowSorter();
        if (sorterOff != null) {
            sorterOff.setRowFilter(null); // ELIMINAR FILTRO
        }
    }

    // SETEAR 1ER PANEL DEL TPN
    protected void setTpnControl() {
        tpnControl.setSelectedIndex(0);
    }

    protected void librosActivos() {
        DefaultTableModel modelo = (DefaultTableModel) tblActivo.getModel();
        modelo.setRowCount(0); // LIMPIAR TABLA

        List<Object[]> datos = ctrLibro.listaLibros(true);
        if (datos != null) {
            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        }
    }

    protected void librosInactivos() {
        DefaultTableModel modelo = (DefaultTableModel) tblInactivo.getModel();
        modelo.setRowCount(0); // LIMPIAR TABLA

        List<Object[]> datos = ctrLibro.listaLibros(false);
        if (datos != null) {
            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        }
    }

    protected void cargarCombos() {
        List<String> autores = ctrLibro.listaAutores();
        List<String> categorias = ctrLibro.listaCategorias();
        List<String> editoriales = ctrLibro.listaEditoriales();

        DefaultComboBoxModel<String> modeloAutor = new DefaultComboBoxModel<>(autores.toArray(new String[0]));
        DefaultComboBoxModel<String> modeloCategoria = new DefaultComboBoxModel<>(categorias.toArray(new String[0]));
        DefaultComboBoxModel<String> modeloEditorial = new DefaultComboBoxModel<>(editoriales.toArray(new String[0]));

        cmbAutor.setModel(modeloAutor);
        cmbCategoria.setModel(modeloCategoria);
        cmbEditorial.setModel(modeloEditorial);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgpActivo = new javax.swing.ButtonGroup();
        bgpInactivo = new javax.swing.ButtonGroup();
        tpnControl = new javax.swing.JTabbedPane();
        pnlActivo = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnInactivar = new javax.swing.JButton();
        lblNombreLibro = new javax.swing.JLabel();
        txtNombreLibro = new javax.swing.JTextField();
        lblAutor = new javax.swing.JLabel();
        cmbAutor = new javax.swing.JComboBox<>();
        cmbCategoria = new javax.swing.JComboBox<>();
        lblCategoria = new javax.swing.JLabel();
        cmbEditorial = new javax.swing.JComboBox<>();
        lblEditorial = new javax.swing.JLabel();
        scpDescripcion = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        lblDescripcion = new javax.swing.JLabel();
        lblCopiasDisponibles = new javax.swing.JLabel();
        lblCopiasIngresar = new javax.swing.JLabel();
        txtCopiasDisponibles = new javax.swing.JTextField();
        txtCopiasIngresar = new javax.swing.JTextField();
        txtLibroId = new javax.swing.JTextField();
        sep = new javax.swing.JSeparator();
        rbNombreActivo = new javax.swing.JRadioButton();
        rbAutorActivo = new javax.swing.JRadioButton();
        txtBuscarActivo = new javax.swing.JTextField();
        scpActivo = new javax.swing.JScrollPane();
        tblActivo = new javax.swing.JTable();
        rbCategoriaActivo = new javax.swing.JRadioButton();
        pnlInactivo = new javax.swing.JPanel();
        scpInactivo = new javax.swing.JScrollPane();
        tblInactivo = new javax.swing.JTable();
        txtBuscarInactivo = new javax.swing.JTextField();
        rbNombreInactivo = new javax.swing.JRadioButton();
        rbAutorInactivo = new javax.swing.JRadioButton();
        rbCategoriaInactivo = new javax.swing.JRadioButton();
        btnRestaurar = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(662, 565));

        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/guardar_claro.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/limpiar_claro.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnInactivar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnInactivar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/borrar_claro.png"))); // NOI18N
        btnInactivar.setText("Dar de Baja");
        btnInactivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInactivarActionPerformed(evt);
            }
        });

        lblNombreLibro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNombreLibro.setText("Nombre Libro:");

        txtNombreLibro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombreLibroKeyTyped(evt);
            }
        });

        lblAutor.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAutor.setText("Autor:");

        cmbAutor.setEditable(true);
        cmbAutor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        cmbAutor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cmbAutorKeyTyped(evt);
            }
        });

        cmbCategoria.setEditable(true);
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        cmbCategoria.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cmbCategoriaKeyTyped(evt);
            }
        });

        lblCategoria.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCategoria.setText("Categoria:");

        cmbEditorial.setEditable(true);
        cmbEditorial.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione" }));
        cmbEditorial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cmbEditorialKeyTyped(evt);
            }
        });

        lblEditorial.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEditorial.setText("Editorial:");

        txtDescripcion.setColumns(20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(5);
        txtDescripcion.setWrapStyleWord(true);
        scpDescripcion.setViewportView(txtDescripcion);

        lblDescripcion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDescripcion.setText("Descripcion:");

        lblCopiasDisponibles.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCopiasDisponibles.setText("Copias Disponibles:");

        lblCopiasIngresar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCopiasIngresar.setText("Copias a Ingresar:");

        txtCopiasDisponibles.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCopiasDisponiblesKeyTyped(evt);
            }
        });

        txtCopiasIngresar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCopiasIngresarKeyTyped(evt);
            }
        });

        bgpActivo.add(rbNombreActivo);
        rbNombreActivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        rbNombreActivo.setSelected(true);
        rbNombreActivo.setText("Nombre");

        bgpActivo.add(rbAutorActivo);
        rbAutorActivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        rbAutorActivo.setText("Autor");

        txtBuscarActivo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarActivoKeyReleased(evt);
            }
        });

        tblActivo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NOMBRE", "DESCRIPCION", "AUTOR", "EDITORIAL", "CATEGORIA", "COPIAS"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblActivo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblActivoMouseClicked(evt);
            }
        });
        scpActivo.setViewportView(tblActivo);

        bgpActivo.add(rbCategoriaActivo);
        rbCategoriaActivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        rbCategoriaActivo.setText("Categoria");

        javax.swing.GroupLayout pnlActivoLayout = new javax.swing.GroupLayout(pnlActivo);
        pnlActivo.setLayout(pnlActivoLayout);
        pnlActivoLayout.setHorizontalGroup(
            pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlActivoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtLibroId, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(sep, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlActivoLayout.createSequentialGroup()
                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlActivoLayout.createSequentialGroup()
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNombreLibro)
                            .addComponent(txtNombreLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlActivoLayout.createSequentialGroup()
                                .addComponent(lblEditorial)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(cmbEditorial, 0, 184, Short.MAX_VALUE)))
                    .addGroup(pnlActivoLayout.createSequentialGroup()
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblCategoria))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbAutor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnlActivoLayout.createSequentialGroup()
                                .addComponent(lblAutor)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(pnlActivoLayout.createSequentialGroup()
                        .addComponent(btnLimpiar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGuardar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlActivoLayout.createSequentialGroup()
                                .addComponent(lblCopiasIngresar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCopiasIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlActivoLayout.createSequentialGroup()
                                .addComponent(lblCopiasDisponibles)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCopiasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDescripcion)
                    .addComponent(scpDescripcion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(pnlActivoLayout.createSequentialGroup()
                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlActivoLayout.createSequentialGroup()
                        .addComponent(rbNombreActivo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(rbAutorActivo)
                        .addGap(36, 36, 36)
                        .addComponent(rbCategoriaActivo))
                    .addComponent(txtBuscarActivo, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnInactivar)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(scpActivo)
        );
        pnlActivoLayout.setVerticalGroup(
            pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlActivoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlActivoLayout.createSequentialGroup()
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlActivoLayout.createSequentialGroup()
                                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtCopiasDisponibles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblCopiasDisponibles))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtCopiasIngresar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblCopiasIngresar)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlActivoLayout.createSequentialGroup()
                                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnLimpiar)
                                    .addComponent(btnGuardar))
                                .addGap(6, 6, 6))))
                    .addGroup(pnlActivoLayout.createSequentialGroup()
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDescripcion)
                            .addComponent(lblEditorial)
                            .addComponent(lblNombreLibro))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlActivoLayout.createSequentialGroup()
                                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cmbEditorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNombreLibro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblAutor)
                                    .addComponent(lblCategoria))
                                .addGap(6, 76, Short.MAX_VALUE))
                            .addComponent(scpDescripcion))))
                .addGap(12, 12, 12)
                .addComponent(sep, javax.swing.GroupLayout.PREFERRED_SIZE, 11, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbNombreActivo)
                    .addComponent(rbAutorActivo)
                    .addComponent(rbCategoriaActivo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarActivo, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInactivar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpActivo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(txtLibroId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        tpnControl.addTab("LIBRO MENU", pnlActivo);

        tblInactivo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "NOMBRE", "DESCRIPCION", "AUTOR", "EDITORIAL", "CATEGORIA", "COPIAS"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scpInactivo.setViewportView(tblInactivo);

        txtBuscarInactivo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarInactivoKeyReleased(evt);
            }
        });

        bgpInactivo.add(rbNombreInactivo);
        rbNombreInactivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        rbNombreInactivo.setSelected(true);
        rbNombreInactivo.setText("Nombre");

        bgpInactivo.add(rbAutorInactivo);
        rbAutorInactivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        rbAutorInactivo.setText("Autor");

        bgpInactivo.add(rbCategoriaInactivo);
        rbCategoriaInactivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        rbCategoriaInactivo.setText("Categoria");

        btnRestaurar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRestaurar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/restaurar_claro.png"))); // NOI18N
        btnRestaurar.setText("Restaurar");
        btnRestaurar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRestaurarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlInactivoLayout = new javax.swing.GroupLayout(pnlInactivo);
        pnlInactivo.setLayout(pnlInactivoLayout);
        pnlInactivoLayout.setHorizontalGroup(
            pnlInactivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInactivoLayout.createSequentialGroup()
                .addGroup(pnlInactivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlInactivoLayout.createSequentialGroup()
                        .addComponent(rbNombreInactivo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(rbAutorInactivo)
                        .addGap(36, 36, 36)
                        .addComponent(rbCategoriaInactivo))
                    .addComponent(txtBuscarInactivo, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRestaurar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(scpInactivo, javax.swing.GroupLayout.DEFAULT_SIZE, 674, Short.MAX_VALUE)
        );
        pnlInactivoLayout.setVerticalGroup(
            pnlInactivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInactivoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInactivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbNombreInactivo)
                    .addComponent(rbAutorInactivo)
                    .addComponent(rbCategoriaInactivo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlInactivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscarInactivo, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRestaurar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scpInactivo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(230, Short.MAX_VALUE))
        );

        tpnControl.addTab("PAPELERA", pnlInactivo);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tpnControl)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tpnControl)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtCopiasDisponiblesKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCopiasDisponiblesKeyTyped
        // TODO add your handling code here:
        val.validarNumero(evt);
    }//GEN-LAST:event_txtCopiasDisponiblesKeyTyped

    private void txtCopiasIngresarKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCopiasIngresarKeyTyped
        // TODO add your handling code here:
        val.validarNumero(evt);
    }//GEN-LAST:event_txtCopiasIngresarKeyTyped

    private void txtBuscarActivoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarActivoKeyReleased
        // TODO add your handling code here:
        String buscar = txtBuscarActivo.getText().trim();
        DefaultTableModel model = (DefaultTableModel) tblActivo.getModel();
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tblActivo.getRowSorter();

        if (sorter == null) {
            sorter = new TableRowSorter<>(model);
            tblActivo.setRowSorter(sorter);
        }

        if (buscar.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            try {
                int colBuscar;
                if (rbNombreActivo.isSelected()) {
                    colBuscar = 1; // NOMBRE
                } else if (rbAutorActivo.isSelected()) {
                    colBuscar = 3; // AUTOR
                } else {
                    colBuscar = 5; // CATEGORIA
                }

                RowFilter<DefaultTableModel, Object> rf = RowFilter.regexFilter("(?i)" + buscar, colBuscar); // (?i) IGNORAR MAYUS Y MINUS
                sorter.setRowFilter(rf);
            } catch (java.util.regex.PatternSyntaxException e) {
                System.err.println("ERROR DE BUSQUEDA --> " + e.getMessage());
                sorter.setRowFilter(null);
            }
        }
    }//GEN-LAST:event_txtBuscarActivoKeyReleased

    private void tblActivoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblActivoMouseClicked
        // TODO add your handling code here:
        int fila = tblActivo.getSelectedRow();
        if (fila == -1) {
            return;
        }

        DefaultTableModel modelo = (DefaultTableModel) tblActivo.getModel();
        java.util.function.Function<Object, String> obtenerValorSeguro = (Object valor) -> {
            return (valor != null) ? valor.toString() : "";
        };

        try {
            String id = obtenerValorSeguro.apply(modelo.getValueAt(fila, 0));
            txtLibroId.setText(id);

            String nombre = obtenerValorSeguro.apply(modelo.getValueAt(fila, 1));
            txtNombreLibro.setText(nombre);

            String descripcion = obtenerValorSeguro.apply(modelo.getValueAt(fila, 2));
            txtDescripcion.setText(descripcion);

            String autor = obtenerValorSeguro.apply(modelo.getValueAt(fila, 3));
            cmbAutor.setSelectedItem(autor);

            String editorial = obtenerValorSeguro.apply(modelo.getValueAt(fila, 4));
            cmbEditorial.setSelectedItem(editorial);

            String categoria = obtenerValorSeguro.apply(modelo.getValueAt(fila, 5));
            cmbCategoria.setSelectedItem(categoria);

            String copias = obtenerValorSeguro.apply(modelo.getValueAt(fila, 6));
            txtCopiasDisponibles.setText(copias);

            txtCopiasIngresar.setText("0");
        } catch (Exception e) {
            System.err.println("ERROR AL SELECCIONAR FILA --> " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_tblActivoMouseClicked

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        String msj;
        String id = txtLibroId.getText().trim();
        String nombre = txtNombreLibro.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String autor = (String) cmbAutor.getSelectedItem();
        String editorial = (String) cmbEditorial.getSelectedItem();
        String categoria = (String) cmbCategoria.getSelectedItem();
        String copiasIngresar = txtCopiasIngresar.getText().trim();
        String copiasDisponibles = txtCopiasDisponibles.getText().trim();

        if (id.isEmpty()) {
            msj = ctrLibro.guardarLibro(nombre, descripcion, autor, editorial, categoria, copiasIngresar); // INSERT
        } else {
            msj = ctrLibro.actualizarLibro(id, nombre, descripcion, autor, editorial, categoria, copiasIngresar, copiasDisponibles); // UPDATE
        }

        if (msj.contains("ERROR")) {
            JOptionPane.showMessageDialog(this, msj, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, msj, "Exito", JOptionPane.INFORMATION_MESSAGE);
            librosActivos();
            cargarCombos();
            limpiar();
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void txtNombreLibroKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreLibroKeyTyped
        // TODO add your handling code here:
        val.validarLongitud(evt, 350);
    }//GEN-LAST:event_txtNombreLibroKeyTyped

    private void cmbEditorialKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbEditorialKeyTyped
        // TODO add your handling code here:
        val.validarLongitud(evt, 350);
    }//GEN-LAST:event_cmbEditorialKeyTyped

    private void cmbCategoriaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbCategoriaKeyTyped
        // TODO add your handling code here:
        val.validarLongitud(evt, 250);
    }//GEN-LAST:event_cmbCategoriaKeyTyped

    private void cmbAutorKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cmbAutorKeyTyped
        // TODO add your handling code here:
        val.validarLongitud(evt, 350);
    }//GEN-LAST:event_cmbAutorKeyTyped

    private void btnInactivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInactivarActionPerformed
        // TODO add your handling code here:
        String id = txtLibroId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "SELECCIONE UNA FILA PARA DAR DE BAJA", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "DESEA DAR DE BAJA ESTE LIBRO?",
                "Aviso",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        String msj = ctrLibro.actualizarEstadoLibro(id, false);
        if (msj.contains("ERROR")) {
            JOptionPane.showMessageDialog(this, msj, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, msj, "Exito", JOptionPane.INFORMATION_MESSAGE);
            librosActivos();
            librosInactivos();
            limpiar();
        }
    }//GEN-LAST:event_btnInactivarActionPerformed

    private void txtBuscarInactivoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarInactivoKeyReleased
        // TODO add your handling code here:
        String buscar = txtBuscarInactivo.getText().trim();
        DefaultTableModel model = (DefaultTableModel) tblInactivo.getModel();
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) tblInactivo.getRowSorter();

        if (sorter == null) {
            sorter = new TableRowSorter<>(model);
            tblInactivo.setRowSorter(sorter);
        }

        if (buscar.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            try {
                int colBuscar;
                if (rbNombreInactivo.isSelected()) {
                    colBuscar = 1; // NOMBRE
                } else if (rbAutorInactivo.isSelected()) {
                    colBuscar = 3; // AUTOR
                } else {
                    colBuscar = 5; // CATEGORIA
                }

                RowFilter<DefaultTableModel, Object> rf = RowFilter.regexFilter("(?i)" + buscar, colBuscar); // (?i) IGNORAR MAYUS Y MINUS
                sorter.setRowFilter(rf);
            } catch (java.util.regex.PatternSyntaxException e) {
                System.err.println("ERROR DE BUSQUEDA --> " + e.getMessage());
                sorter.setRowFilter(null);
            }
        }
    }//GEN-LAST:event_txtBuscarInactivoKeyReleased

    private void btnRestaurarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestaurarActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblInactivo.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "SELECCIONE UNA FILA PARA RESTAURAR", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String id = tblInactivo.getModel().getValueAt(selectedRow, 0).toString();
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "DESEA RESTAURAR ESTE LIBRO?",
                "Aviso",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        String msj = ctrLibro.actualizarEstadoLibro(id, true);
        if (msj.contains("ERROR")) {
            JOptionPane.showMessageDialog(this, msj, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, msj, "Exito", JOptionPane.INFORMATION_MESSAGE);
            librosActivos();
            librosInactivos();
            limpiar();
        }
    }//GEN-LAST:event_btnRestaurarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgpActivo;
    private javax.swing.ButtonGroup bgpInactivo;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnInactivar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRestaurar;
    private javax.swing.JComboBox<String> cmbAutor;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JComboBox<String> cmbEditorial;
    private javax.swing.JLabel lblAutor;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblCopiasDisponibles;
    private javax.swing.JLabel lblCopiasIngresar;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblEditorial;
    private javax.swing.JLabel lblNombreLibro;
    private javax.swing.JPanel pnlActivo;
    private javax.swing.JPanel pnlInactivo;
    private javax.swing.JRadioButton rbAutorActivo;
    private javax.swing.JRadioButton rbAutorInactivo;
    private javax.swing.JRadioButton rbCategoriaActivo;
    private javax.swing.JRadioButton rbCategoriaInactivo;
    private javax.swing.JRadioButton rbNombreActivo;
    private javax.swing.JRadioButton rbNombreInactivo;
    private javax.swing.JScrollPane scpActivo;
    private javax.swing.JScrollPane scpDescripcion;
    private javax.swing.JScrollPane scpInactivo;
    private javax.swing.JSeparator sep;
    private javax.swing.JTable tblActivo;
    private javax.swing.JTable tblInactivo;
    private javax.swing.JTabbedPane tpnControl;
    private javax.swing.JTextField txtBuscarActivo;
    private javax.swing.JTextField txtBuscarInactivo;
    private javax.swing.JTextField txtCopiasDisponibles;
    private javax.swing.JTextField txtCopiasIngresar;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtLibroId;
    private javax.swing.JTextField txtNombreLibro;
    // End of variables declaration//GEN-END:variables
}
