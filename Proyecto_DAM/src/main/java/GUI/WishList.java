package GUI;

import Logica.CambioJFrame;
import Logica.Database;
import Logica.Datos;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class WishList extends javax.swing.JFrame {
    Database SQL = new Database();
    Datos datos = new Datos();
    public WishList() {
        JFrame JFrameActual = this;
        this.hyperlinkListener = new MouseListener(){
            @Override
            public void mouseClicked(MouseEvent e) {
                ArrayList<ArrayList> Productos = Datos.GetProductosEnPantalla();
                JLabel Disparador = (JLabel) e.getComponent();
                JPanel PanelProducto = (JPanel)Disparador.getParent();
                JPanel ContenedorGrid = (JPanel) PanelProducto.getParent();
                for(int i=0; i!=ContenedorGrid.getComponentCount() ;i++){
                    if(ContenedorGrid.getComponent(i) == PanelProducto){
                        
                       String Id_prod = Productos.get(i).get(6).toString();
                       CambioJFrame.VistaProductos(JFrameActual,Id_prod);
                       break;
                    }
                }
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                JLabel Disparador = (JLabel) e.getSource();
                Color Cambio = new Color(0,153,204);
                Disparador.setForeground(Cambio);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                JLabel Disparador = (JLabel) e.getSource();
                Color Original = new Color(187,187,187);
                Disparador.setForeground(Original);
            }
            @Override
            public void mousePressed(MouseEvent e) {
                
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                
            }
        };
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Display_wishlist = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        expositor = new javax.swing.JPanel();
        PanelPlantilla = new javax.swing.JPanel();
        img_edit = new javax.swing.JLabel();
        nombre_edit = new javax.swing.JLabel();
        precio_edit = new javax.swing.JLabel();
        km_lbl = new javax.swing.JLabel();
        km_edit = new javax.swing.JLabel();
        year_lbl = new javax.swing.JLabel();
        año_edit = new javax.swing.JLabel();
        TextPane_edit = new javax.swing.JTextPane();
        jPanel3 = new javax.swing.JPanel();
        jMenuBar2 = new javax.swing.JMenuBar();
        Inicio_button = new javax.swing.JMenu();
        Explorer_button = new javax.swing.JMenu();
        jMenu1 = new javax.swing.JMenu();
        jMenu3 = new javax.swing.JMenu();
        Info_button = new javax.swing.JMenuItem();
        Logout_button = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(58, 58, 58));

        jPanel2.setBackground(new java.awt.Color(58, 58, 58));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(187, 187, 186));
        jLabel2.setText("Wishlist");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        Display_wishlist.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Display_wishlist.setForeground(new java.awt.Color(187, 187, 186));
        Display_wishlist.setText("Elementos en tu wishlist (x).");

        jSeparator1.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator1.setForeground(new java.awt.Color(80, 82, 83));

        jScrollPane1.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));

        expositor.setBackground(new java.awt.Color(58, 58, 58));
        expositor.setLayout(new java.awt.GridLayout(2, 1));

        PanelPlantilla.setBackground(new java.awt.Color(102, 102, 102));
        PanelPlantilla.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.darkGray));
        PanelPlantilla.setOpaque(false);

        img_edit.setBackground(new java.awt.Color(102, 102, 102));
        img_edit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        img_edit.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo1.png")); // NOI18N
        img_edit.setText("image_edit");
        img_edit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, null, new java.awt.Color(153, 153, 153), new java.awt.Color(0, 0, 0), new java.awt.Color(102, 102, 102)));

        nombre_edit.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        nombre_edit.setForeground(new java.awt.Color(187, 187, 186));
        nombre_edit.setText("name_edit");

        precio_edit.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        precio_edit.setForeground(new java.awt.Color(187, 187, 186));
        precio_edit.setText("price_edit");

        km_lbl.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        km_lbl.setForeground(new java.awt.Color(187, 187, 186));
        km_lbl.setText("Kilometraje:");

        km_edit.setBackground(new java.awt.Color(51, 51, 51));
        km_edit.setForeground(new java.awt.Color(187, 187, 186));
        km_edit.setText("km_edit");

        year_lbl.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        year_lbl.setForeground(new java.awt.Color(187, 187, 186));
        year_lbl.setText("Año:");

        año_edit.setForeground(new java.awt.Color(187, 187, 186));
        año_edit.setText("year_edit");

        TextPane_edit.setEditable(false);
        TextPane_edit.setBackground(new java.awt.Color(51, 51, 51));
        TextPane_edit.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        TextPane_edit.setForeground(new java.awt.Color(51, 51, 51));
        TextPane_edit.setText("textbox_edit");
        TextPane_edit.setDisabledTextColor(new java.awt.Color(140, 140, 141));
        TextPane_edit.setEnabled(false);

        javax.swing.GroupLayout PanelPlantillaLayout = new javax.swing.GroupLayout(PanelPlantilla);
        PanelPlantilla.setLayout(PanelPlantillaLayout);
        PanelPlantillaLayout.setHorizontalGroup(
            PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TextPane_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PanelPlantillaLayout.createSequentialGroup()
                        .addComponent(img_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                                .addComponent(year_lbl)
                                .addGap(18, 18, 18)
                                .addComponent(año_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(nombre_edit, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE)
                            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                                .addComponent(km_lbl)
                                .addGap(18, 18, 18)
                                .addComponent(km_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(precio_edit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
        );
        PanelPlantillaLayout.setVerticalGroup(
            PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelPlantillaLayout.createSequentialGroup()
                        .addComponent(nombre_edit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(precio_edit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(km_lbl)
                            .addComponent(km_edit))
                        .addGap(18, 18, 18)
                        .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(year_lbl)
                            .addComponent(año_edit)))
                    .addComponent(img_edit))
                .addGap(12, 12, 12)
                .addComponent(TextPane_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        expositor.add(PanelPlantilla);

        jScrollPane1.setViewportView(expositor);

        jPanel3.setBackground(new java.awt.Color(58, 58, 58));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 14, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Display_wishlist)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Display_wishlist)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 404, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        Inicio_button.setText("Inicio");
        Inicio_button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Inicio_buttonMouseClicked(evt);
            }
        });
        jMenuBar2.add(Inicio_button);

        Explorer_button.setText("Explorer");
        Explorer_button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Explorer_buttonMouseClicked(evt);
            }
        });
        jMenuBar2.add(Explorer_button);

        jMenu1.setText("Mis compras");
        jMenu1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu1MouseClicked(evt);
            }
        });
        jMenuBar2.add(jMenu1);

        jMenu3.setText("Cuenta");

        Info_button.setText("Información");
        Info_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Info_buttonActionPerformed(evt);
            }
        });
        jMenu3.add(Info_button);

        Logout_button.setText("Cerrar Sesión");
        Logout_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Logout_buttonActionPerformed(evt);
            }
        });
        jMenu3.add(Logout_button);

        jMenuBar2.add(jMenu3);

        setJMenuBar(jMenuBar2);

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
    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        expositor.remove(PanelPlantilla);
        ArrayList<ArrayList> userid = SQL.Select_Arraylist("id_usuario", "db_dam.usuarios", "usuario = " + '"' + datos.getUsuario() + '"' + " AND contraseña = " + '"' + datos.getContraseña() + '"');       
        //Conseguir los productos de la wishlist
        String Select = "producto_armado.*";
        String Tabla = "producto_armado,db_dam.wishlist";
        String Where = "producto_armado.id_producto = wishlist.producto and wishlist.usuario = "+ userid.get(0).get(0).toString();
        ArrayList<ArrayList> info_productos = SQL.Select_Arraylist(Select,Tabla,Where);
        Datos.SetProductosEnPantalla(info_productos);
        Display_wishlist.setText("Elementos en tu wishlist ("+info_productos.size()+").");
        //clonacion e inserción de paneles
        ArrayList<JPanel>Clones = Datos.ExplorerJPanels(expositor, PanelPlantilla, info_productos,hyperlinkListener);
        for(int i= 0;i < Clones.size();i++){
            expositor.add(Clones.get(i));
        }
        //actualiza el explorador
        expositor.revalidate();
        expositor.repaint();
    }//GEN-LAST:event_formWindowOpened

    private void Info_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Info_buttonActionPerformed
        CambioJFrame.InfoSesion(this);
    }//GEN-LAST:event_Info_buttonActionPerformed

    private void Logout_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Logout_buttonActionPerformed
        CambioJFrame.CerrarSesion(this);
    }//GEN-LAST:event_Logout_buttonActionPerformed

    private void Explorer_buttonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Explorer_buttonMouseClicked
        CambioJFrame.Explorer(this);
    }//GEN-LAST:event_Explorer_buttonMouseClicked

    private void Inicio_buttonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Inicio_buttonMouseClicked
        CambioJFrame.Inicio(this);
    }//GEN-LAST:event_Inicio_buttonMouseClicked

    private void jMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu1MouseClicked
       CambioJFrame.Myprod(this);
    }//GEN-LAST:event_jMenu1MouseClicked
    
    public MouseListener hyperlinkListener;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Display_wishlist;
    private javax.swing.JMenu Explorer_button;
    private javax.swing.JMenuItem Info_button;
    private javax.swing.JMenu Inicio_button;
    private javax.swing.JMenuItem Logout_button;
    public javax.swing.JPanel PanelPlantilla;
    private javax.swing.JTextPane TextPane_edit;
    private javax.swing.JLabel año_edit;
    private javax.swing.JPanel expositor;
    private javax.swing.JLabel img_edit;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel km_edit;
    private javax.swing.JLabel km_lbl;
    private javax.swing.JLabel nombre_edit;
    private javax.swing.JLabel precio_edit;
    private javax.swing.JLabel year_lbl;
    // End of variables declaration//GEN-END:variables
}
