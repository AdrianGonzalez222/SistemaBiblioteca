package sistemabiblioteca.vista;

import javax.swing.JOptionPane;
import sistemabiblioteca.controlador.Validacion;
import sistemabiblioteca.controlador.CtrUsuario;

public class FrmMenu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmMenu.class.getName());
    private final Validacion val;
    private final CtrUsuario ctrUsuario;
    private PnlLibro pnlLibro;
    private PnlCliente pnlCliente;
    private PnlPrestamo pnlPrestamo;
    private PnlMulta pnlMulta;

    public FrmMenu() {
        this.val = new Validacion();
        this.ctrUsuario = new CtrUsuario();
        initComponents();
        initCustom();
        System.out.println(this.getSize());
    }

    private void initCustom() {
        // DESIGN DESCRIPCION INICIO
        txtDescripcion.setOpaque(false);
        scpDescripcion.setOpaque(false);
        scpDescripcion.getViewport().setOpaque(false);

        val.cargarIcono(this);
        val.ocultarTabPlacement(tpnMenu);

        // INSTANCIAR PANELES EXTERNOS
        pnlLibro = new PnlLibro();
        pnlCliente = new PnlCliente();
        pnlPrestamo = new PnlPrestamo();
        pnlMulta = new PnlMulta();

        // AGG PANELES
        tpnMenu.addTab("LIBRO", pnlLibro);
        tpnMenu.addTab("CLIENTE", pnlCliente);
        tpnMenu.addTab("PRESTAMO", pnlPrestamo);
        tpnMenu.addTab("MULTA", pnlMulta);

        txtUserId.setVisible(false);
    }

    // SET COMPONENTES
    protected void setLblBienvenido(String lbl) {
        lblBienvenido.setText(lbl);
    }

    protected void setTxtUserId(String id) {
        txtUserId.setText(id);
    }
    
    protected void setTxtUser(String username) {
        txtUsername.setText(username);
    }

    protected void setTxtPass(String pass) {
        txtPassword.setText(pass);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgpMenu = new javax.swing.ButtonGroup();
        pnlMenu = new javax.swing.JPanel();
        lblIcono = new javax.swing.JLabel();
        lblMenu = new javax.swing.JLabel();
        tgbInicio = new javax.swing.JToggleButton();
        tgbCliente = new javax.swing.JToggleButton();
        tgbLibro = new javax.swing.JToggleButton();
        tgbPrestamo = new javax.swing.JToggleButton();
        tgbTema = new javax.swing.JToggleButton();
        tgbMulta = new javax.swing.JToggleButton();
        tgbUsuario = new javax.swing.JToggleButton();
        tpnMenu = new javax.swing.JTabbedPane();
        pnlInicio = new javax.swing.JPanel();
        scpDescripcion = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        lblBienvenido = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblImg = new javax.swing.JLabel();
        pnlUsuario = new javax.swing.JPanel();
        lblUsername = new javax.swing.JLabel();
        lblPassword = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();
        tgbEye = new javax.swing.JToggleButton();
        txtUserId = new javax.swing.JTextField();
        lblTitulo1 = new javax.swing.JLabel();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Sistema Biblioteca");
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        pnlMenu.setBackground(new java.awt.Color(122, 0, 51));

        lblIcono.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/libro_icono.png"))); // NOI18N

        lblMenu.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMenu.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu.setText("MENU");

        bgpMenu.add(tgbInicio);
        tgbInicio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tgbInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/inicio_claro.png"))); // NOI18N
        tgbInicio.setText("Inicio");
        tgbInicio.setToolTipText("Inicio");
        tgbInicio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tgbInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbInicioActionPerformed(evt);
            }
        });

        bgpMenu.add(tgbCliente);
        tgbCliente.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tgbCliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/cliente_claro.png"))); // NOI18N
        tgbCliente.setText("Cliente");
        tgbCliente.setToolTipText("Cliente");
        tgbCliente.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tgbCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbClienteActionPerformed(evt);
            }
        });

        bgpMenu.add(tgbLibro);
        tgbLibro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tgbLibro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/libro_claro.png"))); // NOI18N
        tgbLibro.setText("Libro");
        tgbLibro.setToolTipText("Libro");
        tgbLibro.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tgbLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbLibroActionPerformed(evt);
            }
        });

        bgpMenu.add(tgbPrestamo);
        tgbPrestamo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tgbPrestamo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/prestamo_claro.png"))); // NOI18N
        tgbPrestamo.setText("Prestamo");
        tgbPrestamo.setToolTipText("Prestamo");
        tgbPrestamo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tgbPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbPrestamoActionPerformed(evt);
            }
        });

        tgbTema.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/tema_claro.png"))); // NOI18N
        tgbTema.setToolTipText("Tema");
        tgbTema.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbTemaActionPerformed(evt);
            }
        });

        bgpMenu.add(tgbMulta);
        tgbMulta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tgbMulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/multa_claro.png"))); // NOI18N
        tgbMulta.setText("Multa");
        tgbMulta.setToolTipText("Multa");
        tgbMulta.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tgbMulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbMultaActionPerformed(evt);
            }
        });

        tgbUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/recursos/img/username_claro.png"))); // NOI18N
        tgbUsuario.setToolTipText("Tema");
        tgbUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbUsuarioActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(lblMenu)
                .addContainerGap(73, Short.MAX_VALUE))
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMenuLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(tgbTema, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(tgbUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlMenuLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(lblIcono)))
                .addGap(0, 44, Short.MAX_VALUE))
            .addComponent(tgbInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tgbCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tgbLibro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tgbPrestamo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tgbMulta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblIcono)
                .addGap(18, 18, 18)
                .addComponent(lblMenu)
                .addGap(88, 88, 88)
                .addComponent(tgbInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tgbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tgbLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tgbPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tgbMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(148, 148, 148)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tgbTema, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tgbUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        scpDescripcion.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        txtDescripcion.setEditable(false);
        txtDescripcion.setColumns(20);
        txtDescripcion.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(5);
        txtDescripcion.setText("Controle y administre de forma optima y fácil el flujo de prestamos y devoluciones de libros.\n\nEl sistema de gestión bibliotecaria está diseñada para automatizar los procesos internos de una biblioteca, ofreciendo una interfaz intuitiva para la administración de clientes y recursos. \n\nEl sistema estará compuesto por 4 módulos principales que son: \n\n- Módulo de clientes \n\n- Módulo de libros \n\n- Módulo de préstamos \n\n- Módulo de multas \n");
        txtDescripcion.setWrapStyleWord(true);
        scpDescripcion.setViewportView(txtDescripcion);

        lblBienvenido.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lblBienvenido.setText("Bienvenido");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        lblTitulo.setText("SISTEMA DE GESTION BIBLIOTECARIA (SGB)");

        lblImg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/recursos/img/img_inicio.png"))); // NOI18N

        javax.swing.GroupLayout pnlInicioLayout = new javax.swing.GroupLayout(pnlInicio);
        pnlInicio.setLayout(pnlInicioLayout);
        pnlInicioLayout.setHorizontalGroup(
            pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInicioLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlInicioLayout.createSequentialGroup()
                        .addComponent(scpDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblImg))
                    .addGroup(pnlInicioLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblBienvenido)))
                .addGap(0, 20, Short.MAX_VALUE))
            .addGroup(pnlInicioLayout.createSequentialGroup()
                .addGap(132, 132, 132)
                .addComponent(lblTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlInicioLayout.setVerticalGroup(
            pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInicioLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblTitulo)
                .addGap(41, 41, 41)
                .addComponent(lblBienvenido)
                .addGroup(pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlInicioLayout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(scpDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlInicioLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(lblImg)))
                .addContainerGap(83, Short.MAX_VALUE))
        );

        tpnMenu.addTab("INICIO", pnlInicio);

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUsername.setText("Username:");

        lblPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPassword.setText("Password:");

        txtUsername.setEditable(false);

        tgbEye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/recursos/img/eye_off_claro.png"))); // NOI18N
        tgbEye.setToolTipText("Tema");
        tgbEye.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tgbEyeActionPerformed(evt);
            }
        });

        lblTitulo1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        lblTitulo1.setText("MODULO DE USUARIO");

        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sistemabiblioteca/Recursos/img/guardar_claro.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlUsuarioLayout = new javax.swing.GroupLayout(pnlUsuario);
        pnlUsuario.setLayout(pnlUsuarioLayout);
        pnlUsuarioLayout.setHorizontalGroup(
            pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsuarioLayout.createSequentialGroup()
                .addGroup(pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUsuarioLayout.createSequentialGroup()
                        .addGap(221, 221, 221)
                        .addComponent(lblTitulo1))
                    .addGroup(pnlUsuarioLayout.createSequentialGroup()
                        .addGap(154, 154, 154)
                        .addGroup(pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblPassword)
                            .addComponent(lblUsername))
                        .addGap(18, 18, 18)
                        .addGroup(pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlUsuarioLayout.createSequentialGroup()
                                .addGroup(pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlUsuarioLayout.createSequentialGroup()
                                        .addGap(35, 35, 35)
                                        .addComponent(btnGuardar)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tgbEye)))))
                .addContainerGap(177, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUsuarioLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(txtUserId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );
        pnlUsuarioLayout.setVerticalGroup(
            pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsuarioLayout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(lblTitulo1)
                .addGap(70, 70, 70)
                .addGroup(pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsername))
                .addGap(51, 51, 51)
                .addGroup(pnlUsuarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tgbEye, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(56, 56, 56)
                .addComponent(btnGuardar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 176, Short.MAX_VALUE)
                .addComponent(txtUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        tpnMenu.addTab("USUARIO", pnlUsuario);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tpnMenu))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tpnMenu)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        val.salirApp();
    }//GEN-LAST:event_formWindowClosing

    private void tgbTemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbTemaActionPerformed
        // TODO add your handling code here:
        val.cambiarTema(tgbTema);
        val.ocultarTabPlacement(tpnMenu);
    }//GEN-LAST:event_tgbTemaActionPerformed

    private void tgbPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbPrestamoActionPerformed
        int prestamoIndex = tpnMenu.indexOfTab("PRESTAMO");
        if (prestamoIndex != -1) {
            tpnMenu.setSelectedIndex(prestamoIndex);
            pnlPrestamo.cargarDatosIniciales();
        } else {
            JOptionPane.showMessageDialog(this, "Vista de Préstamo no encontrada", "Error Panel", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tgbPrestamoActionPerformed

    private void tgbLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbLibroActionPerformed
        // TODO add your handling code here:
        int libroIndex = tpnMenu.indexOfTab("LIBRO");
        if (libroIndex != -1) {
            tpnMenu.setSelectedIndex(libroIndex);
            pnlLibro.setTpnControl(); // MENU LIBRO
            pnlLibro.librosActivos();
            pnlLibro.librosInactivos();
            pnlLibro.cargarCombos();
            pnlLibro.limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "Vista de Libro no encontrada", "Error Panel", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tgbLibroActionPerformed

    private void tgbClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbClienteActionPerformed
        // TODO add your handling code here:
        int clienteindex = tpnMenu.indexOfTab("CLIENTE");
        if (clienteindex != -1) {
            tpnMenu.setSelectedIndex(clienteindex);
            pnlCliente.setTpnC();
        } else {
            JOptionPane.showMessageDialog(this, "Vista de Inicio no encontrada", "Error Panel", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tgbClienteActionPerformed

    private void tgbInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbInicioActionPerformed
        // TODO add your handling code here:
        int inicioIndex = tpnMenu.indexOfTab("INICIO");

        if (inicioIndex != -1) {
            tpnMenu.setSelectedIndex(inicioIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Vista de Inicio no encontrada", "Error Panel", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tgbInicioActionPerformed

    private void tgbMultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbMultaActionPerformed
        // TODO add your handling code here:
        int multaIndex = tpnMenu.indexOfTab("MULTA");
        if (multaIndex != -1) {
            tpnMenu.setSelectedIndex(multaIndex);
        }
    }//GEN-LAST:event_tgbMultaActionPerformed

    private void tgbUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbUsuarioActionPerformed
        // TODO add your handling code here:
        int inicioIndex = tpnMenu.indexOfTab("USUARIO");

        if (inicioIndex != -1) {
            tpnMenu.setSelectedIndex(inicioIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Vista de Usuario no encontrada", "Error Panel", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tgbUsuarioActionPerformed

    private void tgbEyeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tgbEyeActionPerformed
        // TODO add your handling code here:
        val.verPassword(tgbEye, txtPassword);
    }//GEN-LAST:event_tgbEyeActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        String msj;
        String id = txtUserId.getText();
        String username = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        msj = ctrUsuario.actualizarUsuario(id, username, pass); // UPDATE

        if (msj.contains("ERROR")) {
            JOptionPane.showMessageDialog(this, msj, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, msj, "Exito", JOptionPane.INFORMATION_MESSAGE);
        }

    }//GEN-LAST:event_btnGuardarActionPerformed

    public static void main(String args[]) {
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgpMenu;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JLabel lblBienvenido;
    private javax.swing.JLabel lblIcono;
    private javax.swing.JLabel lblImg;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTitulo1;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlInicio;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JPanel pnlUsuario;
    private javax.swing.JScrollPane scpDescripcion;
    private javax.swing.JToggleButton tgbCliente;
    private javax.swing.JToggleButton tgbEye;
    private javax.swing.JToggleButton tgbInicio;
    private javax.swing.JToggleButton tgbLibro;
    private javax.swing.JToggleButton tgbMulta;
    private javax.swing.JToggleButton tgbPrestamo;
    private javax.swing.JToggleButton tgbTema;
    private javax.swing.JToggleButton tgbUsuario;
    private javax.swing.JTabbedPane tpnMenu;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUserId;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
