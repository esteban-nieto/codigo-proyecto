package Principal;

import Conexion.Conection;
import FORMULARIOS.opcionesNutricionista;
import FORMULARIOS.opcionesDeportista;
import java.sql.Connection;
import java.util.Arrays;
import javax.swing.JOptionPane;

public class Login extends javax.swing.JFrame { 
    Conection con = new Conection ();
    Connection cn = con.conectar();

    public Login() {
        initComponents();
        setLocationRelativeTo(null); 
    }
    public static String cel = "";
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnregistrarse = new javax.swing.JButton();
        btningresar = new javax.swing.JButton();
        txtusuario = new javax.swing.JTextField();
        txtclave = new javax.swing.JPasswordField();
        jLabel7 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtclave1 = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login");
        setBackground(new java.awt.Color(255, 255, 255));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnregistrarse.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 24)); // NOI18N
        btnregistrarse.setForeground(new java.awt.Color(0, 153, 102));
        btnregistrarse.setText("Registrarse");
        btnregistrarse.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 102, 0), new java.awt.Color(0, 153, 102), new java.awt.Color(0, 51, 51), new java.awt.Color(51, 102, 0)));
        btnregistrarse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarseActionPerformed(evt);
            }
        });
        jPanel1.add(btnregistrarse, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 110, 40));

        btningresar.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 24)); // NOI18N
        btningresar.setText("Ingresar");
        btningresar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(153, 153, 153), new java.awt.Color(204, 204, 204), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));
        btningresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btningresarActionPerformed(evt);
            }
        });
        jPanel1.add(btningresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 110, 40));

        txtusuario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtusuario.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(4, 2, 3, 1, new java.awt.Color(0, 102, 102)), "Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txtusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, 280, 80));

        txtclave.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtclave.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(4, 2, 3, 1, new java.awt.Color(0, 102, 102)), "Clave", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        txtclave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtclaveActionPerformed(evt);
            }
        });
        jPanel1.add(txtclave, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, 280, 80));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jLabel7.setText("Asesoramiento Nutricional");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 250, 80));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON2 (1).jpg"))); // NOI18N
        jLabel5.setText("jLabel3");
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 180, 120));

        txtclave1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtclave1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(4, 2, 3, 1, new java.awt.Color(0, 102, 102)), "Repita Clave", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        txtclave1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtclave1ActionPerformed(evt);
            }
        });
        jPanel1.add(txtclave1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 350, 280, 80));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo211.jpg"))); // NOI18N
        jLabel1.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 4, 3, 1, new java.awt.Color(0, 0, 0)));
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 780, 480));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 510));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtclaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclaveActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtclaveActionPerformed

    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed
        String usuario = txtusuario.getText();
        String clave = txtclave.getText();
        
        if (!usuario.isEmpty() && !clave.isEmpty()) {
            if (Arrays.equals(txtclave.getPassword(), txtclave1.getPassword())) {           
            try {
                // Cambia la consulta para usar ? en lugar de concatenar los valores
                String consulta = "SELECT cedula, tipousuario FROM usuarios WHERE correo = ? AND clave = ?";
                java.sql.PreparedStatement ps = cn.prepareStatement(consulta);
                    
                ps.setString(1, usuario);
                ps.setString(2, clave);

                java.sql.ResultSet rs = ps.executeQuery();
                
                if (rs.next()) {
                    String tiponivel = rs.getString("tipousuario");
                     cel = rs.getString("cedula");
                   
                    if (tiponivel.equalsIgnoreCase("Deportista")) {
                        
                        
                        opcionesDeportista opcDeportista = new opcionesDeportista(cel);        
                        opcDeportista.setVisible(true);
                        this.setVisible(false);
                        //Dieta_recomendada dieta = new Dieta_recomendada(); 
                        //dieta.setVisible(true);
                    }
                    
                    else if (tiponivel.equalsIgnoreCase("Nutricionista")) {
                        opcionesNutricionista nutricionista = new opcionesNutricionista(cel); 
                        nutricionista.setVisible(true);
                        this.setVisible(false);
                    }
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al iniciar sesion: " + e.getMessage());
            }
        } else {
                JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden");
            }
} else {
            JOptionPane.showMessageDialog(null, "Debe Completar los datos");
        }
        
    }//GEN-LAST:event_btningresarActionPerformed

    private void btnregistrarseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarseActionPerformed

        Registro registro = new Registro();
        registro.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnregistrarseActionPerformed

    private void txtclave1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclave1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtclave1ActionPerformed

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
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JButton btnregistrarse;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtclave;
    private javax.swing.JPasswordField txtclave1;
    private javax.swing.JTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
