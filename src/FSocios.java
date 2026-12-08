import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class FSocios extends javax.swing.JFrame {

    Conexion2 cnx = new Conexion2();

    // 1. Consulta directa a la tabla 'socios' de tu nueva BD (sin el campo LONGBLOB 'fotos' para no alentar la tabla)
    String sqlSocios = "SELECT idsocio, codqr, nombres, telefonos, correo, estatus_general FROM socios";

    String rutaFoto = "";

    public FSocios() {
        initComponents();
        setLocationRelativeTo(this);
        setIconImage(new ImageIcon(getClass().getResource("img/logo.jpg")).getImage());

        // 2. Conexión a tu base de datos exactamente como se llama en phpMyAdmin: "gimnasio (2)"
        if (cnx.conectar("localhost", "gimnasiocompleto", "root", "") == 1) {
            // 3. Son 6 columnas en la consulta, así que van 6 anchos de columna para tu JTable 'TSocios'
            cnx.entablar(sqlSocios, TSocios, 40, 100, 180, 100, 170, 80);
        } else {
            JOptionPane.showMessageDialog(this, "Sin conexión a la BD gimnasio (2). La ventana se cerrará...");
            System.exit(0);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TFIDSocio = new javax.swing.JTextField();
        TFN = new javax.swing.JTextField();
        TFAP = new javax.swing.JTextField();
        TFAM = new javax.swing.JTextField();
        TFT = new javax.swing.JTextField();
        TFCE = new javax.swing.JTextField();
        LF = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TSocios = new javax.swing.JTable();
        TFBS = new javax.swing.JTextField();
        BA = new javax.swing.JButton();
        BG = new javax.swing.JButton();
        BE = new javax.swing.JButton();
        BL = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TelGimnasio");

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("ID Socio");

        jLabel2.setText("Apellido Paterno");

        jLabel5.setText("Telefono");

        jLabel3.setText("Nombre(s)");

        jLabel4.setText("Apellido Materno");

        jLabel6.setText("Correo Electronico");

        TFAP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TFAPActionPerformed(evt);
            }
        });

        TFT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TFTActionPerformed(evt);
            }
        });

        LF.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Foto", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 13), new java.awt.Color(0, 51, 51))); // NOI18N
        LF.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LFMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel2)
                        .addComponent(jLabel1)
                        .addComponent(TFAP, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                        .addComponent(TFIDSocio)
                        .addComponent(jLabel5))
                    .addComponent(TFT, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel6)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(TFAM)
                    .addComponent(TFN, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                    .addComponent(TFCE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addComponent(LF, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(102, 102, 102))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TFIDSocio, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TFN, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TFAP, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(TFAM))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TFT, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(TFCE)))
                    .addComponent(LF, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(43, 43, 43))
        );

        TSocios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TSocios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TSociosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TSocios);

        TFBS.setBorder(javax.swing.BorderFactory.createTitledBorder("Buscar Socio:"));
        TFBS.setMaximumSize(new java.awt.Dimension(500, 120));
        TFBS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TFBSActionPerformed(evt);
            }
        });

        BA.setBackground(new java.awt.Color(51, 51, 255));
        BA.setText("ACTUALIZAR");
        BA.setMaximumSize(new java.awt.Dimension(80, 40));
        BA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAActionPerformed(evt);
            }
        });

        BG.setBackground(new java.awt.Color(0, 204, 0));
        BG.setText("GUARDAR");
        BG.setMaximumSize(new java.awt.Dimension(80, 40));
        BG.setMinimumSize(new java.awt.Dimension(100, 40));
        BG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BGActionPerformed(evt);
            }
        });

        BE.setBackground(new java.awt.Color(255, 0, 51));
        BE.setText("ELIMINAR");
        BE.setMaximumSize(new java.awt.Dimension(80, 40));
        BE.setMinimumSize(new java.awt.Dimension(80, 40));
        BE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BEActionPerformed(evt);
            }
        });

        BL.setBackground(new java.awt.Color(153, 153, 153));
        BL.setText("LIMPIAR");
        BL.setMaximumSize(new java.awt.Dimension(80, 40));
        BL.setMinimumSize(new java.awt.Dimension(80, 40));
        BL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BLActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TFBS, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(BG, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BE, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BL, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 856, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TFBS, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BA, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BE, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BL, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BG, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TFAPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TFAPActionPerformed
        
    }//GEN-LAST:event_TFAPActionPerformed

    private void TFTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TFTActionPerformed
        
    }//GEN-LAST:event_TFTActionPerformed

    private void LFMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LFMouseClicked
                                       
    javax.swing.JFileChooser fc = new javax.swing.JFileChooser();
    fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes (JPG, PNG)", "jpg", "jpeg", "png"));
    
    if (fc.showOpenDialog(this) == javax.swing.JFileChooser.APPROVE_OPTION) {
        rutaFoto = fc.getSelectedFile().getAbsolutePath();
        javax.swing.ImageIcon icon = new javax.swing.ImageIcon(rutaFoto);
        java.awt.Image img = icon.getImage().getScaledInstance(LF.getWidth(), LF.getHeight(), java.awt.Image.SCALE_SMOOTH);
        LF.setIcon(new javax.swing.ImageIcon(img));
        LF.setText("");
    }

    }//GEN-LAST:event_LFMouseClicked

    private void BGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BGActionPerformed
                                         
    String nombreCompleto = TFN.getText().trim() + " " + TFAP.getText().trim() + " " + TFAM.getText().trim();
    String tel = TFT.getText().trim();
    String correo = TFCE.getText().trim();

    if (TFN.getText().trim().isEmpty() || tel.isEmpty() || correo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor llena Nombre, Teléfono y Correo.");
        return;
    }

    String codQr = "GYM-QR-" + (System.currentTimeMillis() % 10000);

    try {
        java.sql.Connection con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/gimnasio (2)", "root", "");
        String sql = "INSERT INTO socios (codqr, nombres, telefonos, correo, estatus_general, fotos) VALUES (?, ?, ?, ?, 'Activo', ?)";
        java.sql.PreparedStatement ps = con.prepareStatement(sql);
        
        ps.setString(1, codQr);
        ps.setString(2, nombreCompleto.trim());
        ps.setString(3, tel);
        ps.setString(4, correo);

        if (!rutaFoto.isEmpty()) {
            java.io.FileInputStream fis = new java.io.FileInputStream(new java.io.File(rutaFoto));
            ps.setBinaryStream(5, fis, (int) new java.io.File(rutaFoto).length());
        } else {
            ps.setNull(5, java.sql.Types.BLOB);
        }

        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Socio registrado con éxito (QR: " + codQr + ")");
        
        cnx.entablar(sqlSocios, TSocios, 40, 100, 180, 100, 170, 80);
        limpiarCampos();
        con.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
    }

    }//GEN-LAST:event_BGActionPerformed

    private void BEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BEActionPerformed
                                          
    if (TFIDSocio.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Selecciona un socio de la tabla para eliminar.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar este socio?", "Confirmar", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            java.sql.Connection con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/gimnasio (2)", "root", "");
            String sql = "DELETE FROM socios WHERE idsocio=?";
            java.sql.PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(TFIDSocio.getText().trim()));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Socio eliminado.");
            cnx.entablar(sqlSocios, TSocios, 40, 100, 180, 100, 170, 80);
            limpiarCampos();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar porque tiene pagos o inscripciones activas.\nDetalle: " + e.getMessage());
        }
    }

    }//GEN-LAST:event_BEActionPerformed

    private void BLActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BLActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_BLActionPerformed

    private void TFBSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TFBSActionPerformed
                                             
    String idBuscado = TFBS.getText().trim();

    // Si borran el texto y dan Enter, vuelve a mostrar todos los socios
    if (idBuscado.isEmpty()) {
        cnx.entablar(sqlSocios, TSocios, 40, 100, 180, 100, 170, 80);
        return;
    }

    // Verifica que solo haya escrito números
    if (!idBuscado.matches("\\d+")) {
        JOptionPane.showMessageDialog(this, "Por favor escribe solo el número de ID del socio.");
        TFBS.requestFocus();
        return;
    }

    try {
        java.sql.Connection con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/gimnasio (2)", "root", "");
        java.sql.PreparedStatement ps = con.prepareStatement("SELECT idsocio FROM socios WHERE idsocio = ?");
        ps.setInt(1, Integer.parseInt(idBuscado));
        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            // Si existe, filtra la tabla para mostrar únicamente ese número de ID
            String sqlExacto = "SELECT idsocio, codqr, nombres, telefonos, correo, estatus_general FROM socios WHERE idsocio = " + idBuscado;
            cnx.entablar(sqlExacto, TSocios, 40, 100, 180, 100, 170, 80);
        } else {
            // Si no existe, manda el aviso y restaura la tabla completa
            JOptionPane.showMessageDialog(this, "El número de usuario " + idBuscado + " no está registrado.");
            TFBS.setText("");
            cnx.entablar(sqlSocios, TSocios, 40, 100, 180, 100, 170, 80);
        }
        con.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
    }


    }//GEN-LAST:event_TFBSActionPerformed

    private void TSociosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TSociosMouseClicked
                                             
    int fila = TSocios.getSelectedRow();
    if (fila >= 0) {
        String idSeleccionado = TSocios.getValueAt(fila, 0).toString();
        TFIDSocio.setText(idSeleccionado);

        // Separa el nombre completo en tus 3 cajas de texto (Nombre, Ap. Paterno, Ap. Materno)
        String nombreCompleto = TSocios.getValueAt(fila, 2).toString().trim();
        String[] partes = nombreCompleto.split("\\s+");
        if (partes.length == 1) {
            TFN.setText(partes[0]);
            TFAP.setText("");
            TFAM.setText("");
        } else if (partes.length == 2) {
            TFN.setText(partes[0]);
            TFAP.setText(partes[1]);
            TFAM.setText("");
        } else if (partes.length >= 3) {
            TFAM.setText(partes[partes.length - 1]);
            TFAP.setText(partes[partes.length - 2]);
            StringBuilder nombres = new StringBuilder();
            for (int i = 0; i < partes.length - 2; i++) {
                nombres.append(partes[i]).append(" ");
            }
            TFN.setText(nombres.toString().trim());
        }

        TFT.setText(TSocios.getValueAt(fila, 3).toString());
        TFCE.setText(TSocios.getValueAt(fila, 4).toString());
        rutaFoto = ""; // Reinicia ruta por si no se cambia la foto al actualizar

        // Cargar la foto del socio desde MySQL en el recuadro LF
        try {
            java.sql.Connection con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/gimnasio (2)", "root", "");
            java.sql.PreparedStatement ps = con.prepareStatement("SELECT fotos FROM socios WHERE idsocio = ?");
            ps.setInt(1, Integer.parseInt(idSeleccionado));
            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                byte[] imgBytes = rs.getBytes("fotos");
                if (imgBytes != null && imgBytes.length > 0) {
                    javax.swing.ImageIcon icon = new javax.swing.ImageIcon(imgBytes);
                    java.awt.Image img = icon.getImage().getScaledInstance(LF.getWidth(), LF.getHeight(), java.awt.Image.SCALE_SMOOTH);
                    LF.setIcon(new javax.swing.ImageIcon(img));
                    LF.setText("");
                } else {
                    LF.setIcon(null);
                    LF.setText("Foto");
                }
            }
            con.close();
        } catch (Exception e) {
            LF.setIcon(null);
            LF.setText("Foto");
        }
    }

    }//GEN-LAST:event_TSociosMouseClicked

    private void BAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAActionPerformed
                                          
    if (TFIDSocio.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Primero selecciona un socio de la tabla para actualizar.");
        return;
    }

    String nombreCompleto = (TFN.getText().trim() + " " + TFAP.getText().trim() + " " + TFAM.getText().trim()).trim();

    try {
        java.sql.Connection con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/gimnasio (2)", "root", "");
        java.sql.PreparedStatement ps;

        if (!rutaFoto.isEmpty()) {
            // Si el usuario eligió una foto nueva, actualiza datos y foto
            String sql = "UPDATE socios SET nombres=?, telefonos=?, correo=?, fotos=? WHERE idsocio=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ps.setString(2, TFT.getText().trim());
            ps.setString(3, TFCE.getText().trim());
            java.io.File archivo = new java.io.File(rutaFoto);
            java.io.FileInputStream fis = new java.io.FileInputStream(archivo);
            ps.setBinaryStream(4, fis, (int) archivo.length());
            ps.setInt(5, Integer.parseInt(TFIDSocio.getText().trim()));
        } else {
            // Si no tocó la foto, actualiza solo los textos y conserva la foto anterior
            String sql = "UPDATE socios SET nombres=?, telefonos=?, correo=? WHERE idsocio=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCompleto);
            ps.setString(2, TFT.getText().trim());
            ps.setString(3, TFCE.getText().trim());
            ps.setInt(4, Integer.parseInt(TFIDSocio.getText().trim()));
        }

        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Socio actualizado correctamente.");
        
        // Refresca la tabla y limpia los cuadros
        cnx.entablar(sqlSocios, TSocios, 40, 100, 180, 100, 170, 80);
        limpiarCampos();
        con.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al actualizar: " + e.getMessage());
    }

    }//GEN-LAST:event_BAActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(FSocios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FSocios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FSocios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FSocios.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FSocios().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BA;
    private javax.swing.JButton BE;
    private javax.swing.JButton BG;
    private javax.swing.JButton BL;
    private javax.swing.JLabel LF;
    private javax.swing.JTextField TFAM;
    private javax.swing.JTextField TFAP;
    private javax.swing.JTextField TFBS;
    private javax.swing.JTextField TFCE;
    private javax.swing.JTextField TFIDSocio;
    private javax.swing.JTextField TFN;
    private javax.swing.JTextField TFT;
    private javax.swing.JTable TSocios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables


private void limpiarCampos() {
        TFIDSocio.setText("");
        TFN.setText("");
        TFAP.setText("");
        TFAM.setText("");
        TFT.setText("");
        TFCE.setText("");
        TFBS.setText("");
        rutaFoto = "";
        LF.setIcon(null);
        LF.setText("Foto");
    }













}
