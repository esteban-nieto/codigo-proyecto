package FORMULARIOS;

import java.sql.SQLException;
import Conexion.Conection;
import java.sql.Connection;
import javax.swing.JOptionPane;

public class actualizarNutricionista extends javax.swing.JFrame {
    Conexion.Conection con = new Conection();
    Connection cn = con.conectar();

    public actualizarNutricionista() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        actualizar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        nombreB = new javax.swing.JTextField();
        apellidoB = new javax.swing.JTextField();
        correoB = new javax.swing.JTextField();
        claveB = new javax.swing.JTextField();
        telefonoB = new javax.swing.JTextField();
        tipoB = new javax.swing.JLabel();
        edadB = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cedulaB = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        Consultar = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        documentoC = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Actualizar Nutricionista");
        setBackground(new java.awt.Color(204, 255, 255));

        jPanel1.setBackground(new java.awt.Color(234, 255, 234));
        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        actualizar.setBackground(new java.awt.Color(204, 255, 255));
        actualizar.setFont(new java.awt.Font("Candara", 1, 14)); // NOI18N
        actualizar.setText("Actualizar");
        actualizar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        actualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actualizarActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(255, 121, 121));
        jButton1.setFont(new java.awt.Font("Candara", 1, 14)); // NOI18N
        jButton1.setText("Atrás");
        jButton1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        nombreB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        nombreB.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Nombre", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13), new java.awt.Color(0, 102, 102))); // NOI18N
        nombreB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreBActionPerformed(evt);
            }
        });

        apellidoB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        apellidoB.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Apellido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13), new java.awt.Color(0, 102, 102))); // NOI18N

        correoB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        correoB.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Correo", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13), new java.awt.Color(0, 102, 102))); // NOI18N

        claveB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        claveB.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Clave", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13), new java.awt.Color(0, 102, 102))); // NOI18N
        claveB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                claveBActionPerformed(evt);
            }
        });

        telefonoB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        telefonoB.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Teléfono", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13), new java.awt.Color(0, 102, 102))); // NOI18N
        telefonoB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                telefonoBActionPerformed(evt);
            }
        });

        tipoB.setBackground(new java.awt.Color(0, 0, 0));
        tipoB.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        tipoB.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true), "Tipo de Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 102, 102))); // NOI18N

        edadB.setBackground(new java.awt.Color(0, 0, 0));
        edadB.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        edadB.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true), "Tipo Documento", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(0, 102, 102))); // NOI18N

        jPanel2.setBackground(new java.awt.Color(229, 229, 255));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON2 (1).jpg"))); // NOI18N
        jLabel1.setText("jLabel1");

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\deivi\\Downloads\\receta (1).png")); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        cedulaB.setEditable(false);
        cedulaB.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cedulaB.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Cédula", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 13), new java.awt.Color(0, 102, 102))); // NOI18N

        jPanel3.setBackground(new java.awt.Color(255, 255, 232));

        Consultar.setBackground(new java.awt.Color(204, 255, 255));
        Consultar.setFont(new java.awt.Font("Candara", 1, 14)); // NOI18N
        Consultar.setText("Consultar");
        Consultar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        Consultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConsultarActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(204, 255, 255));
        jButton2.setFont(new java.awt.Font("Candara", 1, 14)); // NOI18N
        jButton2.setText("Limpiar");
        jButton2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        documentoC.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        documentoC.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Documento", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(0, 102, 102))); // NOI18N
        documentoC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                documentoCActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(documentoC, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 95, Short.MAX_VALUE)
                .addComponent(Consultar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(78, 78, 78)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(documentoC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Consultar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(apellidoB, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(28, 28, 28)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(claveB, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(tipoB, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addGap(125, 125, 125)))
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(correoB, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(telefonoB, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(edadB, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGap(125, 125, 125)
                                    .addComponent(cedulaB, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(nombreB, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGap(107, 107, 107)
                                            .addComponent(actualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(134, 134, 134)
                                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGap(0, 0, Short.MAX_VALUE))))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombreB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(apellidoB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(edadB, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cedulaB, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tipoB, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(correoB, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(claveB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(telefonoB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(actualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConsultarActionPerformed
        String documento = documentoC.getText();

        if (documento.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe completar la información");
        } else {
            try {              
                String consultaUsuarios = "SELECT * FROM usuarios WHERE cedula=?";
                java.sql.PreparedStatement psUsuarios = cn.prepareStatement(consultaUsuarios);
                psUsuarios.setString(1, documento);
                java.sql.ResultSet rsUsuarios = psUsuarios.executeQuery();

                if (rsUsuarios.next()) {  
                    String tipousuario = rsUsuarios.getString("tipousuario");
                    String correo = rsUsuarios.getString("correo");
                    String clave = rsUsuarios.getString("clave");
                    String cedula = rsUsuarios.getString("cedula");

                    String consultaCorreo = "SELECT correoU FROM correos WHERE cedula=?";
                    java.sql.PreparedStatement psCorreo = cn.prepareStatement(consultaCorreo);
                    psCorreo.setString(1, cedula);
                    java.sql.ResultSet rsCorreo = psCorreo.executeQuery();
                    String correoU = "";
                    if (rsCorreo.next()) {
                        correoU = rsCorreo.getString("correoU");
                    }

                    String consultaTelefono = "SELECT telefonoU FROM telefonos WHERE cedula=?";
                    java.sql.PreparedStatement psTelefono = cn.prepareStatement(consultaTelefono);
                    psTelefono.setString(1, cedula);
                    java.sql.ResultSet rsTelefono = psTelefono.executeQuery();
                    String telefonoU = "";
                    if (rsTelefono.next()) {
                        telefonoU = rsTelefono.getString("telefonoU");
                    }                  
                    String nombre = "";
                    String apellido = "";
                    String edad = "";
                    if (tipousuario.equalsIgnoreCase("Nutricionista")) {
                        String consultaNutricionista = "SELECT nombre, apellido, Tipo_Documento FROM nutricionistas WHERE cedula= ?";
                        java.sql.PreparedStatement psNutricionista = cn.prepareStatement(consultaNutricionista);
                        psNutricionista.setString(1, cedula);
                        java.sql.ResultSet rsNutricionista = psNutricionista.executeQuery();

                        if (rsNutricionista.next()) {
                            nombre = rsNutricionista.getString("nombre");
                            apellido = rsNutricionista.getString("apellido");
                            edad = rsNutricionista.getString("Tipo_Documento");
                        }
                    } else if (tipousuario.equalsIgnoreCase("Deportista")) {
                        String consultaDeportista = "SELECT nombre, apellido, Tipo_Documento FROM deportistas WHERE cedula=?";
                        java.sql.PreparedStatement psDeportista = cn.prepareStatement(consultaDeportista);
                        psDeportista.setString(1, cedula);
                        java.sql.ResultSet rsDeportista = psDeportista.executeQuery();
                        if (rsDeportista.next()) {
                            nombre = rsDeportista.getString("nombre");
                            apellido = rsDeportista.getString("apellido");
                            edad = rsDeportista.getString("Tipo_Documento");
                        }
                    }

                    nombreB.setText(nombre);
                    apellidoB.setText(apellido);
                    correoB.setText(correoU);
                    claveB.setText(clave);
                    tipoB.setText(tipousuario);
                    cedulaB.setText(cedula);
                    telefonoB.setText(telefonoU);
                    edadB.setText(edad);

                } else {
                    JOptionPane.showMessageDialog(null, "No se encontró ningún usuario con esa cédula");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al consultar los datos: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_ConsultarActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        documentoC.setText("");
        nombreB.setText("");
        apellidoB.setText("");
        correoB.setText("");
        claveB.setText("");
        cedulaB.setText("");
        tipoB.setText("");
        telefonoB.setText("");
        edadB.setText("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        opcionesNutricionista opciones = new opcionesNutricionista();
        opciones.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void claveBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_claveBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_claveBActionPerformed

    private void telefonoBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telefonoBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_telefonoBActionPerformed

    private void documentoCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_documentoCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_documentoCActionPerformed

    private void actualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizarActionPerformed
        String nombre = nombreB.getText();
        String apellido = apellidoB.getText();
        String correo = correoB.getText();
        String clave = claveB.getText();
        String cedula = cedulaB.getText();
        String telefono = telefonoB.getText();
        String edad = edadB.getText();

        if (nombre.isEmpty() || apellido.isEmpty() || correo.isEmpty() || clave.isEmpty() || cedula.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe completar los datos");
        } else {
            try {
                String verificaUsuario = "SELECT COUNT(*) FROM usuarios WHERE cedula = ?";
                java.sql.PreparedStatement psVerificaUsuario = cn.prepareStatement(verificaUsuario);
                psVerificaUsuario.setString(1, cedula);
                java.sql.ResultSet rsUsuario = psVerificaUsuario.executeQuery();

                if (rsUsuario.next() && rsUsuario.getInt(1) > 0) {
                    String consultaActualizar = "UPDATE usuarios SET correo = ?, clave = ? WHERE cedula = ?";
                    java.sql.PreparedStatement psActualizarUsuario = cn.prepareStatement(consultaActualizar);
                    psActualizarUsuario.setString(1, correo);
                    psActualizarUsuario.setString(2, clave);
                    psActualizarUsuario.setString(3, cedula);
                    int resultadoActualizacionUsuario = psActualizarUsuario.executeUpdate();

                    if (resultadoActualizacionUsuario > 0) {
                        String consultaActualizarCorreo = "UPDATE correos SET correoU = ? WHERE cedula = ?";
                        java.sql.PreparedStatement psActualizarCorreo = cn.prepareStatement(consultaActualizarCorreo);
                        psActualizarCorreo.setString(1, correo);
                        psActualizarCorreo.setString(2, cedula);
                        psActualizarCorreo.executeUpdate();
                        String consultaActualizarTelefono = "UPDATE telefonos SET telefonoU = ? WHERE cedula = ?";
                        java.sql.PreparedStatement psActualizarTelefono = cn.prepareStatement(consultaActualizarTelefono);
                        psActualizarTelefono.setString(1, telefono);
                        psActualizarTelefono.setString(2, cedula);
                        psActualizarTelefono.executeUpdate();

                        if ("Nutricionista".equals(tipoB.getText())) {
                            String consultaActualizarNutricionista = "UPDATE nutricionistas SET nombre = ?, apellido = ?, Tipo_Documento = ? WHERE cedula = ?";
                            java.sql.PreparedStatement psActualizarNutricionista = cn.prepareStatement(consultaActualizarNutricionista);
                            psActualizarNutricionista.setString(1, nombre);
                            psActualizarNutricionista.setString(2, apellido);
                            psActualizarNutricionista.setString(3, edad);
                            psActualizarNutricionista.setString(4, cedula);
                            psActualizarNutricionista.executeUpdate();
                        } else {
                            String consultaActualizarDeportista = "UPDATE deportistas SET nombre = ?, apellido = ?, Tipo_Documento = ? WHERE cedula = ?";
                            java.sql.PreparedStatement psActualizarDeportista = cn.prepareStatement(consultaActualizarDeportista);
                            psActualizarDeportista.setString(1, nombre);
                            psActualizarDeportista.setString(2, apellido);
                            psActualizarDeportista.setString(3, edad);
                            psActualizarDeportista.setString(4, cedula);
                            psActualizarDeportista.executeUpdate();
                        }
                        JOptionPane.showMessageDialog(null, "Datos actualizados correctamente");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se pudo actualizar usuario");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "No se encuentra registrado en la base de datos.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Formato de edad incorrecto: " + e.getMessage());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al actualizar usuario: " + e.getMessage());
            }

        }
    }//GEN-LAST:event_actualizarActionPerformed

    private void nombreBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreBActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new actualizarNutricionista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Consultar;
    private javax.swing.JButton actualizar;
    private javax.swing.JTextField apellidoB;
    private javax.swing.JTextField cedulaB;
    private javax.swing.JTextField claveB;
    private javax.swing.JTextField correoB;
    private javax.swing.JTextField documentoC;
    private javax.swing.JLabel edadB;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField nombreB;
    private javax.swing.JTextField telefonoB;
    private javax.swing.JLabel tipoB;
    // End of variables declaration//GEN-END:variables
}
