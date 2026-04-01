package GUI;

import Logica.CambioJFrame;
import Logica.Database;
import Logica.Datos;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class PaginaPrincipal extends javax.swing.JFrame {
    
    public PaginaPrincipal() {
        JFrame JFrameActual = this;
        this.hyperlinkListener = new MouseListener(){
            @Override
            public void mouseClicked(MouseEvent e) {
                ArrayList<ArrayList> Productos = Datos.getProductosDelMomento();
                JLabel Componente = (JLabel)e.getSource();
                int ProdIndexView = -1;
                if(Componente.getName().contains("Label")){
                    ProdIndexView = Integer.parseInt(Componente.getName().substring(5));
                }else if(Componente.getName().contains("Imagen")){
                    ProdIndexView = Integer.parseInt(Componente.getName().substring(6));
                }
                if (ProdIndexView != -1){
                String Id_prod = Productos.get(ProdIndexView).get(4).toString();
                CambioJFrame.VistaProductos(JFrameActual, Id_prod);
                }else{
                System.out.print("La variable no ha cambiado");
                }
            }
            @Override
            public void mousePressed(MouseEvent e) {
            }
            @Override
            public void mouseReleased(MouseEvent e) {
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                JLabel Activador = (JLabel)e.getSource();
                if(Activador.getName().contains("Label")){
                    Color Cambio = new Color(0,153,204);
                    Activador.setForeground(Cambio);
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                JLabel Activador = (JLabel)e.getSource();
                if(Activador.getName().contains("Label")){
                    JLabel Disparador = (JLabel) e.getSource();
                    Color Original = new Color(187,187,186);
                    Disparador.setForeground(Original);
                }
                
            }
        };
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Topbar = new javax.swing.JPanel();
        filler7 = new javax.swing.Box.Filler(new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 32767));
        filler8 = new javax.swing.Box.Filler(new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 32767));
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        Logo_Top = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(20, 0), new java.awt.Dimension(20, 0), new java.awt.Dimension(32767, 0));
        filler9 = new javax.swing.Box.Filler(new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 32767));
        filler5 = new javax.swing.Box.Filler(new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 0), new java.awt.Dimension(15, 32767));
        AbsoluteJPanel = new javax.swing.JPanel();
        LabelTitle = new javax.swing.JPanel();
        Label_info_offer = new javax.swing.JLabel();
        Grid_main_panel = new javax.swing.JPanel();
        JPplantilla = new javax.swing.JPanel();
        Image_edit = new javax.swing.JLabel();
        Carname_edit = new javax.swing.JLabel();
        Price_edit = new javax.swing.JLabel();
        Ofertade_label = new javax.swing.JLabel();
        Owner_edit = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        Image_edit1 = new javax.swing.JLabel();
        Carname_edit1 = new javax.swing.JLabel();
        Price_edit1 = new javax.swing.JLabel();
        Ofertade_label1 = new javax.swing.JLabel();
        Owner_edit1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        Image_edit2 = new javax.swing.JLabel();
        Carname_edit2 = new javax.swing.JLabel();
        Price_edit2 = new javax.swing.JLabel();
        Ofertade_label2 = new javax.swing.JLabel();
        Owner_edit2 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        Image_edit3 = new javax.swing.JLabel();
        Carname_edit3 = new javax.swing.JLabel();
        Price_edit3 = new javax.swing.JLabel();
        Ofertade_label3 = new javax.swing.JLabel();
        Owner_edit3 = new javax.swing.JLabel();
        Background_main = new javax.swing.JLabel();
        Menubar = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        Menubar_search = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        Menubar_acc = new javax.swing.JMenu();
        Wishlist_button = new javax.swing.JMenuItem();
        Menubar_acc_info = new javax.swing.JMenuItem();
        Menubar_acc_logout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(704, 547));
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        Topbar.setBackground(new java.awt.Color(59, 8, 8));
        Topbar.setForeground(new java.awt.Color(59, 8, 8));
        Topbar.setLayout(new javax.swing.BoxLayout(Topbar, javax.swing.BoxLayout.LINE_AXIS));
        Topbar.add(filler7);
        Topbar.add(filler8);
        Topbar.add(filler2);

        Logo_Top.setFont(new java.awt.Font("Roboto Black", 0, 18)); // NOI18N
        Logo_Top.setPreferredSize(new java.awt.Dimension(179, 40));
        Topbar.add(Logo_Top);
        Topbar.add(filler1);
        Topbar.add(filler9);
        Topbar.add(filler5);

        AbsoluteJPanel.setBackground(new java.awt.Color(60, 63, 64));
        AbsoluteJPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LabelTitle.setOpaque(false);
        LabelTitle.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Label_info_offer.setBackground(new java.awt.Color(187, 187, 187));
        Label_info_offer.setFont(new java.awt.Font("Roboto Black", 0, 24)); // NOI18N
        Label_info_offer.setForeground(new java.awt.Color(204, 204, 204));
        Label_info_offer.setText("Ofertas del momento");
        LabelTitle.add(Label_info_offer, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 0, -1, 30));

        AbsoluteJPanel.add(LabelTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 600, 30));

        Grid_main_panel.setForeground(new java.awt.Color(62, 66, 68));
        Grid_main_panel.setOpaque(false);
        Grid_main_panel.setLayout(new java.awt.GridLayout(2, 2, 50, 50));

        JPplantilla.setBackground(new java.awt.Color(51, 51, 51));
        JPplantilla.setMaximumSize(new java.awt.Dimension(230, 158));
        JPplantilla.setMinimumSize(new java.awt.Dimension(230, 158));
        JPplantilla.setPreferredSize(new java.awt.Dimension(230, 158));

        Image_edit.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo18.png")); // NOI18N
        Image_edit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Carname_edit.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Carname_edit.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit.setText("Nombrecoche");
        Carname_edit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Price_edit.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Price_edit.setForeground(new java.awt.Color(187, 187, 186));
        Price_edit.setText("DineroLabel");

        Ofertade_label.setForeground(new java.awt.Color(187, 187, 186));
        Ofertade_label.setText("Oferta de:");

        Owner_edit.setForeground(new java.awt.Color(187, 187, 186));
        Owner_edit.setText("Dueñonombre");

        javax.swing.GroupLayout JPplantillaLayout = new javax.swing.GroupLayout(JPplantilla);
        JPplantilla.setLayout(JPplantillaLayout);
        JPplantillaLayout.setHorizontalGroup(
            JPplantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPplantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JPplantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JPplantillaLayout.createSequentialGroup()
                        .addComponent(Carname_edit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                        .addComponent(Price_edit)
                        .addGap(17, 17, 17))
                    .addGroup(JPplantillaLayout.createSequentialGroup()
                        .addGroup(JPplantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JPplantillaLayout.createSequentialGroup()
                                .addComponent(Ofertade_label)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Owner_edit))
                            .addComponent(Image_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        JPplantillaLayout.setVerticalGroup(
            JPplantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JPplantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Image_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JPplantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Carname_edit)
                    .addComponent(Price_edit))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(JPplantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Ofertade_label)
                    .addComponent(Owner_edit))
                .addContainerGap())
        );

        Grid_main_panel.add(JPplantilla);

        jPanel5.setBackground(new java.awt.Color(51, 51, 51));
        jPanel5.setMaximumSize(new java.awt.Dimension(230, 158));
        jPanel5.setMinimumSize(new java.awt.Dimension(230, 158));

        Image_edit1.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo18.png")); // NOI18N
        Image_edit1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Carname_edit1.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Carname_edit1.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit1.setText("Nombrecoche");
        Carname_edit1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Price_edit1.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Price_edit1.setForeground(new java.awt.Color(187, 187, 186));
        Price_edit1.setText("DineroLabel");

        Ofertade_label1.setForeground(new java.awt.Color(187, 187, 186));
        Ofertade_label1.setText("Oferta de:");

        Owner_edit1.setForeground(new java.awt.Color(187, 187, 186));
        Owner_edit1.setText("Dueñonombre");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(Carname_edit1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                        .addComponent(Price_edit1)
                        .addGap(17, 17, 17))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(Ofertade_label1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Owner_edit1))
                            .addComponent(Image_edit1, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Image_edit1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Carname_edit1)
                    .addComponent(Price_edit1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Ofertade_label1)
                    .addComponent(Owner_edit1))
                .addContainerGap())
        );

        Grid_main_panel.add(jPanel5);

        jPanel6.setBackground(new java.awt.Color(51, 51, 51));
        jPanel6.setMaximumSize(new java.awt.Dimension(230, 158));
        jPanel6.setMinimumSize(new java.awt.Dimension(230, 158));

        Image_edit2.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo18.png")); // NOI18N
        Image_edit2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Carname_edit2.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Carname_edit2.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit2.setText("Nombrecoche");
        Carname_edit2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Price_edit2.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Price_edit2.setForeground(new java.awt.Color(187, 187, 186));
        Price_edit2.setText("DineroLabel");

        Ofertade_label2.setForeground(new java.awt.Color(187, 187, 186));
        Ofertade_label2.setText("Oferta de:");

        Owner_edit2.setForeground(new java.awt.Color(187, 187, 186));
        Owner_edit2.setText("Dueñonombre");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(Carname_edit2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                        .addComponent(Price_edit2)
                        .addGap(17, 17, 17))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(Ofertade_label2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Owner_edit2))
                            .addComponent(Image_edit2, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Image_edit2, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Carname_edit2)
                    .addComponent(Price_edit2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Ofertade_label2)
                    .addComponent(Owner_edit2))
                .addContainerGap())
        );

        Grid_main_panel.add(jPanel6);

        jPanel7.setBackground(new java.awt.Color(51, 51, 51));
        jPanel7.setMaximumSize(new java.awt.Dimension(230, 158));
        jPanel7.setMinimumSize(new java.awt.Dimension(230, 158));

        Image_edit3.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo18.png")); // NOI18N
        Image_edit3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Carname_edit3.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Carname_edit3.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit3.setText("Nombrecoche");
        Carname_edit3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        Price_edit3.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Price_edit3.setForeground(new java.awt.Color(187, 187, 186));
        Price_edit3.setText("DineroLabel");

        Ofertade_label3.setForeground(new java.awt.Color(187, 187, 186));
        Ofertade_label3.setText("Oferta de:");

        Owner_edit3.setForeground(new java.awt.Color(187, 187, 186));
        Owner_edit3.setText("Dueñonombre");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(Carname_edit3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                        .addComponent(Price_edit3)
                        .addGap(17, 17, 17))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(Ofertade_label3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(Owner_edit3))
                            .addComponent(Image_edit3, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Image_edit3, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Carname_edit3)
                    .addComponent(Price_edit3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Ofertade_label3)
                    .addComponent(Owner_edit3))
                .addContainerGap())
        );

        Grid_main_panel.add(jPanel7);

        AbsoluteJPanel.add(Grid_main_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, 540, 420));

        Background_main.setBackground(new java.awt.Color(60, 63, 64));
        AbsoluteJPanel.add(Background_main, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, 500));

        jMenu1.setText("Inicio");
        Menubar.add(jMenu1);

        Menubar_search.setText("Explorar");
        Menubar_search.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Menubar_searchMouseClicked(evt);
            }
        });
        Menubar.add(Menubar_search);

        jMenu2.setText("Mis compras");
        jMenu2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu2MouseClicked(evt);
            }
        });
        Menubar.add(jMenu2);

        Menubar_acc.setText("Cuenta");

        Wishlist_button.setText("WishList");
        Wishlist_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Wishlist_buttonActionPerformed(evt);
            }
        });
        Menubar_acc.add(Wishlist_button);

        Menubar_acc_info.setText("Información");
        Menubar_acc_info.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Menubar_acc_infoActionPerformed(evt);
            }
        });
        Menubar_acc.add(Menubar_acc_info);

        Menubar_acc_logout.setText("Cerrar Sesión");
        Menubar_acc_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Menubar_acc_logoutActionPerformed(evt);
            }
        });
        Menubar_acc.add(Menubar_acc_logout);

        Menubar.add(Menubar_acc);

        setJMenuBar(Menubar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(AbsoluteJPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Topbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Topbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(AbsoluteJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Menubar_acc_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Menubar_acc_logoutActionPerformed
        CambioJFrame.CerrarSesion(this);
    }//GEN-LAST:event_Menubar_acc_logoutActionPerformed

    private void Menubar_acc_infoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Menubar_acc_infoActionPerformed
        CambioJFrame.InfoSesion(this);
    }//GEN-LAST:event_Menubar_acc_infoActionPerformed

    private void Menubar_searchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Menubar_searchMouseClicked
        CambioJFrame.Explorer(this);
    }//GEN-LAST:event_Menubar_searchMouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        ArrayList<ArrayList> Productos = Datos.getProductosDelMomento();
//        System.out.print(Productos.toString());
        JLabel[] ImagesEdits = {Image_edit,Image_edit1,Image_edit2,Image_edit3};
        JLabel[] NameEdits = {Carname_edit, Carname_edit1, Carname_edit2, Carname_edit3};
        JLabel[] priceEdits = {Price_edit, Price_edit1, Price_edit2, Price_edit3};
        JLabel[] ownerEdits = {Owner_edit, Owner_edit1, Owner_edit2, Owner_edit3};
        for (int i = 0; i < Productos.size(); i++){
            NameEdits[i].setText(Productos.get(i).get(0).toString());
            NameEdits[i].addMouseListener(hyperlinkListener);
            NameEdits[i].setName("Label"+i);
            priceEdits[i].setText(Datos.FormatoNumeros(Productos.get(i).get(1).toString())+"€");
            ownerEdits[i].setText(Productos.get(i).get(5).toString());
            ImagesEdits[i].setIcon(new ImageIcon(Productos.get(i).get(7).toString()));
            ImagesEdits[i].addMouseListener(hyperlinkListener);
            ImagesEdits[i].setName("Imagen"+i);
        }
    }//GEN-LAST:event_formWindowOpened

    private void Wishlist_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Wishlist_buttonActionPerformed
        CambioJFrame.Wishlist(this);
    }//GEN-LAST:event_Wishlist_buttonActionPerformed

    private void jMenu2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu2MouseClicked
        CambioJFrame.Myprod(this);
    }//GEN-LAST:event_jMenu2MouseClicked
    public MouseListener hyperlinkListener;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel AbsoluteJPanel;
    private javax.swing.JLabel Background_main;
    private javax.swing.JLabel Carname_edit;
    private javax.swing.JLabel Carname_edit1;
    private javax.swing.JLabel Carname_edit2;
    private javax.swing.JLabel Carname_edit3;
    private javax.swing.JPanel Grid_main_panel;
    private javax.swing.JLabel Image_edit;
    private javax.swing.JLabel Image_edit1;
    private javax.swing.JLabel Image_edit2;
    private javax.swing.JLabel Image_edit3;
    private javax.swing.JPanel JPplantilla;
    private javax.swing.JPanel LabelTitle;
    private javax.swing.JLabel Label_info_offer;
    private javax.swing.JLabel Logo_Top;
    private javax.swing.JMenuBar Menubar;
    private javax.swing.JMenu Menubar_acc;
    private javax.swing.JMenuItem Menubar_acc_info;
    private javax.swing.JMenuItem Menubar_acc_logout;
    private javax.swing.JMenu Menubar_search;
    private javax.swing.JLabel Ofertade_label;
    private javax.swing.JLabel Ofertade_label1;
    private javax.swing.JLabel Ofertade_label2;
    private javax.swing.JLabel Ofertade_label3;
    private javax.swing.JLabel Owner_edit;
    private javax.swing.JLabel Owner_edit1;
    private javax.swing.JLabel Owner_edit2;
    private javax.swing.JLabel Owner_edit3;
    private javax.swing.JLabel Price_edit;
    private javax.swing.JLabel Price_edit1;
    private javax.swing.JLabel Price_edit2;
    private javax.swing.JLabel Price_edit3;
    private javax.swing.JPanel Topbar;
    private javax.swing.JMenuItem Wishlist_button;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private javax.swing.Box.Filler filler5;
    private javax.swing.Box.Filler filler7;
    private javax.swing.Box.Filler filler8;
    private javax.swing.Box.Filler filler9;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    // End of variables declaration//GEN-END:variables
}
