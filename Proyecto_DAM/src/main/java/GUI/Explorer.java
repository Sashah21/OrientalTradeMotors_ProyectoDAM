package GUI;

import Logica.Database;
import Logica.CambioJFrame;
import Logica.Datos;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.function.Predicate;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Explorer extends javax.swing.JFrame implements Cloneable{
    Database SQL = new Database();
    public Explorer() {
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

        GUI_Panel = new javax.swing.JPanel();
        FilterPane = new javax.swing.JPanel();
        Filter_by_label = new javax.swing.JLabel();
        Price_label = new javax.swing.JLabel();
        price_combox = new javax.swing.JComboBox<>();
        Km_label = new javax.swing.JLabel();
        km_combox = new javax.swing.JComboBox<>();
        Year_labl = new javax.swing.JLabel();
        year_combox = new javax.swing.JComboBox<>();
        search_btt = new javax.swing.JButton();
        Scroll_coches = new javax.swing.JScrollPane();
        expositor = new javax.swing.JPanel();
        PanelPlantilla = new javax.swing.JPanel();
        nombre_lbl_edit = new javax.swing.JLabel();
        price_lbl_edit = new javax.swing.JLabel();
        km_lbl = new javax.swing.JLabel();
        km_lbl_edit = new javax.swing.JLabel();
        year_lbl = new javax.swing.JLabel();
        year_lbl_edit = new javax.swing.JLabel();
        TextPane_edit = new javax.swing.JTextPane();
        img_lbl_edit = new javax.swing.JLabel();
        Bar_Panel = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        JM_inicio = new javax.swing.JMenu();
        JM_Compras = new javax.swing.JMenu();
        JM_Cuenta = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        JMI_AccInfo = new javax.swing.JMenuItem();
        JMI_logout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        GUI_Panel.setBackground(new java.awt.Color(58, 58, 58));

        FilterPane.setBackground(new java.awt.Color(58, 58, 58));

        Filter_by_label.setFont(new java.awt.Font("Roboto Black", 2, 14)); // NOI18N
        Filter_by_label.setForeground(new java.awt.Color(204, 204, 204));
        Filter_by_label.setText("Filtrar por:");

        Price_label.setForeground(new java.awt.Color(204, 204, 204));
        Price_label.setText("Precio");

        price_combox.setBackground(new java.awt.Color(31, 33, 36));
        price_combox.setForeground(new java.awt.Color(204, 204, 204));
        price_combox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- --", "< 1.000€", "1.000€ - 3.000€", "3.000€ - 6.000€", "6.000€ - 10.000€", "10.000€ - 15.000€", "15.000€ - 20.000€", "20.000€ - 30.000€", "30.000€ - 50.000€", "50.000€ - 100.000€", "> 100.000€" }));
        price_combox.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        price_combox.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        price_combox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                price_comboxActionPerformed(evt);
            }
        });

        Km_label.setForeground(new java.awt.Color(204, 204, 204));
        Km_label.setText("Kilometraje");

        km_combox.setBackground(new java.awt.Color(31, 33, 36));
        km_combox.setForeground(new java.awt.Color(204, 204, 204));
        km_combox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- --", "< 100.000 km", "100.000 km - 200.000 km", "> 200.000 km" }));
        km_combox.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        km_combox.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        km_combox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                km_comboxActionPerformed(evt);
            }
        });

        Year_labl.setForeground(new java.awt.Color(204, 204, 204));
        Year_labl.setText("Año");

        year_combox.setBackground(new java.awt.Color(31, 33, 36));
        year_combox.setForeground(new java.awt.Color(204, 204, 204));
        year_combox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- --", "< 2000", "2000 - 2010", "2010 - 2020", "> 2020" }));
        year_combox.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        year_combox.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        year_combox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                year_comboxActionPerformed(evt);
            }
        });

        search_btt.setBackground(new java.awt.Color(102, 102, 102));
        search_btt.setForeground(new java.awt.Color(204, 204, 204));
        search_btt.setText("buscar");
        search_btt.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        search_btt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                search_bttActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout FilterPaneLayout = new javax.swing.GroupLayout(FilterPane);
        FilterPane.setLayout(FilterPaneLayout);
        FilterPaneLayout.setHorizontalGroup(
            FilterPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FilterPaneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FilterPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FilterPaneLayout.createSequentialGroup()
                        .addGroup(FilterPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Km_label)
                            .addComponent(Filter_by_label)
                            .addComponent(Price_label))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(FilterPaneLayout.createSequentialGroup()
                        .addGroup(FilterPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(price_combox, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Year_labl)
                            .addGroup(FilterPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(year_combox, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(km_combox, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(search_btt))
                        .addGap(0, 11, Short.MAX_VALUE))))
        );
        FilterPaneLayout.setVerticalGroup(
            FilterPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FilterPaneLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(Filter_by_label)
                .addGap(18, 18, 18)
                .addComponent(Price_label)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(price_combox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Km_label)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(km_combox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Year_labl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(year_combox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(search_btt)
                .addGap(0, 11, Short.MAX_VALUE))
        );

        Scroll_coches.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));
        Scroll_coches.setHorizontalScrollBar(null);

        expositor.setBackground(new java.awt.Color(58, 58, 58));
        expositor.setLayout(new java.awt.GridLayout(2, 1));

        PanelPlantilla.setBackground(new java.awt.Color(102, 102, 102));
        PanelPlantilla.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.darkGray, java.awt.Color.darkGray));
        PanelPlantilla.setOpaque(false);

        nombre_lbl_edit.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        nombre_lbl_edit.setForeground(new java.awt.Color(187, 187, 186));
        nombre_lbl_edit.setText("name_edit");

        price_lbl_edit.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        price_lbl_edit.setForeground(new java.awt.Color(187, 187, 186));
        price_lbl_edit.setText("price_edit");

        km_lbl.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        km_lbl.setForeground(new java.awt.Color(187, 187, 186));
        km_lbl.setText("Kilometraje:");

        km_lbl_edit.setBackground(new java.awt.Color(51, 51, 51));
        km_lbl_edit.setForeground(new java.awt.Color(187, 187, 186));
        km_lbl_edit.setText("km_edit");

        year_lbl.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        year_lbl.setForeground(new java.awt.Color(187, 187, 186));
        year_lbl.setText("Año:");

        year_lbl_edit.setForeground(new java.awt.Color(187, 187, 186));
        year_lbl_edit.setText("year_edit");

        TextPane_edit.setEditable(false);
        TextPane_edit.setBackground(new java.awt.Color(51, 51, 51));
        TextPane_edit.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        TextPane_edit.setForeground(new java.awt.Color(51, 51, 51));
        TextPane_edit.setText("textbox_edit");
        TextPane_edit.setDisabledTextColor(new java.awt.Color(140, 140, 141));
        TextPane_edit.setEnabled(false);

        img_lbl_edit.setBackground(new java.awt.Color(102, 102, 102));
        img_lbl_edit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        img_lbl_edit.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo1.png")); // NOI18N
        img_lbl_edit.setText("image_edit");
        img_lbl_edit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, null, new java.awt.Color(153, 153, 153), new java.awt.Color(0, 0, 0), new java.awt.Color(102, 102, 102)));

        javax.swing.GroupLayout PanelPlantillaLayout = new javax.swing.GroupLayout(PanelPlantilla);
        PanelPlantilla.setLayout(PanelPlantillaLayout);
        PanelPlantillaLayout.setHorizontalGroup(
            PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TextPane_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PanelPlantillaLayout.createSequentialGroup()
                        .addComponent(img_lbl_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                                .addComponent(km_lbl)
                                .addGap(18, 18, 18)
                                .addComponent(km_lbl_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                                .addComponent(year_lbl)
                                .addGap(18, 18, 18)
                                .addComponent(year_lbl_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(price_lbl_edit, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(nombre_lbl_edit, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE))))))
        );
        PanelPlantillaLayout.setVerticalGroup(
            PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPlantillaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelPlantillaLayout.createSequentialGroup()
                        .addComponent(nombre_lbl_edit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(price_lbl_edit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(km_lbl)
                            .addComponent(km_lbl_edit))
                        .addGap(18, 18, 18)
                        .addGroup(PanelPlantillaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(year_lbl)
                            .addComponent(year_lbl_edit)))
                    .addComponent(img_lbl_edit))
                .addGap(12, 12, 12)
                .addComponent(TextPane_edit, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        expositor.add(PanelPlantilla);

        Scroll_coches.setViewportView(expositor);

        Bar_Panel.setBackground(new java.awt.Color(58, 58, 58));
        Bar_Panel.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        Bar_Panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Bar_PanelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout Bar_PanelLayout = new javax.swing.GroupLayout(Bar_Panel);
        Bar_Panel.setLayout(Bar_PanelLayout);
        Bar_PanelLayout.setHorizontalGroup(
            Bar_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );
        Bar_PanelLayout.setVerticalGroup(
            Bar_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 48, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout GUI_PanelLayout = new javax.swing.GroupLayout(GUI_Panel);
        GUI_Panel.setLayout(GUI_PanelLayout);
        GUI_PanelLayout.setHorizontalGroup(
            GUI_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GUI_PanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FilterPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Scroll_coches, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(Bar_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        GUI_PanelLayout.setVerticalGroup(
            GUI_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GUI_PanelLayout.createSequentialGroup()
                .addComponent(Bar_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(GUI_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Scroll_coches, javax.swing.GroupLayout.DEFAULT_SIZE, 466, Short.MAX_VALUE)
                    .addGroup(GUI_PanelLayout.createSequentialGroup()
                        .addComponent(FilterPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        JM_inicio.setText("Inicio");
        JM_inicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JM_inicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JM_inicioMouseClicked(evt);
            }
        });
        jMenuBar1.add(JM_inicio);

        JM_Compras.setText("Mis compras");
        JM_Compras.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JM_Compras.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JM_ComprasMouseClicked(evt);
            }
        });
        jMenuBar1.add(JM_Compras);

        JM_Cuenta.setText("Cuenta");
        JM_Cuenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jMenuItem1.setText("Wishlist");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        JM_Cuenta.add(jMenuItem1);

        JMI_AccInfo.setText("Información");
        JMI_AccInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JMI_AccInfoActionPerformed(evt);
            }
        });
        JM_Cuenta.add(JMI_AccInfo);

        JMI_logout.setText("Cerrar Sesión");
        JMI_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JMI_logoutActionPerformed(evt);
            }
        });
        JM_Cuenta.add(JMI_logout);

        jMenuBar1.add(JM_Cuenta);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GUI_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GUI_Panel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void km_comboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_km_comboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_km_comboxActionPerformed

    private void price_comboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_price_comboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_price_comboxActionPerformed

    private void year_comboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_year_comboxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_year_comboxActionPerformed

    private void search_bttActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_search_bttActionPerformed
        int Precio_int = price_combox.getSelectedIndex();
        int km_int = km_combox.getSelectedIndex();
        int year_int = year_combox.getSelectedIndex();
        String Sentencia_where = "";
        String Sentencia_Select;
        String precio_st = "";
        String km_st = "";
        String year_st = "";
        ArrayList where = new ArrayList();
        //reestablecemos datos de productos en vista
        Datos.SetProductosEnPantalla(null);
        //Switch's para crear la sentencia correcta
        switch(Precio_int){
            case 0 -> precio_st = "no";
            case 1 -> precio_st = "precio <= 1000 ";
            case 2 -> precio_st = "precio BETWEEN 1000 AND 3000";
            case 3 -> precio_st = "precio BETWEEN 3000 AND 6000";
            case 4 -> precio_st = "precio BETWEEN 6000 AND 10000";
            case 5 -> precio_st = "precio BETWEEN 10000 AND 15000";
            case 6 -> precio_st = "precio BETWEEN 15000 AND 20000";
            case 7 -> precio_st = "precio BETWEEN 20000 AND 30000";
            case 8 -> precio_st = "precio BETWEEN 30000 AND 50000";
            case 9 -> precio_st = "precio BETWEEN 50000 AND 100000";
            case 10 -> precio_st = "precio >= 100000";
        }
        where.add(precio_st);
        switch(km_int){
            case 0 -> km_st = "no";
            case 1 -> km_st = "kilometraje <= 100000";
            case 2 -> km_st = "kilometraje BETWEEN 100000 AND 200000";
            case 3 -> km_st = "kilometraje >= 200000";
        }
        where.add(km_st);
        switch(year_int){
            case 0 -> year_st = "no";
            case 1 -> year_st = "año <= 2000";
            case 2 -> year_st = "año BETWEEN 2000 AND 2010";
            case 3 -> year_st = "año BETWEEN 2010 AND 2020";
            case 4 -> year_st = "año >= 2020";
        }
        where.add(year_st);
        int nocount = 0;
        for (int i = 0; i<3; i++){
            if (where.get(i).equals("no")){
                nocount = nocount+1;
                
            }
        }
        where.removeIf(Predicate.isEqual("no"));
        switch (nocount){
            case 0 -> Sentencia_where = precio_st + " AND " + km_st + " AND " + year_st;
            case 1 -> Sentencia_where = where.get(0).toString() + " AND " + where.get(1).toString();
            case 2 -> Sentencia_where = where.get(0).toString();
            case 3 -> Sentencia_where = null;
        }
        //ArrayList que guarda los datos resultantes de la sentencia y para los ID de los productos
        ArrayList<ArrayList> Info_Prod = SQL.Select_Arraylist ("*","Producto_armado", Sentencia_where);
        Actualizar_Explorador(Info_Prod);
        Datos.SetProductosEnPantalla(Info_Prod);
    }//GEN-LAST:event_search_bttActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
//        img_lbl_edit.setIcon(new ImageIcon(".\\src\\Recursos\\Cars\\Coche_ejemplo2.png"));
        PanelPlantilla.setVisible(false);
        expositor.remove(PanelPlantilla);
    }//GEN-LAST:event_formWindowActivated

    private void JMI_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMI_logoutActionPerformed
        CambioJFrame.CerrarSesion(this);
    }//GEN-LAST:event_JMI_logoutActionPerformed

    private void JMI_AccInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JMI_AccInfoActionPerformed
        CambioJFrame.InfoSesion(this);
    }//GEN-LAST:event_JMI_AccInfoActionPerformed

    private void JM_inicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JM_inicioMouseClicked
       CambioJFrame.Inicio(this);
    }//GEN-LAST:event_JM_inicioMouseClicked

    private void Bar_PanelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Bar_PanelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_Bar_PanelMouseClicked

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
       CambioJFrame.Wishlist(this);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void JM_ComprasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JM_ComprasMouseClicked
        CambioJFrame.Myprod(this);
    }//GEN-LAST:event_JM_ComprasMouseClicked
    
    private void Actualizar_Explorador(ArrayList<ArrayList> info_productos){
        //JPaneles clonados
        ArrayList<JPanel>Clones = Datos.ExplorerJPanels(expositor, PanelPlantilla, info_productos,hyperlinkListener);
        //añadir los JPaneles
        for(int i= 0;i < Clones.size();i++){
            expositor.add(Clones.get(i));
            System.out.print("\nJPanel Añadido");
        }
        //actualiza el explorador
        expositor.revalidate();
        Scroll_coches.revalidate();
        expositor.repaint();
        Scroll_coches.repaint();
    }
    
    public MouseListener hyperlinkListener;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Bar_Panel;
    private javax.swing.JPanel FilterPane;
    private javax.swing.JLabel Filter_by_label;
    private javax.swing.JPanel GUI_Panel;
    private javax.swing.JMenuItem JMI_AccInfo;
    private javax.swing.JMenuItem JMI_logout;
    private javax.swing.JMenu JM_Compras;
    private javax.swing.JMenu JM_Cuenta;
    private javax.swing.JMenu JM_inicio;
    private javax.swing.JLabel Km_label;
    public javax.swing.JPanel PanelPlantilla;
    private javax.swing.JLabel Price_label;
    private javax.swing.JScrollPane Scroll_coches;
    private javax.swing.JTextPane TextPane_edit;
    private javax.swing.JLabel Year_labl;
    private javax.swing.JPanel expositor;
    private javax.swing.JLabel img_lbl_edit;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JComboBox<String> km_combox;
    private javax.swing.JLabel km_lbl;
    private javax.swing.JLabel km_lbl_edit;
    private javax.swing.JLabel nombre_lbl_edit;
    private javax.swing.JComboBox<String> price_combox;
    private javax.swing.JLabel price_lbl_edit;
    private javax.swing.JButton search_btt;
    private javax.swing.JComboBox<String> year_combox;
    private javax.swing.JLabel year_lbl;
    private javax.swing.JLabel year_lbl_edit;
    // End of variables declaration//GEN-END:variables
}

