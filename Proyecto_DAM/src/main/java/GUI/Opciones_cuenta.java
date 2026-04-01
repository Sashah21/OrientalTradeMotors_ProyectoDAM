
package GUI;

import Logica.Database;
import Logica.Datos;
import Logica.CambioJFrame;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Opciones_cuenta extends javax.swing.JFrame {
    Database DB = new Database();
    Datos Data = new Datos();
    public Opciones_cuenta() {
        initComponents();
        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        UserLabelSup = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        Laypanel = new javax.swing.JPanel();
        NombreLabel = new javax.swing.JLabel();
        Name_datoDB = new javax.swing.JLabel();
        NameField = new javax.swing.JTextField();
        ApellidoLabel = new javax.swing.JLabel();
        Surname_datoDB = new javax.swing.JLabel();
        SurnameField = new javax.swing.JTextField();
        UsuarioLabel = new javax.swing.JLabel();
        User_datoDB = new javax.swing.JLabel();
        UserField = new javax.swing.JTextField();
        EmailLabel = new javax.swing.JLabel();
        Email_datoDB = new javax.swing.JLabel();
        EmailField = new javax.swing.JTextField();
        ContrLabel = new javax.swing.JLabel();
        PassField = new javax.swing.JPasswordField();
        ExitButton = new javax.swing.JButton();
        DataButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(98, 98, 98));
        jPanel2.setPreferredSize(new java.awt.Dimension(380, 403));

        UserLabelSup.setFont(new java.awt.Font("Roboto Black", 0, 24)); // NOI18N
        UserLabelSup.setText("Username");

        jPanel1.setBackground(new java.awt.Color(58, 58, 58));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Laypanel.setOpaque(false);
        Laypanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        NombreLabel.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        NombreLabel.setForeground(new java.awt.Color(204, 204, 204));
        NombreLabel.setText("Nombre");
        Laypanel.add(NombreLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, -1, -1));

        Name_datoDB.setForeground(new java.awt.Color(204, 204, 204));
        Name_datoDB.setText("Name");
        Laypanel.add(Name_datoDB, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, -1, -1));

        NameField.setBackground(new java.awt.Color(31, 33, 36));
        NameField.setForeground(new java.awt.Color(204, 204, 204));
        NameField.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Laypanel.add(NameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 30, 160, -1));

        ApellidoLabel.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ApellidoLabel.setForeground(new java.awt.Color(204, 204, 204));
        ApellidoLabel.setText("Apellido");
        Laypanel.add(ApellidoLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, -1, -1));

        Surname_datoDB.setForeground(new java.awt.Color(204, 204, 204));
        Surname_datoDB.setText("Surname");
        Laypanel.add(Surname_datoDB, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        SurnameField.setBackground(new java.awt.Color(31, 33, 36));
        SurnameField.setForeground(new java.awt.Color(204, 204, 204));
        SurnameField.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        SurnameField.setName(""); // NOI18N
        SurnameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SurnameFieldActionPerformed(evt);
            }
        });
        Laypanel.add(SurnameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 90, 160, -1));

        UsuarioLabel.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        UsuarioLabel.setForeground(new java.awt.Color(204, 204, 204));
        UsuarioLabel.setText("Usuario ");
        Laypanel.add(UsuarioLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        User_datoDB.setForeground(new java.awt.Color(204, 204, 204));
        User_datoDB.setText("User");
        Laypanel.add(User_datoDB, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));

        UserField.setBackground(new java.awt.Color(31, 33, 36));
        UserField.setForeground(new java.awt.Color(204, 204, 204));
        UserField.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        UserField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UserFieldActionPerformed(evt);
            }
        });
        Laypanel.add(UserField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 150, 160, -1));

        EmailLabel.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        EmailLabel.setForeground(new java.awt.Color(204, 204, 204));
        EmailLabel.setText("Correo electrónico");
        Laypanel.add(EmailLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, -1, -1));

        Email_datoDB.setForeground(new java.awt.Color(204, 204, 204));
        Email_datoDB.setText("Email");
        Laypanel.add(Email_datoDB, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, -1, -1));

        EmailField.setBackground(new java.awt.Color(31, 33, 36));
        EmailField.setForeground(new java.awt.Color(204, 204, 204));
        EmailField.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Laypanel.add(EmailField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 210, 160, -1));

        ContrLabel.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        ContrLabel.setForeground(new java.awt.Color(204, 204, 204));
        ContrLabel.setText("Cambiar Contraseña");
        Laypanel.add(ContrLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, -1, -1));

        PassField.setBackground(new java.awt.Color(31, 33, 36));
        PassField.setForeground(new java.awt.Color(204, 204, 204));
        PassField.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Laypanel.add(PassField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 270, 160, -1));

        ExitButton.setBackground(new java.awt.Color(102, 102, 102));
        ExitButton.setForeground(new java.awt.Color(204, 204, 204));
        ExitButton.setText("Volver");
        ExitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitButtonActionPerformed(evt);
            }
        });
        Laypanel.add(ExitButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, -1, -1));

        DataButton.setBackground(new java.awt.Color(13, 79, 145));
        DataButton.setForeground(new java.awt.Color(204, 204, 204));
        DataButton.setText("Cambiar Datos");
        DataButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DataButtonActionPerformed(evt);
            }
        });
        Laypanel.add(DataButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 310, 120, -1));

        jPanel1.add(Laypanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 380, 370));

        jLabel1.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        jLabel1.setText("Cambio de información");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(UserLabelSup)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(UserLabelSup)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 369, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(134, 134, 134))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 409, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        updatepage();
    }//GEN-LAST:event_formWindowOpened

    private void DataButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DataButtonActionPerformed
        int Confirmar = JOptionPane.showConfirmDialog(null, "¿Esta seguro de la actualización de datos?", "Advertencia", JOptionPane.YES_NO_OPTION,JOptionPane.INFORMATION_MESSAGE);
        if(Confirmar == 0){
            //Declaracion de variables
            String[] Campos = {UserField.getText(),new String(PassField.getPassword()),NameField.getText(),SurnameField.getText(),EmailField.getText()};
            String[] Respaldo = {Data.getUsuario(), Data.getContraseña(), Name_datoDB.getText(), Surname_datoDB.getText(), Email_datoDB.getText()};
            String[] CampoSentencia = {"usuario","contraseña","nombre","apellido","email"};
            String[] DatosSentencia = Datos.OpcionesDatos(Campos, Respaldo);
            String SetUpdate = Datos.FormatoUpdate(CampoSentencia, DatosSentencia);
            System.out.print(SetUpdate);
            boolean sentencia = DB.SentenciaUpdate("`db_dam`.`usuarios`",SetUpdate, "usuario = " + "\"" +Data.getUsuario() + "\"" + " AND contraseña = " + "\"" + Data.getContraseña()+ "\"");
            if (sentencia == true){
                JOptionPane.showMessageDialog(null, "Los datos se han actualizado correctamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
                updatepage();
            }
        }
    }//GEN-LAST:event_DataButtonActionPerformed

    private void ExitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitButtonActionPerformed
        int Salir = JOptionPane.showConfirmDialog(null, "Los datos no acutalizados se perderán, ¿Desea continuar?", "Advertencia", JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if (Salir == 0){
            CambioJFrame.Inicio(this);
        }
    }//GEN-LAST:event_ExitButtonActionPerformed

    private void UserFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UserFieldActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_UserFieldActionPerformed

    private void SurnameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SurnameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SurnameFieldActionPerformed
    private void updatepage(){
        ArrayList<ArrayList> FstData = DB.Select_Arraylist("nombre,apellido,usuario,email",
                                                      "`db_dam`.`usuarios`",
                                                      "usuario = " + "\"" +Data.getUsuario()+ "\"" + " AND contraseña = " + "\"" + Data.getContraseña()+ "\"");
        System.out.print(FstData.toString()+"\n");
        JLabel DatosDB[] = {Name_datoDB,Surname_datoDB,User_datoDB,Email_datoDB};
        int i= 0;
        for(JLabel Campo: DatosDB){
            Campo.setText(FstData.get(0).get(i).toString());
            i++;
        }
        UserLabelSup.setText(FstData.get(0).get(2).toString());
        Laypanel.revalidate();
        Laypanel.repaint();
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ApellidoLabel;
    private javax.swing.JLabel ContrLabel;
    private javax.swing.JButton DataButton;
    private javax.swing.JTextField EmailField;
    private javax.swing.JLabel EmailLabel;
    private javax.swing.JLabel Email_datoDB;
    private javax.swing.JButton ExitButton;
    private javax.swing.JPanel Laypanel;
    private javax.swing.JTextField NameField;
    private javax.swing.JLabel Name_datoDB;
    private javax.swing.JLabel NombreLabel;
    private javax.swing.JPasswordField PassField;
    private javax.swing.JTextField SurnameField;
    private javax.swing.JLabel Surname_datoDB;
    private javax.swing.JTextField UserField;
    private javax.swing.JLabel UserLabelSup;
    private javax.swing.JLabel User_datoDB;
    private javax.swing.JLabel UsuarioLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
