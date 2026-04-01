package GUI.Compra;

import Logica.CambioJFrame;
import Logica.Database;
import Logica.Datos;
import java.util.ArrayList;
import javax.swing.JPanel;

public class MisCompras extends javax.swing.JFrame {
    Database SQL = new Database();
    Datos Usuario = new Datos();
    public MisCompras() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Expositor = new javax.swing.JPanel();
        JPlantilla = new javax.swing.JPanel();
        nombre_lbl_edit = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        fecha_compra_edit = new javax.swing.JLabel();
        jCheckBox = new javax.swing.JCheckBox();
        jLabel4 = new javax.swing.JLabel();
        Adress_edit = new javax.swing.JLabel();
        price_lbl_edit = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        Seller_edit = new javax.swing.JLabel();
        TextPane_edit = new javax.swing.JTextPane();
        jLabel1 = new javax.swing.JLabel();
        fecha_llegada_edit = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(58, 58, 58));

        jPanel2.setBackground(new java.awt.Color(58, 58, 58));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 576, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 61, Short.MAX_VALUE)
        );

        jScrollPane1.setBackground(new java.awt.Color(58, 58, 58));
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        Expositor.setBackground(new java.awt.Color(58, 58, 58));
        Expositor.setLayout(new java.awt.GridLayout(2, 1, 0, 12));

        JPlantilla.setBackground(new java.awt.Color(60, 63, 64));
        JPlantilla.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.darkGray));
        JPlantilla.setMaximumSize(new java.awt.Dimension(489, 83));
        JPlantilla.setMinimumSize(new java.awt.Dimension(489, 83));

        nombre_lbl_edit.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        nombre_lbl_edit.setForeground(new java.awt.Color(187, 187, 186));
        nombre_lbl_edit.setText("nombre_lbl_edit");

        jLabel2.setForeground(new java.awt.Color(187, 187, 186));
        jLabel2.setText("Comprado en: ");

        fecha_compra_edit.setForeground(new java.awt.Color(187, 187, 186));
        fecha_compra_edit.setText("fecha_compra_edit");

        jCheckBox.setBackground(new java.awt.Color(58, 58, 58));
        jCheckBox.setSelected(true);
        jCheckBox.setEnabled(false);
        jCheckBox.setFocusable(false);
        jCheckBox.setOpaque(true);
        jCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBoxActionPerformed(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(187, 187, 186));
        jLabel4.setText("Destino: ");

        Adress_edit.setForeground(new java.awt.Color(187, 187, 186));
        Adress_edit.setText("Adress_edit");

        price_lbl_edit.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        price_lbl_edit.setForeground(new java.awt.Color(187, 187, 186));
        price_lbl_edit.setText("price_lbl_edit");

        jLabel19.setForeground(new java.awt.Color(187, 187, 186));
        jLabel19.setText("Vendedor:");

        Seller_edit.setForeground(new java.awt.Color(187, 187, 186));
        Seller_edit.setText("Seller_edit");

        TextPane_edit.setEditable(false);
        TextPane_edit.setBackground(new java.awt.Color(51, 51, 51));
        TextPane_edit.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        TextPane_edit.setForeground(new java.awt.Color(51, 51, 51));
        TextPane_edit.setText("textbox_edit");
        TextPane_edit.setDisabledTextColor(new java.awt.Color(140, 140, 141));
        TextPane_edit.setEnabled(false);

        jLabel1.setForeground(new java.awt.Color(187, 187, 186));
        jLabel1.setText("Llegada:");

        fecha_llegada_edit.setForeground(new java.awt.Color(187, 187, 186));
        fecha_llegada_edit.setText("fecha_llegada_edit");

        jLabel3.setForeground(new java.awt.Color(187, 187, 186));
        jLabel3.setText("Entregado");

        javax.swing.GroupLayout JPlantillaLayout = new javax.swing.GroupLayout(JPlantilla);
        JPlantilla.setLayout(JPlantillaLayout);
        JPlantillaLayout.setHorizontalGroup(
            JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPlantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JPlantillaLayout.createSequentialGroup()
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(nombre_lbl_edit)
                            .addComponent(jLabel4)
                            .addComponent(jLabel19))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Seller_edit)
                            .addComponent(Adress_edit)
                            .addGroup(JPlantillaLayout.createSequentialGroup()
                                .addComponent(fecha_compra_edit)
                                .addGap(48, 48, 48)
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(fecha_llegada_edit))))
                    .addGroup(JPlantillaLayout.createSequentialGroup()
                        .addComponent(TextPane_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(price_lbl_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(JPlantillaLayout.createSequentialGroup()
                                .addComponent(jCheckBox)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        JPlantillaLayout.setVerticalGroup(
            JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPlantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nombre_lbl_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(JPlantillaLayout.createSequentialGroup()
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(fecha_compra_edit)
                            .addComponent(jLabel1)
                            .addComponent(fecha_llegada_edit))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(Adress_edit))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(Seller_edit))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TextPane_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(JPlantillaLayout.createSequentialGroup()
                        .addComponent(price_lbl_edit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(JPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jCheckBox)
                            .addComponent(jLabel3))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Expositor.add(JPlantilla);

        jScrollPane1.setViewportView(Expositor);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE))
        );

        jMenu1.setText("Inicio");
        jMenu1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu1MouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Explorer");
        jMenu2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu2MouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu2);

        jMenu3.setText("Cuenta");

        jMenuItem1.setText("Wishlist");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem1);

        jMenuItem2.setText("Informacion");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem2);

        jMenuItem3.setText("Cerrar Sesión");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem3);

        jMenuBar1.add(jMenu3);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBoxActionPerformed
           
    }//GEN-LAST:event_jCheckBoxActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        JPlantilla.setVisible(false);
        Expositor.remove(JPlantilla);
        
        ArrayList usuario = SQL.Select_Arraylist("id_usuario", "db_dam.usuarios", "usuario = \"" + Usuario.getUsuario()+"\"");
        String user = usuario.get(0).toString().substring(1,usuario.get(0).toString().length()-1);
        System.out.print(user+"\n");
        ArrayList Productos = SQL.Select_Arraylist("*", "db_dam.compras", "usuario = "+user);
        
        ArrayList<JPanel>Clones = Datos.MisComprasJPanels(Expositor, JPlantilla, Productos);
        for(int i= 0;i < Clones.size();i++){
            Expositor.add(Clones.get(i));
            System.out.print("\nJPanel Añadido");
        }
    }//GEN-LAST:event_formWindowOpened

    private void jMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu1MouseClicked
        CambioJFrame.Inicio(this);
    }//GEN-LAST:event_jMenu1MouseClicked

    private void jMenu2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu2MouseClicked
        CambioJFrame.Explorer(this);
    }//GEN-LAST:event_jMenu2MouseClicked

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        CambioJFrame.Wishlist(this);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        CambioJFrame.InfoSesion(this);
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        CambioJFrame.CerrarSesion(this);
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    javax.swing.JLabel Adress_edit;
    javax.swing.JPanel Expositor;
    javax.swing.JPanel JPlantilla;
    javax.swing.JLabel Seller_edit;
    javax.swing.JTextPane TextPane_edit;
    javax.swing.JLabel fecha_compra_edit;
    javax.swing.JLabel fecha_llegada_edit;
    javax.swing.JCheckBox jCheckBox;
    javax.swing.JLabel jLabel1;
    javax.swing.JLabel jLabel19;
    javax.swing.JLabel jLabel2;
    javax.swing.JLabel jLabel3;
    javax.swing.JLabel jLabel4;
    javax.swing.JMenu jMenu1;
    javax.swing.JMenu jMenu2;
    javax.swing.JMenu jMenu3;
    javax.swing.JMenuBar jMenuBar1;
    javax.swing.JMenuItem jMenuItem1;
    javax.swing.JMenuItem jMenuItem2;
    javax.swing.JMenuItem jMenuItem3;
    javax.swing.JPanel jPanel1;
    javax.swing.JPanel jPanel2;
    javax.swing.JScrollPane jScrollPane1;
    javax.swing.JLabel nombre_lbl_edit;
    javax.swing.JLabel price_lbl_edit;
    // End of variables declaration//GEN-END:variables
}
