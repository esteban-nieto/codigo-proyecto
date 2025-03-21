package FORMULARIOS;

import Conexion.Conection;
import Principal.Login;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class actualizarPlan extends javax.swing.JFrame {
    private String cedulaU;
    private String dato;
    Conexion.Conection con = new Conection();
    Connection cn = con.conectar();

    public actualizarPlan(String cedul) {
        initComponents();
        setLocationRelativeTo(null);
        cedulaU = cedul;
        jTextArea1.setVisible(false);
    }

    public actualizarPlan() {
        initComponents();
        setLocationRelativeTo(null);      
        jTextArea1.setVisible(false);
    }

    public void setDato(String dato) {
        this.dato = dato;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        DietaRecomendada2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        DietaRecomendada = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        fondo7 = new javax.swing.JLabel();
        Alturaflo = new javax.swing.JTextField();
        pesoint = new javax.swing.JTextField();
        fondo6 = new javax.swing.JLabel();
        fondo5 = new javax.swing.JLabel();
        fondo1 = new javax.swing.JLabel();
        CalcularIMC = new javax.swing.JButton();
        CalcularIMC1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        DietaRecomendada2.setBackground(new java.awt.Color(153, 153, 153));
        DietaRecomendada2.setFont(new java.awt.Font("Roboto", 3, 18)); // NOI18N
        DietaRecomendada2.setForeground(new java.awt.Color(255, 255, 255));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Actualizar Plan Nutricional");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jTextArea1.setEditable(false);
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 10, 180, 450));

        DietaRecomendada.setBackground(new java.awt.Color(153, 153, 153));
        DietaRecomendada.setFont(new java.awt.Font("Roboto", 3, 18)); // NOI18N
        DietaRecomendada.setForeground(new java.awt.Color(255, 255, 255));
        getContentPane().add(DietaRecomendada, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 20, 450, 470));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Roboto", 1, 20)); // NOI18N
        jLabel6.setText("Asesoramiento Nutricional");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 270, 80));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON2 (1).jpg"))); // NOI18N
        jLabel5.setText("jLabel3");
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 170, 120));

        fondo7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON22 (22).jpg"))); // NOI18N
        fondo7.setText("jLabel2");
        jPanel1.add(fondo7, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 50, 140, 120));

        Alturaflo.setFont(new java.awt.Font("Roboto", 0, 22)); // NOI18N
        Alturaflo.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Altura (Mts)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18))); // NOI18N
        Alturaflo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                AlturafloMousePressed(evt);
            }
        });
        Alturaflo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AlturafloActionPerformed(evt);
            }
        });
        jPanel1.add(Alturaflo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 260, 70));

        pesoint.setFont(new java.awt.Font("Roboto", 0, 22)); // NOI18N
        pesoint.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Peso (Kg)", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18))); // NOI18N
        pesoint.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pesointMousePressed(evt);
            }
        });
        pesoint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesointActionPerformed(evt);
            }
        });
        jPanel1.add(pesoint, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 260, 60));

        fondo6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON22 (22).jpg"))); // NOI18N
        fondo6.setText("jLabel2");
        jPanel1.add(fondo6, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, 140, 120));

        fondo5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON22 (22).jpg"))); // NOI18N
        fondo5.setText("jLabel2");
        jPanel1.add(fondo5, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 280, 140, 120));

        fondo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON22 (22).jpg"))); // NOI18N
        fondo1.setText("jLabel2");
        jPanel1.add(fondo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 390, 140, 120));

        CalcularIMC.setBackground(new java.awt.Color(212, 228, 228));
        CalcularIMC.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        CalcularIMC.setText("Consultar Plan Nutr.");
        CalcularIMC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalcularIMCActionPerformed(evt);
            }
        });
        jPanel1.add(CalcularIMC, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, -1, 40));

        CalcularIMC1.setBackground(new java.awt.Color(212, 228, 228));
        CalcularIMC1.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        CalcularIMC1.setText("Atrás");
        CalcularIMC1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalcularIMC1ActionPerformed(evt);
            }
        });
        jPanel1.add(CalcularIMC1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 450, -1, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 334, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo 2.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CalcularIMCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalcularIMCActionPerformed
        try {
            double peso = Double.parseDouble(pesoint.getText());
            double altura = Double.parseDouble(Alturaflo.getText());

            double imc = peso / (altura * altura);

            JOptionPane.showMessageDialog(this, "Tu IMC es: " + String.format("%.2f", imc),
                    "IMC Calculado", JOptionPane.INFORMATION_MESSAGE);

            // consulta para actualizar el IMC 
            String sql = "UPDATE imc SET peso = ?, altura = ?, imc = ? WHERE cedula = ?";
            PreparedStatement pst = cn.prepareStatement(sql);
            pst.setDouble(1, peso);
            pst.setDouble(2, altura);
            pst.setDouble(3, imc);
            pst.setString(4, cedulaU);  
            System.out.println("Valores a actualizar: Peso=" + peso + ", Altura=" + altura + ", IMC=" + imc + ", Cedula=" + cedulaU);

            int rs = pst.executeUpdate();
            if (rs > 0) {
                JOptionPane.showMessageDialog(this, "IMC actualizado exitosamente en la base de datos.");
                jTextArea1.setVisible(true);
                if (imc < 18.5) {
                    String valor = "Bajo";
                    String consultaUsuarios = "SELECT * FROM dietas WHERE imc=? ORDER BY RAND() LIMIT 1";
                    java.sql.PreparedStatement psUsuarios = cn.prepareStatement(consultaUsuarios);
                    psUsuarios.setString(1, valor);
                    java.sql.ResultSet rsUsuarios = psUsuarios.executeQuery();
                    if (rsUsuarios.next()) {
                        String tipousuario = rsUsuarios.getString("descripcion");
                        jTextArea1.setText(tipousuario);
                        jTextArea1.setLineWrap(true); // Ajusta el texto a la línea
                        jTextArea1.setWrapStyleWord(true);
                    }
                } else if (imc > 25) {
                    String valor = "Alto";
                    String consultaMedio = "SELECT * FROM dietas WHERE imc=? ORDER BY RAND() LIMIT 1";
                    java.sql.PreparedStatement psUsuarios = cn.prepareStatement(consultaMedio);
                    psUsuarios.setString(1, valor);
                    java.sql.ResultSet rsUsuarios = psUsuarios.executeQuery();
                    if (rsUsuarios.next()) {
                        String tipousuario = rsUsuarios.getString("descripcion");
                        jTextArea1.setText(tipousuario);
                        jTextArea1.setLineWrap(true); 
                        jTextArea1.setWrapStyleWord(true);
                    }
                } else {
                    String valor = "Medio";
                    String consultaMedio = "SELECT * FROM dietas WHERE imc=? ORDER BY RAND() LIMIT 1";
                    java.sql.PreparedStatement psUsuarios = cn.prepareStatement(consultaMedio);
                    psUsuarios.setString(1, valor);
                    java.sql.ResultSet rsUsuarios = psUsuarios.executeQuery();
                    if (rsUsuarios.next()) {
                        String tipousuario = rsUsuarios.getString("descripcion");
                        jTextArea1.setText(tipousuario);
                        jTextArea1.setLineWrap(true); // Ajusta el texto a la línea
                        jTextArea1.setWrapStyleWord(true);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar el IMC en la base de datos",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa valores válidos para peso y altura",
                    "Error de entrada", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al conectar con la base de datos: " + e.getMessage(),
                    "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_CalcularIMCActionPerformed

    private void pesointMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pesointMousePressed

    }//GEN-LAST:event_pesointMousePressed

    private void pesointActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesointActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pesointActionPerformed

    private void AlturafloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AlturafloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlturafloActionPerformed

    private void AlturafloMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AlturafloMousePressed

    }//GEN-LAST:event_AlturafloMousePressed

    private void CalcularIMC1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalcularIMC1ActionPerformed
        opcionesDeportista opcDepor = new opcionesDeportista(cedulaU);
        opcDepor.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_CalcularIMC1ActionPerformed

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
            java.util.logging.Logger.getLogger(actualizarPlan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(actualizarPlan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(actualizarPlan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(actualizarPlan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new actualizarPlan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Alturaflo;
    private javax.swing.JButton CalcularIMC;
    private javax.swing.JButton CalcularIMC1;
    private javax.swing.JLabel DietaRecomendada;
    private javax.swing.JLabel DietaRecomendada2;
    private javax.swing.JLabel fondo1;
    private javax.swing.JLabel fondo5;
    private javax.swing.JLabel fondo6;
    private javax.swing.JLabel fondo7;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField pesoint;
    // End of variables declaration//GEN-END:variables
}
