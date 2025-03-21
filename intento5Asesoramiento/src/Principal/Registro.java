package Principal;

import Conexion.Conection;
import java.awt.Image;
import java.sql.Connection;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Registro extends javax.swing.JFrame {
    Conexion.Conection con = new Conection();
    Connection cn = con.conectar();

    public Registro() {
        initComponents();
        setLocationRelativeTo(null);
        txtcorreo1.setVisible(false);
        txttelefono1.setVisible(false);
         
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btnregistrarusuario = new javax.swing.JButton();
        txtcorreo = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        txtapellido = new javax.swing.JTextField();
        txtclave = new javax.swing.JPasswordField();
        txtcorreo1 = new javax.swing.JTextField();
        combotipousuario = new javax.swing.JComboBox<>();
        txtnombre = new javax.swing.JTextField();
        txtcedula = new javax.swing.JTextField();
        txttelefono = new javax.swing.JTextField();
        btnregistrarusuario2 = new javax.swing.JButton();
        txttelefono1 = new javax.swing.JTextField();
        combotipousuario1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Registro");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 5, 4, 2, new java.awt.Color(51, 102, 0)));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnregistrarusuario.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 24)); // NOI18N
        btnregistrarusuario.setText("Registrar Usuario");
        btnregistrarusuario.setActionCommand("");
        btnregistrarusuario.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(153, 153, 153), new java.awt.Color(204, 204, 204), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));
        btnregistrarusuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarusuarioActionPerformed(evt);
            }
        });
        jPanel1.add(btnregistrarusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 350, 180, 40));

        txtcorreo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtcorreo.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Correo/Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txtcorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 90, 280, 70));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/boton-mas (3).png"))); // NOI18N
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 280, -1, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/boton-mas (3).png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 110, -1, -1));

        txtapellido.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtapellido.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Apellido", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txtapellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 10, 280, 70));

        txtclave.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtclave.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Clave", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txtclave, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 280, 70));

        txtcorreo1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtcorreo1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Correo/Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        txtcorreo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcorreo1ActionPerformed(evt);
            }
        });
        jPanel1.add(txtcorreo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 90, 280, 70));

        combotipousuario.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        combotipousuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "Deportista", "Nutricionista" }));
        combotipousuario.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Tipo de Usuario", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        combotipousuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combotipousuarioActionPerformed(evt);
            }
        });
        jPanel1.add(combotipousuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 280, 70));

        txtnombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtnombre.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Nombre", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 280, 70));

        txtcedula.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtcedula.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Cédula", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txtcedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 170, 280, 70));

        txttelefono.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txttelefono.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Teléfono", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txttelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 260, 280, 70));

        btnregistrarusuario2.setBackground(new java.awt.Color(252, 122, 148));
        btnregistrarusuario2.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 24)); // NOI18N
        btnregistrarusuario2.setText("Regresar");
        btnregistrarusuario2.setActionCommand("");
        btnregistrarusuario2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(153, 153, 153), new java.awt.Color(204, 204, 204), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));
        btnregistrarusuario2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarusuario2ActionPerformed(evt);
            }
        });
        jPanel1.add(btnregistrarusuario2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 350, 110, 40));

        txttelefono1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txttelefono1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Teléfono", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        jPanel1.add(txttelefono1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 280, 70));

        combotipousuario1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        combotipousuario1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar", "C.C", "C.E", "Pasaporte", "Nit", "Permiso Especial de Permanencia", "Otro" }));
        combotipousuario1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(3, 2, 3, 1, new java.awt.Color(0, 0, 0)), "Tipo de Documento", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18), new java.awt.Color(0, 102, 102))); // NOI18N
        combotipousuario1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combotipousuario1ActionPerformed(evt);
            }
        });
        jPanel1.add(combotipousuario1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 280, 70));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 920, 400));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON22 (22).jpg"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, 410, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ICON22 (22).jpg"))); // NOI18N
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-70, -20, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondode (3).jpg"))); // NOI18N
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 0, 680, 550));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/aparizao (1).jpg"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 430, 170, 120));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1019, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnregistrarusuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarusuarioActionPerformed
        String nombre = txtnombre.getText();
String apellido = txtapellido.getText();
String correo = txtcorreo.getText();
String correoD = txtcorreo1.getText();
String clave = txtclave.getText();
String tipousuario = combotipousuario.getSelectedItem().toString();
String cedula = txtcedula.getText();
String telefono = txttelefono.getText();
String telefonoD = txttelefono1.getText();
String tipoD = combotipousuario1.getSelectedItem().toString();

if (nombre.isEmpty() || apellido.isEmpty() || correo.isEmpty() || clave.isEmpty() || cedula.isEmpty() || telefono.isEmpty()) {
    JOptionPane.showMessageDialog(null, "Debe completar los datos");
} else {
    if (tipousuario.equalsIgnoreCase("Seleccionar") || tipoD.equalsIgnoreCase("Seleccionar") ) {
        JOptionPane.showMessageDialog(null, "Debe completar los campos de selección");
    } else {
        char[] pass = txtclave.getPassword();
        if (pass.length < 8) {
            JOptionPane.showMessageDialog(null, "La contraseña debe tener mínimo 8 caracteres");
        } else {
            String patronCorreo = "^[\\w._%+-]+@[\\w.-]{4,}\\.[a-zA-Z]{2,6}$";

        // Verificar si el correo coincide con el patrón
        if (!correo.matches(patronCorreo)) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un correo valido");
        } else {
            char[] io = txtcedula.getText().toCharArray();
            if (io.length < 4 || io.length > 10) {
                JOptionPane.showMessageDialog(null, "La cedula debe tener un mínimo de 4 caracteres y un máximo de 10");
            } else {
                char [] ex = txttelefono.getText().toCharArray();
                if (ex.length != 10) {
                    JOptionPane.showMessageDialog(null, "El telefono debe tener 10 caracteres");
                } else {
                    
                
        try {
            // Inserta primero en la tabla 'usuarios'
            String consultaUsuarios = "INSERT INTO usuarios (cedula, correo, clave, tipousuario) VALUES (?, ?, ?, ?)";
            java.sql.PreparedStatement psUsuarios = cn.prepareStatement(consultaUsuarios);
            psUsuarios.setString(1, cedula);
            psUsuarios.setString(2, correo);
            psUsuarios.setString(3, clave);
            psUsuarios.setString(4, tipousuario);
            int resultadoUsuarios = psUsuarios.executeUpdate();

            if (resultadoUsuarios > 0) {
                

                // Si es Nutricionista, inserta en 'nutricionistas'
                if (tipousuario.equalsIgnoreCase("Nutricionista")) {
                    String consultaNutricionista = "INSERT INTO nutricionistas (nombre, apellido, cedula, Tipo_Documento) VALUES (?, ?, ?, ?)";
                    java.sql.PreparedStatement psNutricionista = cn.prepareStatement(consultaNutricionista);
                    psNutricionista.setString(1, nombre);
                    psNutricionista.setString(2, apellido);
                    psNutricionista.setString(3, cedula);
                    psNutricionista.setString(4, tipoD);
                    psNutricionista.executeUpdate();
                }

                // Si es Deportista, inserta en 'deportistas'
                if (tipousuario.equalsIgnoreCase("Deportista")) {
                    String consultaDeportista = "INSERT INTO deportistas (nombre, apellido, cedula, Tipo_Documento) VALUES (?, ?, ?, ?)";
                    java.sql.PreparedStatement psDeportista = cn.prepareStatement(consultaDeportista);
                    psDeportista.setString(1, nombre);
                    psDeportista.setString(2, apellido);
                    psDeportista.setString(3, cedula);
                    psDeportista.setString(4, tipoD);
                    psDeportista.executeUpdate();
                }

                // Insertar en la tabla 'correos'
                String consultaCorreo = "INSERT INTO correos (cedula, correoU, correoD) VALUES (?, ?, ?)";
                java.sql.PreparedStatement psCorreo = cn.prepareStatement(consultaCorreo);
                psCorreo.setString(1, cedula);
                psCorreo.setString(2, correo);
                psCorreo.setString(3, correoD);
                int resultadoCorreo = psCorreo.executeUpdate();

                // Insertar en la tabla 'telefonos'
                if (resultadoCorreo > 0) {
                    String consultaTelefono = "INSERT INTO telefonos (cedula, telefonoU, telefonoD) VALUES (?, ?, ?)";
                    java.sql.PreparedStatement psTelefono = cn.prepareStatement(consultaTelefono);
                    psTelefono.setString(1, cedula);
                    psTelefono.setString(2, telefono);
                    psTelefono.setString(3, telefonoD);
                    int resultadoTelefono = psTelefono.executeUpdate();

                    if (resultadoTelefono > 0) {
                        JOptionPane.showMessageDialog(null, "Datos guardados correctamente");
                        limpiar();
                    } else {
                        JOptionPane.showMessageDialog(null, "No se pudo guardar el teléfono");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo guardar el correo");
                }

            } else {
                JOptionPane.showMessageDialog(null, "No se pudo guardar el usuario");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Formato de edad incorrecto: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo guardar usuario: " + e.getMessage());
        }
    }
            } } } }}

    }//GEN-LAST:event_btnregistrarusuarioActionPerformed

    private void combotipousuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combotipousuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combotipousuarioActionPerformed

    private void btnregistrarusuario2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarusuario2ActionPerformed
        limpiar();
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnregistrarusuario2ActionPerformed

    private void txtcorreo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcorreo1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcorreo1ActionPerformed

    private void combotipousuario1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combotipousuario1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combotipousuario1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        txtcorreo1.setVisible(true);
        jButton1.setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        txttelefono1.setVisible(true);
        jButton2.setVisible(false);
    }//GEN-LAST:event_jButton2ActionPerformed
    void limpiar() {
        txtcedula.setText("");
        txttelefono.setText("");
        txtnombre.setText("");
        txtapellido.setText("");
        txtcorreo.setText("");
        txtclave.setText("");
        txtcorreo1.setText("");
        txttelefono1.setText("");
        combotipousuario.setSelectedIndex(0);
        combotipousuario1.setSelectedIndex(0);
    }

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
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Registro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnregistrarusuario;
    private javax.swing.JButton btnregistrarusuario2;
    private javax.swing.JComboBox<String> combotipousuario;
    private javax.swing.JComboBox<String> combotipousuario1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtapellido;
    private javax.swing.JTextField txtcedula;
    private javax.swing.JPasswordField txtclave;
    private javax.swing.JTextField txtcorreo;
    private javax.swing.JTextField txtcorreo1;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txttelefono;
    private javax.swing.JTextField txttelefono1;
    // End of variables declaration//GEN-END:variables
}
