package sistemabiblioteca.Vista;

public class PnlLibro extends javax.swing.JPanel {

    public PnlLibro() {
        initComponents();
        initCustom();
    }

    private void initCustom() {
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgpActivo = new javax.swing.ButtonGroup();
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

        setPreferredSize(new java.awt.Dimension(662, 565));

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/guardar_claro.png"))); // NOI18N
        btnGuardar.setText("Guardar");

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/limpiar_claro.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");

        btnInactivar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/borrar_claro.png"))); // NOI18N
        btnInactivar.setText("Dar de Baja");

        lblNombreLibro.setText("Nombre Libro:");

        lblAutor.setText("Autor:");

        cmbAutor.setEditable(true);

        cmbCategoria.setEditable(true);

        lblCategoria.setText("Categoria:");

        cmbEditorial.setEditable(true);

        lblEditorial.setText("Editorial:");

        txtDescripcion.setColumns(20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(5);
        txtDescripcion.setWrapStyleWord(true);
        scpDescripcion.setViewportView(txtDescripcion);

        lblDescripcion.setText("Descripcion:");

        lblCopiasDisponibles.setText("Copias Disponibles:");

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
        rbNombreActivo.setSelected(true);
        rbNombreActivo.setText("Nombre");

        bgpActivo.add(rbAutorActivo);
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
                            .addComponent(cmbEditorial, 0, 172, Short.MAX_VALUE)))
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
                                .addGroup(pnlActivoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblCategoria)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlActivoLayout.createSequentialGroup()
                                        .addComponent(lblAutor)
                                        .addGap(6, 6, 6)))
                                .addGap(0, 78, Short.MAX_VALUE))
                            .addComponent(scpDescripcion, javax.swing.GroupLayout.DEFAULT_SIZE, 128, Short.MAX_VALUE))))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(txtLibroId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        tpnControl.addTab("LIBRO MENU", pnlActivo);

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
    }//GEN-LAST:event_txtCopiasDisponiblesKeyTyped

    private void txtCopiasIngresarKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCopiasIngresarKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCopiasIngresarKeyTyped

    private void txtBuscarActivoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarActivoKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarActivoKeyReleased

    private void tblActivoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblActivoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tblActivoMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgpActivo;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnInactivar;
    private javax.swing.JButton btnLimpiar;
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
    private javax.swing.JRadioButton rbAutorActivo;
    private javax.swing.JRadioButton rbCategoriaActivo;
    private javax.swing.JRadioButton rbNombreActivo;
    private javax.swing.JScrollPane scpActivo;
    private javax.swing.JScrollPane scpDescripcion;
    private javax.swing.JSeparator sep;
    private javax.swing.JTable tblActivo;
    private javax.swing.JTabbedPane tpnControl;
    private javax.swing.JTextField txtBuscarActivo;
    private javax.swing.JTextField txtCopiasDisponibles;
    private javax.swing.JTextField txtCopiasIngresar;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtLibroId;
    private javax.swing.JTextField txtNombreLibro;
    // End of variables declaration//GEN-END:variables
}
