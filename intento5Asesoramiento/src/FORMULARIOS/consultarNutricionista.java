package FORMULARIOS;

import Conexion.Conection;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class consultarNutricionista extends javax.swing.JFrame {
    Conexion.Conection con = new Conection();
    Connection cn = con.conectar();
    public consultarNutricionista() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        documentoC = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Consultar Nutricionista");

        table.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre", "Apellido", "Tipo Documento", "Cédula", "Correo", "Tipo Usuario", "Teléfono"
            }
        ));
        jScrollPane1.setViewportView(table);

        jPanel1.setBackground(new java.awt.Color(232, 239, 255));

        documentoC.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        documentoC.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(153, 153, 153)), "Documento", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(0, 102, 102))); // NOI18N
        documentoC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                documentoCActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/consulta (1).png"))); // NOI18N
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/limpiar (1).png"))); // NOI18N
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/atras (1).png"))); // NOI18N
        jButton3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(documentoC, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(111, 111, 111)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 153, Short.MAX_VALUE)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, Short.MAX_VALUE)
                .addGap(119, 119, 119)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(108, 108, 108))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(documentoC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String documento = documentoC.getText();
        DefaultTableModel modelo = (DefaultTableModel) table.getModel();
        if (documento.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe completar los datos");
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
                    String tipoD = "";
                    if (tipousuario.equalsIgnoreCase("Nutricionista")) {
                        String consultaNutricionista = "SELECT nombre, apellido, Tipo_Documento FROM nutricionistas WHERE cedula= ?";
                        java.sql.PreparedStatement psNutricionista = cn.prepareStatement(consultaNutricionista);
                        psNutricionista.setString(1, cedula);
                        java.sql.ResultSet rsNutricionista = psNutricionista.executeQuery();

                        if (rsNutricionista.next()) {
                            nombre = rsNutricionista.getString("nombre");
                            apellido = rsNutricionista.getString("apellido");
                            tipoD = rsNutricionista.getString("Tipo_Documento");
                        }
                    } else if (tipousuario.equalsIgnoreCase("Deportista")) {
                        String consultaDeportista = "SELECT nombre, apellido, Tipo_Documento FROM deportistas WHERE cedula=?";
                        java.sql.PreparedStatement psDeportista = cn.prepareStatement(consultaDeportista);
                        psDeportista.setString(1, cedula);
                        java.sql.ResultSet rsDeportista = psDeportista.executeQuery();

                        if (rsDeportista.next()) {
                            nombre = rsDeportista.getString("nombre");
                            apellido = rsDeportista.getString("apellido");
                            tipoD = rsDeportista.getString("Tipo_Documento");
                        }
                    }

                    String[] fila = {nombre, apellido, tipoD, cedula, correoU, tipousuario, telefonoU};
                    modelo.addRow(fila);
                    table.getColumnModel().getColumn(0).setPreferredWidth(120); 
                    table.getColumnModel().getColumn(1).setPreferredWidth(120);
                    table.getColumnModel().getColumn(2).setPreferredWidth(100);
                    table.getColumnModel().getColumn(3).setPreferredWidth(95);
                    table.getColumnModel().getColumn(4).setPreferredWidth(180);
                    table.getColumnModel().getColumn(5).setPreferredWidth(100);
                    table.getColumnModel().getColumn(6).setPreferredWidth(100);

                } else {
                    JOptionPane.showMessageDialog(null, "No se encontró ningún usuario con esa cédula");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al consultar los datos: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) table.getModel();
        modelo.setRowCount(0);
        table.repaint();
        documentoC.setText("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        opcionesNutricionista opciones = new opcionesNutricionista();
        opciones.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void documentoCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_documentoCActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_documentoCActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new consultarNutricionista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField documentoC;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
