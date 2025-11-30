package sistemabiblioteca.vista;

import javax.swing.JOptionPane;
import sistemabiblioteca.controlador.Validacion;

public class FrmMenu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmMenu.class.getName());
    private PnlLibro pnlLibro;
    private final Validacion val;
    private PnlCliente pnlCliente;
    private PnlPrestamo pnlPrestamo;
    private PnlMulta pnlMulta;

    public FrmMenu() {
        this.val = new Validacion();
        initComponents();
        initCustom();
        System.out.println(this.getSize());
    }

    private void initCustom() {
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
        tpnMenu = new javax.swing.JTabbedPane();
        pnlInicio = new javax.swing.JPanel();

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
                        .addGap(65, 65, 65)
                        .addComponent(tgbTema, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlMenuLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(lblIcono)))
                .addGap(0, 0, Short.MAX_VALUE))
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
                .addComponent(tgbTema, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout pnlInicioLayout = new javax.swing.GroupLayout(pnlInicio);
        pnlInicio.setLayout(pnlInicioLayout);
        pnlInicioLayout.setHorizontalGroup(
            pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 659, Short.MAX_VALUE)
        );
        pnlInicioLayout.setVerticalGroup(
            pnlInicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 565, Short.MAX_VALUE)
        );

        tpnMenu.addTab("INICIO", pnlInicio);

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
    

    public static void main(String args[]) {
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgpMenu;
    private javax.swing.JLabel lblIcono;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JPanel pnlInicio;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JToggleButton tgbCliente;
    private javax.swing.JToggleButton tgbInicio;
    private javax.swing.JToggleButton tgbLibro;
    private javax.swing.JToggleButton tgbMulta;
    private javax.swing.JToggleButton tgbPrestamo;
    private javax.swing.JToggleButton tgbTema;
    private javax.swing.JTabbedPane tpnMenu;
    // End of variables declaration//GEN-END:variables
}
