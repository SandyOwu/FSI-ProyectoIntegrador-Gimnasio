
import com.mysql.jdbc.PreparedStatement;
import java.io.File;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author sandy
 */
public class FPagos extends javax.swing.JFrame {

    Conexion2 cnx = new Conexion2();

    String historial = "SELECT DISTINCT id_pago, socio, concepto, cantidad, comision, montototal, metodo_pago, monto_neto, fechapago, comprobante FROM historial_pagos GROUP BY id_pago";
    String socios = "SELECT nombres FROM socios";
    String concepto = "SELECT nombrec FROM conceptos_cobro";
    String pago = "SELECT nombrem FROM metodos_pago";
    ImageIcon comprobante;

    public FPagos() {
        initComponents();
        setLocationRelativeTo(this);
        setIconImage(new ImageIcon(getClass().getResource("img/logo.jpg")).getImage());

        if (cnx.conectar("localhost", "gimnasiocompleto", "root", "") == 1) {
            cnx.entablar(historial, THistorial);

        } else {
            JOptionPane.showMessageDialog(this, "Sin conexión. La ventana se cerrará...");
            System.exit(0);
        }

        cnx.seleccionar(socios, CBSocio);
        cnx.seleccionar(concepto, CBConcepto);
        cnx.seleccionar(pago, CBMetPago);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        TPPrincipal = new javax.swing.JTabbedPane();
        PPagos = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        LComprobante = new javax.swing.JLabel();
        BAdjuntar = new javax.swing.JButton();
        TFId = new javax.swing.JTextField();
        CBSocio = new javax.swing.JComboBox<>();
        CBConcepto = new javax.swing.JComboBox<>();
        CBMetPago = new javax.swing.JComboBox<>();
        TFMontTotal = new javax.swing.JTextField();
        TFCantidad = new javax.swing.JTextField();
        jToolBar1 = new javax.swing.JToolBar();
        BNuevoP = new javax.swing.JButton();
        BRegistrarP = new javax.swing.JButton();
        BActualizarP = new javax.swing.JButton();
        BEliminarP = new javax.swing.JButton();
        BCambMonto = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        THistorial = new javax.swing.JTable();
        CBFiltro = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        TFComision = new javax.swing.JTextField();
        PConsultas = new javax.swing.JPanel();
        BCorte = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        TCorte = new javax.swing.JTable();
        jLabel15 = new javax.swing.JLabel();
        LCorte = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        DInicio = new com.toedter.calendar.JDateChooser();
        DFin = new com.toedter.calendar.JDateChooser();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TeleGimnasio - Gestión de pagos y corte de caja");

        jLabel1.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel1.setText("DATOS DEL COBRO");

        jLabel2.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel2.setText("ID");

        jLabel3.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel3.setText("SOCIO");

        jLabel5.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel5.setText("CONCEPTO");

        jLabel6.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel6.setText("CANTIDAD");

        jLabel7.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel7.setText("MÉTODO PAGO");

        jLabel9.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel9.setText("MONTO TOTAL");

        jLabel10.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel10.setText("FILTRO RÁPIDO");

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        LComprobante.setBackground(new java.awt.Color(255, 102, 204));

        BAdjuntar.setText("Adjuntar comprobante");
        BAdjuntar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BAdjuntar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAdjuntarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BAdjuntar, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(LComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(LComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(BAdjuntar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        CBSocio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        CBConcepto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        CBMetPago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jToolBar1.setRollover(true);

        BNuevoP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nuevo.png"))); // NOI18N
        BNuevoP.setText("NUEVO");
        BNuevoP.setFocusable(false);
        BNuevoP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BNuevoP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BNuevoP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BNuevoPActionPerformed(evt);
            }
        });
        jToolBar1.add(BNuevoP);

        BRegistrarP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/registrar.png"))); // NOI18N
        BRegistrarP.setText("REGISTRAR");
        BRegistrarP.setFocusable(false);
        BRegistrarP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BRegistrarP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BRegistrarP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRegistrarPActionPerformed(evt);
            }
        });
        jToolBar1.add(BRegistrarP);

        BActualizarP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/actualizar.png"))); // NOI18N
        BActualizarP.setText("ACTUALIZAR");
        BActualizarP.setFocusable(false);
        BActualizarP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BActualizarP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BActualizarP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BActualizarPActionPerformed(evt);
            }
        });
        jToolBar1.add(BActualizarP);

        BEliminarP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/borrar.png"))); // NOI18N
        BEliminarP.setText("ELIMINAR");
        BEliminarP.setFocusable(false);
        BEliminarP.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BEliminarP.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BEliminarP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BEliminarPActionPerformed(evt);
            }
        });
        jToolBar1.add(BEliminarP);

        BCambMonto.setText("CAMBIAR MONTO");
        BCambMonto.setFocusable(false);
        BCambMonto.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        BCambMonto.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        BCambMonto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BCambMontoActionPerformed(evt);
            }
        });
        jToolBar1.add(BCambMonto);

        THistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        THistorial.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                THistorialMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(THistorial);

        CBFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel4.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel4.setText("COMISIÓN");

        TFComision.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N

        javax.swing.GroupLayout PPagosLayout = new javax.swing.GroupLayout(PPagos);
        PPagos.setLayout(PPagosLayout);
        PPagosLayout.setHorizontalGroup(
            PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PPagosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PPagosLayout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PPagosLayout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(234, 234, 234))
                            .addGroup(PPagosLayout.createSequentialGroup()
                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PPagosLayout.createSequentialGroup()
                                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(PPagosLayout.createSequentialGroup()
                                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addGroup(PPagosLayout.createSequentialGroup()
                                                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                            .addComponent(TFId, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGap(121, 121, 121))
                                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PPagosLayout.createSequentialGroup()
                                                        .addComponent(TFCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(62, 62, 62)))
                                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(TFMontTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel9)))
                                            .addGroup(PPagosLayout.createSequentialGroup()
                                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(38, 38, 38)
                                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(CBSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(PPagosLayout.createSequentialGroup()
                                                .addGap(62, 62, 62)
                                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(CBConcepto, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(PPagosLayout.createSequentialGroup()
                                                .addGap(54, 54, 54)
                                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(TFComision, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                    .addComponent(jLabel1)
                                    .addGroup(PPagosLayout.createSequentialGroup()
                                        .addComponent(CBMetPago, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(184, 184, 184)
                                        .addComponent(CBFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)))
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)))
                .addContainerGap())
        );
        PPagosLayout.setVerticalGroup(
            PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PPagosLayout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PPagosLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TFId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CBSocio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CBConcepto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(PPagosLayout.createSequentialGroup()
                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(TFCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TFMontTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TFComision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30)
                                .addGroup(PPagosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(CBMetPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(3, 3, 3))
                            .addComponent(CBFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 223, Short.MAX_VALUE)
                .addContainerGap())
        );

        TPPrincipal.addTab("Registro de pagos", PPagos);

        BCorte.setBackground(new java.awt.Color(153, 0, 0));
        BCorte.setForeground(new java.awt.Color(255, 255, 255));
        BCorte.setText("CALCULAR CORTE DE CAJA");
        BCorte.setBorder(null);
        BCorte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BCorteActionPerformed(evt);
            }
        });

        TCorte.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID_PAGO", "SOCIO", "CONCEPTO", "CANTIDAD", "COMISION", "MONTOTAL", "METODO_PAGO", "MONTO_NETO", "FECHAPAGO", "COMPROBANTE"
            }
        ));
        jScrollPane3.setViewportView(TCorte);

        jLabel15.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jLabel15.setText("TOTAL DEL CORTE:");

        LCorte.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        LCorte.setForeground(new java.awt.Color(153, 0, 0));

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jTextField4.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jTextField4.setText("FECHA DE INICIO:");

        jTextField5.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jTextField5.setText("FECHA DE FIN:");

        jLabel8.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel8.setText("SELECCIONA LA FECHA DEL CORTE");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(DFin, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(DInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout PConsultasLayout = new javax.swing.GroupLayout(PConsultas);
        PConsultas.setLayout(PConsultasLayout);
        PConsultasLayout.setHorizontalGroup(
            PConsultasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PConsultasLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(PConsultasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1047, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PConsultasLayout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42)
                        .addComponent(BCorte, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(LCorte, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(51, Short.MAX_VALUE))
        );
        PConsultasLayout.setVerticalGroup(
            PConsultasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PConsultasLayout.createSequentialGroup()
                .addGroup(PConsultasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PConsultasLayout.createSequentialGroup()
                        .addGroup(PConsultasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PConsultasLayout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PConsultasLayout.createSequentialGroup()
                                .addGap(93, 93, 93)
                                .addGroup(PConsultasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(BCorte, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(49, 49, 49))
                    .addGroup(PConsultasLayout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(LCorte, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(82, Short.MAX_VALUE))
        );

        TPPrincipal.addTab("Corte de caja", PConsultas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TPPrincipal)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TPPrincipal)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BCorteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BCorteActionPerformed
        if (DInicio.getDate() == null || DFin.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Selecciona la fecha de inicio y la fecha de fin.");
            return;
        }

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        String inicio = sdf.format(DInicio.getDate());
        String fin = sdf.format(DFin.getDate());

        String sql = "SELECT DISTINCT* FROM historial_pagos WHERE DATE(fechapago) BETWEEN '" + inicio + "' AND '" + fin + "' GROUP BY id_pago";
        cnx.entablar(sql, TCorte);

        float total = 0;
        int colMonto = 7;

        for (int i = 0; i < TCorte.getRowCount(); i++) {
            total += Float.parseFloat(TCorte.getValueAt(i, colMonto).toString());
        }

        LCorte.setText(String.format("$%.2f", total));
    }//GEN-LAST:event_BCorteActionPerformed

    private void THistorialMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_THistorialMousePressed
        DefaultTableModel modelo = (DefaultTableModel) THistorial.getModel();
        int ren = THistorial.getSelectedRow();

        if (ren >= 0) {
            TFId.setText(modelo.getValueAt(ren, 0).toString());
            CBSocio.setSelectedItem(modelo.getValueAt(ren, 1).toString());
            CBConcepto.setSelectedItem(modelo.getValueAt(ren, 2).toString());
            TFCantidad.setText(modelo.getValueAt(ren, 3).toString());
            TFComision.setText(modelo.getValueAt(ren, 4).toString());
            TFMontTotal.setText(modelo.getValueAt(ren, 5).toString());
            CBMetPago.setSelectedItem(modelo.getValueAt(ren, 6).toString());
            Object imgVal = modelo.getValueAt(ren, 9);
            if (imgVal instanceof ImageIcon icono && icono.getImage() != null) {
                comprobante = new ImageIcon(Conexion2.escalarImagen(icono.getImage(), 194, 235));
                LComprobante.setText("");
                LComprobante.setIcon(comprobante);
            } else {
                comprobante = null;
                LComprobante.setIcon(null);
                LComprobante.setText("Sin comprobante");
            }
        }
    }//GEN-LAST:event_THistorialMousePressed

    private void BCambMontoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BCambMontoActionPerformed
        Object[] res = cnx.ejecutarCRUD(
            "actualizar_pago",
            new Object[]{
                TFId.getText(),
                TFMontTotal.getText()}
        );
        if (Integer.parseInt(res[0].toString()) == 1) {
        }
        JOptionPane.showMessageDialog(this, res[1]);
        cnx.entablar(historial, THistorial);
    }//GEN-LAST:event_BCambMontoActionPerformed

    private void BEliminarPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BEliminarPActionPerformed
        Object[] res = cnx.ejecutarCRUD(
            "gestionar_pagos",
            new Object[]{
                "D",
                TFId.getText(),
                CBSocio.getSelectedItem().toString(),
                CBConcepto.getSelectedItem().toString(),
                TFCantidad.getText(),
                TFComision.getText(),
                TFMontTotal.getText(),
                CBMetPago.getSelectedItem().toString(),
                null
            }
        );

        if (Integer.parseInt(res[0].toString()) == 1) {
            cnx.entablar(historial, THistorial);
            limpiar();
        }

        JOptionPane.showMessageDialog(this, res[1]);
    }//GEN-LAST:event_BEliminarPActionPerformed

    private void BActualizarPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BActualizarPActionPerformed
        Object[] res = cnx.ejecutarCRUD(
            "gestionar_pagos",
            new Object[]{
                "U",
                TFId.getText(),
                CBSocio.getSelectedItem().toString(),
                CBConcepto.getSelectedItem().toString(),
                TFCantidad.getText(),
                TFComision.getText(),
                TFMontTotal.getText(),
                CBMetPago.getSelectedItem().toString(),
                (comprobante != null) ? cnx.ImagenBytes(comprobante) : null
            }
        );

        if (Integer.parseInt(res[0].toString()) == 1) {
            cnx.entablar(historial, THistorial);

        }

        JOptionPane.showMessageDialog(this, res[1]);
    }//GEN-LAST:event_BActualizarPActionPerformed

    private void BRegistrarPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRegistrarPActionPerformed
        Object[] res = cnx.ejecutarCRUD(
            "gestionar_pagos",
            new Object[]{
                "I",
                TFId.getText(),
                CBSocio.getSelectedItem().toString(),
                CBConcepto.getSelectedItem().toString(),
                TFCantidad.getText(),
                TFComision.getText(),
                TFMontTotal.getText(),
                CBMetPago.getSelectedItem().toString(),
                (comprobante != null) ? cnx.ImagenBytes(comprobante) : null
            }
        );

        if (Integer.parseInt(res[0].toString()) == 1) {
            cnx.entablar(historial, THistorial);
            limpiar();
        }

        JOptionPane.showMessageDialog(this, res[1]);
    }//GEN-LAST:event_BRegistrarPActionPerformed

    private void BNuevoPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BNuevoPActionPerformed
        limpiar();
    }//GEN-LAST:event_BNuevoPActionPerformed

    private void BAdjuntarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAdjuntarActionPerformed
        JFileChooser fc = new JFileChooser(System.getProperty("user.dif"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivo = fc.getSelectedFile();
            comprobante = new ImageIcon(archivo.getPath());
            LComprobante.setIcon(new ImageIcon(cnx.escalarImagen(comprobante.getImage(), 194, 235)));

        }
    }//GEN-LAST:event_BAdjuntarActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FPagos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FPagos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BActualizarP;
    private javax.swing.JButton BAdjuntar;
    private javax.swing.JButton BCambMonto;
    private javax.swing.JButton BCorte;
    private javax.swing.JButton BEliminarP;
    private javax.swing.JButton BNuevoP;
    private javax.swing.JButton BRegistrarP;
    private javax.swing.JComboBox<String> CBConcepto;
    private javax.swing.JComboBox<String> CBFiltro;
    private javax.swing.JComboBox<String> CBMetPago;
    private javax.swing.JComboBox<String> CBSocio;
    private com.toedter.calendar.JDateChooser DFin;
    private com.toedter.calendar.JDateChooser DInicio;
    private javax.swing.JLabel LComprobante;
    private javax.swing.JLabel LCorte;
    private javax.swing.JPanel PConsultas;
    private javax.swing.JPanel PPagos;
    private javax.swing.JTable TCorte;
    private javax.swing.JTextField TFCantidad;
    private javax.swing.JTextField TFComision;
    private javax.swing.JTextField TFId;
    private javax.swing.JTextField TFMontTotal;
    private javax.swing.JTable THistorial;
    private javax.swing.JTabbedPane TPPrincipal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JToolBar jToolBar1;
    // End of variables declaration//GEN-END:variables

    public void limpiar() {
        TFId.setText("");
        TFCantidad.setText("");
        TFComision.setText("");
        TFMontTotal.setText("");
        CBSocio.setSelectedIndex(0);
        CBConcepto.setSelectedIndex(0);
        CBMetPago.setSelectedIndex(0);
        comprobante = null;
        LComprobante.setIcon(null);
        LComprobante.setText("");
    }

}
