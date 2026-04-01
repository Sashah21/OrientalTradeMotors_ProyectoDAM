package GUI.Inicio_Registro;


import Logica.Datos;
import Logica.CambioJFrame;
import Logica.Database;
import javax.swing.JOptionPane;


public class Register extends javax.swing.JFrame {     
    public Register() {
        initComponents();
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Form_LabelText = new javax.swing.JPanel();
        Nombre_label = new javax.swing.JLabel();
        Texto_Nombre = new javax.swing.JTextField();
        Apellido_label = new javax.swing.JLabel();
        Texto_Apellido = new javax.swing.JTextField();
        Usuario_label = new javax.swing.JLabel();
        Texto_Usuario = new javax.swing.JTextField();
        Email_label = new javax.swing.JLabel();
        Texto_Email = new javax.swing.JTextField();
        Passw_label = new javax.swing.JLabel();
        Texto_Contraseña = new javax.swing.JPasswordField();
        Passw_label1 = new javax.swing.JLabel();
        Texto_ConfirmContr = new javax.swing.JPasswordField();
        Box_Title = new javax.swing.JPanel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        Titulo = new javax.swing.JLabel();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        jPanel1 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        back_acc = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        Confirm_acc = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("OTM Register 1.0.0");
        setMinimumSize(new java.awt.Dimension(800, 500));
        setUndecorated(true);
        setResizable(false);

        Form_LabelText.setBackground(new java.awt.Color(60, 63, 64));
        Form_LabelText.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Nombre_label.setBackground(new java.awt.Color(102, 102, 102));
        Nombre_label.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        Nombre_label.setForeground(new java.awt.Color(204, 204, 204));
        Nombre_label.setText("Nombre");
        Form_LabelText.add(Nombre_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, 53, -1));

        Texto_Nombre.setBackground(new java.awt.Color(102, 102, 102));
        Texto_Nombre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Texto_Nombre.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Texto_Nombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Texto_NombreActionPerformed(evt);
            }
        });
        Form_LabelText.add(Texto_Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 120, -1));

        Apellido_label.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        Apellido_label.setForeground(new java.awt.Color(204, 204, 204));
        Apellido_label.setText("Apellido");
        Form_LabelText.add(Apellido_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 100, -1, -1));

        Texto_Apellido.setBackground(new java.awt.Color(102, 102, 102));
        Texto_Apellido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Texto_Apellido.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Texto_Apellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Texto_ApellidoActionPerformed(evt);
            }
        });
        Form_LabelText.add(Texto_Apellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 120, -1));

        Usuario_label.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        Usuario_label.setForeground(new java.awt.Color(204, 204, 204));
        Usuario_label.setText("Usuario");
        Form_LabelText.add(Usuario_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 150, 60, -1));

        Texto_Usuario.setBackground(new java.awt.Color(102, 102, 102));
        Texto_Usuario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Texto_Usuario.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Texto_Usuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Texto_UsuarioActionPerformed(evt);
            }
        });
        Form_LabelText.add(Texto_Usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 170, 260, -1));

        Email_label.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        Email_label.setForeground(new java.awt.Color(204, 204, 204));
        Email_label.setText("Correo electrónico");
        Form_LabelText.add(Email_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 200, -1, -1));

        Texto_Email.setBackground(new java.awt.Color(102, 102, 102));
        Texto_Email.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Texto_Email.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Texto_Email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Texto_EmailActionPerformed(evt);
            }
        });
        Form_LabelText.add(Texto_Email, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 220, 260, -1));

        Passw_label.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        Passw_label.setForeground(new java.awt.Color(204, 204, 204));
        Passw_label.setText("Contraseña");
        Form_LabelText.add(Passw_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 250, -1, -1));

        Texto_Contraseña.setBackground(new java.awt.Color(102, 102, 102));
        Texto_Contraseña.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Texto_Contraseña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Texto_ContraseñaActionPerformed(evt);
            }
        });
        Form_LabelText.add(Texto_Contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 270, 260, -1));

        Passw_label1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        Passw_label1.setForeground(new java.awt.Color(204, 204, 204));
        Passw_label1.setText("Confirmar Contraseña");
        Form_LabelText.add(Passw_label1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 300, -1, -1));

        Texto_ConfirmContr.setBackground(new java.awt.Color(102, 102, 102));
        Texto_ConfirmContr.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Texto_ConfirmContr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Texto_ConfirmContrActionPerformed(evt);
            }
        });
        Form_LabelText.add(Texto_ConfirmContr, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 320, 260, -1));

        Box_Title.setOpaque(false);
        Box_Title.setLayout(new javax.swing.BoxLayout(Box_Title, javax.swing.BoxLayout.LINE_AXIS));
        Box_Title.add(filler1);

        Titulo.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        Titulo.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Logo\\OTM_NB_BLWH.png")); // NOI18N
        Box_Title.add(Titulo);
        Box_Title.add(filler2);

        Form_LabelText.add(Box_Title, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, 450, 55));

        jPanel1.setOpaque(false);
        jPanel1.setLayout(null);

        jSeparator1.setBackground(new java.awt.Color(60, 63, 63));
        jSeparator1.setForeground(new java.awt.Color(80, 82, 82));
        jPanel1.add(jSeparator1);
        jSeparator1.setBounds(10, 20, 90, 10);

        jSeparator2.setBackground(new java.awt.Color(60, 63, 63));
        jSeparator2.setForeground(new java.awt.Color(80, 82, 82));
        jPanel1.add(jSeparator2);
        jSeparator2.setBounds(200, 20, 90, 10);

        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Registrarse con");
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(jLabel1);
        jLabel1.setBounds(100, 10, 100, 16);

        jButton1.setBackground(new java.awt.Color(102, 102, 102));
        jButton1.setMaximumSize(new java.awt.Dimension(100, 40));
        jButton1.setPreferredSize(new java.awt.Dimension(80, 30));
        jPanel1.add(jButton1);
        jButton1.setBounds(20, 40, 80, 30);

        jButton2.setBackground(new java.awt.Color(102, 102, 102));
        jButton2.setMaximumSize(new java.awt.Dimension(100, 40));
        jButton2.setPreferredSize(new java.awt.Dimension(80, 30));
        jPanel1.add(jButton2);
        jButton2.setBounds(110, 40, 80, 30);

        jButton3.setBackground(new java.awt.Color(102, 102, 102));
        jButton3.setPreferredSize(new java.awt.Dimension(80, 30));
        jPanel1.add(jButton3);
        jButton3.setBounds(200, 40, 80, 30);

        Form_LabelText.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 420, 310, 70));

        back_acc.setBackground(new java.awt.Color(102, 102, 102));
        back_acc.setForeground(new java.awt.Color(255, 255, 255));
        back_acc.setText("Volver");
        back_acc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_accActionPerformed(evt);
            }
        });
        Form_LabelText.add(back_acc, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 390, -1, -1));

        jCheckBox1.setBackground(new java.awt.Color(60, 63, 64));
        jCheckBox1.setForeground(new java.awt.Color(204, 204, 204));
        jCheckBox1.setText("He leído y acepto los Términos y condiciones de uso");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        Form_LabelText.add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 360, -1, -1));

        Confirm_acc.setBackground(new java.awt.Color(102, 102, 102));
        Confirm_acc.setForeground(new java.awt.Color(255, 255, 255));
        Confirm_acc.setText("Crear cuenta");
        Confirm_acc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Confirm_accActionPerformed(evt);
            }
        });
        Form_LabelText.add(Confirm_acc, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 390, 150, -1));

        getContentPane().add(Form_LabelText, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Texto_NombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Texto_NombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Texto_NombreActionPerformed

    private void Texto_ApellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Texto_ApellidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Texto_ApellidoActionPerformed

    private void Texto_EmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Texto_EmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Texto_EmailActionPerformed

    private void Confirm_accActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Confirm_accActionPerformed
        String password = new String(Texto_Contraseña.getPassword());
        String confirm_password = new String(Texto_ConfirmContr.getPassword());
        String Nombre = Texto_Nombre.getText();
        String Apellido = Texto_Apellido.getText();
        String Usuario = Texto_Usuario.getText();
        String Email = Texto_Email.getText();
        if (password.equals(confirm_password)){
            String Contraseña = password;
            try{
                if(Datos.VerificarDatos(Nombre, Apellido, Usuario, Email, Contraseña)){
                    Database Registro_nuevo = new Database();
                    String[] datos = {Nombre,Apellido,Usuario,Email,Contraseña};
                    String[] Columnas = {"nombre","apellido","usuario", "email", "contraseña"};
                    Registro_nuevo.SentenciaInsert("`db_dam`.`usuarios`", Columnas , datos);
                    JOptionPane.showMessageDialog(null,"La cuenta ha sido creada.");
                    CambioJFrame.InicioSesion(this);
                }
            }catch(Exception e){
                JOptionPane.showMessageDialog(null,"Ha ocurrido un error al crear la cuenta.");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Error, las contraseñas no coinciden");
        }        
        

    }//GEN-LAST:event_Confirm_accActionPerformed

    private void back_accActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_accActionPerformed
        CambioJFrame.InicioSesion(this);
    }//GEN-LAST:event_back_accActionPerformed

    private void Texto_ContraseñaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Texto_ContraseñaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Texto_ContraseñaActionPerformed

    private void Texto_ConfirmContrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Texto_ConfirmContrActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Texto_ConfirmContrActionPerformed

    private void Texto_UsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Texto_UsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Texto_UsuarioActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox1ActionPerformed
    
   
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Apellido_label;
    private javax.swing.JPanel Box_Title;
    private javax.swing.JButton Confirm_acc;
    private javax.swing.JLabel Email_label;
    private javax.swing.JPanel Form_LabelText;
    private javax.swing.JLabel Nombre_label;
    private javax.swing.JLabel Passw_label;
    private javax.swing.JLabel Passw_label1;
    private javax.swing.JTextField Texto_Apellido;
    private javax.swing.JPasswordField Texto_ConfirmContr;
    private javax.swing.JPasswordField Texto_Contraseña;
    private javax.swing.JTextField Texto_Email;
    private javax.swing.JTextField Texto_Nombre;
    private javax.swing.JTextField Texto_Usuario;
    private javax.swing.JLabel Titulo;
    private javax.swing.JLabel Usuario_label;
    private javax.swing.JButton back_acc;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    // End of variables declaration//GEN-END:variables
}
