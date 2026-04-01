package GUI;

import Logica.CambioJFrame;
import Logica.Database;
import Logica.Datos;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class VistaProductos extends javax.swing.JFrame {
    Database SQL = new Database();
    Datos datos = new Datos();
    ArrayList<ArrayList> Infoprod = Datos.GetProductosEnPantalla();
        // 0 Coche principal, 1/2/3 Coches abajo
        //      0 nombre, 1 precio, 2 localizacion, 3 kilometraje, 
        //      4 año, 5 vendedor, 6 descripcion, 7 Prod_foto, 8 Prod_id
    ArrayList<ArrayList> userid = SQL.Select_Arraylist("id_usuario", "db_dam.usuarios", "usuario = " + '"' + datos.getUsuario() + '"' );       
    ArrayList<ArrayList> Wish = SQL.Select_Arraylist("id_wishlist", "db_dam.wishlist", "usuario = " + userid.get(0).get(0).toString() + " AND producto = " +  Infoprod.get(0).get(8).toString());
        
    public VistaProductos() {
        JFrame JFrameActual = this;
        this.hyperlinkListener = new MouseListener(){
            @Override
            public void mouseClicked(MouseEvent e) {
                ArrayList<ArrayList> InfoProd = Datos.GetProductosEnPantalla();
                JLabel Componente = (JLabel)e.getSource();
                String CocheClickeado = Componente.getName();
                switch(CocheClickeado){
                    case "image_otherprod1": CambioJFrame.VistaProductos(JFrameActual,InfoProd.get(1).get(8).toString());
                        break;
                    case "image_otherprod2": CambioJFrame.VistaProductos(JFrameActual,InfoProd.get(2).get(8).toString());
                        break;
                    case "image_otherprod3": CambioJFrame.VistaProductos(JFrameActual,InfoProd.get(3).get(8).toString());
                        break;
                    default:
                        JOptionPane.showMessageDialog(null,"Error al ejecutar la acción");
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
            }
            @Override
            public void mouseExited(MouseEvent e) {
            }
        };
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JPgeneral = new javax.swing.JPanel();
        Image_edit_default = new javax.swing.JLabel();
        Image_edit_details = new javax.swing.JLabel();
        JP_name_price = new javax.swing.JPanel();
        Name_edit = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        Price_edit = new javax.swing.JLabel();
        JP_carinfo = new javax.swing.JPanel();
        JSP_descr = new javax.swing.JScrollPane();
        Descr_edit = new javax.swing.JTextPane();
        Localizacion = new javax.swing.JLabel();
        Kilometraje = new javax.swing.JLabel();
        Año = new javax.swing.JLabel();
        Vendedor = new javax.swing.JLabel();
        Location_edit = new javax.swing.JLabel();
        Km_edit = new javax.swing.JLabel();
        Year_edit = new javax.swing.JLabel();
        Sealer_edit = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        Wishlist_button = new javax.swing.JToggleButton();
        Buy_button = new javax.swing.JToggleButton();
        Topbar = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        JP_Otherprod = new javax.swing.JPanel();
        Label_prods = new javax.swing.JLabel();
        JP_otherprod1 = new javax.swing.JPanel();
        carname_otherprod1 = new javax.swing.JPanel();
        Carname_edit_otherprod1 = new javax.swing.JLabel();
        image_otherprod1 = new javax.swing.JLabel();
        JP_otherprod2 = new javax.swing.JPanel();
        carname_otherprod2 = new javax.swing.JPanel();
        Carname_edit_otherprod2 = new javax.swing.JLabel();
        image_otherprod2 = new javax.swing.JLabel();
        JP_otherprod3 = new javax.swing.JPanel();
        carname_otherprod3 = new javax.swing.JPanel();
        Carname_edit_otherprod3 = new javax.swing.JLabel();
        image_otherprod3 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu5 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(704, 547));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        JPgeneral.setBackground(new java.awt.Color(60, 63, 64));
        JPgeneral.setForeground(new java.awt.Color(187, 187, 186));

        Image_edit_default.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo14.png")); // NOI18N

        Image_edit_details.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\14_details_re.png")); // NOI18N

        JP_name_price.setBackground(new java.awt.Color(60, 63, 64));
        JP_name_price.setForeground(new java.awt.Color(187, 187, 186));
        JP_name_price.setLayout(new javax.swing.BoxLayout(JP_name_price, javax.swing.BoxLayout.LINE_AXIS));

        Name_edit.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        Name_edit.setForeground(new java.awt.Color(187, 187, 186));
        Name_edit.setText("Nombredecoche");
        JP_name_price.add(Name_edit);
        JP_name_price.add(filler1);

        Price_edit.setFont(new java.awt.Font("Roboto Black", 1, 24)); // NOI18N
        Price_edit.setForeground(new java.awt.Color(187, 187, 186));
        Price_edit.setText("Preciocoche");
        JP_name_price.add(Price_edit);

        JP_carinfo.setBackground(new java.awt.Color(60, 63, 64));
        JP_carinfo.setForeground(new java.awt.Color(187, 187, 186));

        JSP_descr.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.darkGray, java.awt.Color.darkGray));

        Descr_edit.setEditable(false);
        Descr_edit.setBackground(new java.awt.Color(80, 82, 83));
        Descr_edit.setBorder(null);
        Descr_edit.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        Descr_edit.setForeground(new java.awt.Color(187, 187, 185));
        Descr_edit.setDisabledTextColor(new java.awt.Color(140, 140, 141));
        Descr_edit.setEnabled(false);
        JSP_descr.setViewportView(Descr_edit);

        Localizacion.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Localizacion.setForeground(new java.awt.Color(187, 187, 186));
        Localizacion.setText("Localización");

        Kilometraje.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Kilometraje.setForeground(new java.awt.Color(187, 187, 186));
        Kilometraje.setText("Kilometraje");

        Año.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Año.setForeground(new java.awt.Color(187, 187, 186));
        Año.setText("Año");

        Vendedor.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Vendedor.setForeground(new java.awt.Color(187, 187, 186));
        Vendedor.setText("Vendedor");

        Location_edit.setForeground(new java.awt.Color(187, 187, 186));
        Location_edit.setText("Location_edit");

        Km_edit.setForeground(new java.awt.Color(187, 187, 186));
        Km_edit.setText("Km_edit");

        Year_edit.setForeground(new java.awt.Color(187, 187, 186));
        Year_edit.setText("Year_edit");

        Sealer_edit.setForeground(new java.awt.Color(187, 187, 186));
        Sealer_edit.setText("Sealer_edit");

        jSeparator2.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator2.setForeground(new java.awt.Color(80, 82, 83));

        jSeparator3.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator3.setForeground(new java.awt.Color(80, 82, 83));

        jSeparator4.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator4.setForeground(new java.awt.Color(80, 82, 83));

        Wishlist_button.setBackground(new java.awt.Color(78, 80, 81));
        Wishlist_button.setForeground(new java.awt.Color(187, 187, 186));
        Wishlist_button.setText("Añadir a la lista de deseos");
        Wishlist_button.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(87, 88, 89), 1, true));
        Wishlist_button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Wishlist_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Wishlist_buttonActionPerformed(evt);
            }
        });

        Buy_button.setBackground(new java.awt.Color(78, 80, 81));
        Buy_button.setForeground(new java.awt.Color(187, 187, 186));
        Buy_button.setText("Comprar");
        Buy_button.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(87, 88, 89), 1, true));
        Buy_button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Buy_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Buy_buttonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout JP_carinfoLayout = new javax.swing.GroupLayout(JP_carinfo);
        JP_carinfo.setLayout(JP_carinfoLayout);
        JP_carinfoLayout.setHorizontalGroup(
            JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JP_carinfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(JP_carinfoLayout.createSequentialGroup()
                        .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator2)
                            .addComponent(JSP_descr, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(JP_carinfoLayout.createSequentialGroup()
                                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(JP_carinfoLayout.createSequentialGroup()
                                        .addComponent(Localizacion)
                                        .addGap(99, 99, 99)
                                        .addComponent(Location_edit))
                                    .addGroup(JP_carinfoLayout.createSequentialGroup()
                                        .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Kilometraje)
                                            .addComponent(Año)
                                            .addComponent(Vendedor))
                                        .addGap(104, 104, 104)
                                        .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Sealer_edit)
                                            .addComponent(Year_edit)
                                            .addComponent(Km_edit))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(JP_carinfoLayout.createSequentialGroup()
                        .addComponent(Wishlist_button)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Buy_button, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22))))
        );
        JP_carinfoLayout.setVerticalGroup(
            JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JP_carinfoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JSP_descr, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Localizacion)
                    .addComponent(Location_edit))
                .addGap(2, 2, 2)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JP_carinfoLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(Km_edit))
                    .addGroup(JP_carinfoLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Kilometraje)))
                .addGap(4, 4, 4)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Year_edit)
                    .addComponent(Año))
                .addGap(4, 4, 4)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Vendedor)
                    .addComponent(Sealer_edit))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(JP_carinfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Buy_button, javax.swing.GroupLayout.DEFAULT_SIZE, 24, Short.MAX_VALUE)
                    .addComponent(Wishlist_button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        Topbar.setOpaque(false);

        javax.swing.GroupLayout TopbarLayout = new javax.swing.GroupLayout(Topbar);
        Topbar.setLayout(TopbarLayout);
        TopbarLayout.setHorizontalGroup(
            TopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        TopbarLayout.setVerticalGroup(
            TopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 32, Short.MAX_VALUE)
        );

        jSeparator1.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator1.setForeground(new java.awt.Color(80, 82, 83));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        JP_Otherprod.setOpaque(false);

        Label_prods.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Label_prods.setForeground(new java.awt.Color(187, 187, 186));
        Label_prods.setText("Descubre más productos");

        JP_otherprod1.setBackground(new java.awt.Color(0, 153, 153));
        JP_otherprod1.setPreferredSize(new java.awt.Dimension(220, 90));
        JP_otherprod1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        carname_otherprod1.setBackground(new java.awt.Color(102, 102, 102));
        carname_otherprod1.setLayout(new java.awt.BorderLayout());

        Carname_edit_otherprod1.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        Carname_edit_otherprod1.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit_otherprod1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Carname_edit_otherprod1.setText("Nombredelcoche");
        Carname_edit_otherprod1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        carname_otherprod1.add(Carname_edit_otherprod1, java.awt.BorderLayout.CENTER);

        JP_otherprod1.add(carname_otherprod1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 120, 20));

        image_otherprod1.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo23.png")); // NOI18N
        image_otherprod1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JP_otherprod1.add(image_otherprod1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 90));

        JP_otherprod2.setBackground(new java.awt.Color(0, 153, 153));
        JP_otherprod2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        carname_otherprod2.setBackground(new java.awt.Color(102, 102, 102));
        carname_otherprod2.setLayout(new java.awt.BorderLayout());

        Carname_edit_otherprod2.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        Carname_edit_otherprod2.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit_otherprod2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Carname_edit_otherprod2.setText("Nombredelcoche");
        Carname_edit_otherprod2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        carname_otherprod2.add(Carname_edit_otherprod2, java.awt.BorderLayout.CENTER);

        JP_otherprod2.add(carname_otherprod2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 120, 20));

        image_otherprod2.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo23.png")); // NOI18N
        image_otherprod2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JP_otherprod2.add(image_otherprod2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 90));

        JP_otherprod3.setBackground(new java.awt.Color(0, 153, 153));
        JP_otherprod3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        carname_otherprod3.setBackground(new java.awt.Color(102, 102, 102));
        carname_otherprod3.setLayout(new java.awt.BorderLayout());

        Carname_edit_otherprod3.setFont(new java.awt.Font("Roboto Black", 1, 12)); // NOI18N
        Carname_edit_otherprod3.setForeground(new java.awt.Color(187, 187, 186));
        Carname_edit_otherprod3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Carname_edit_otherprod3.setText("Nombredelcoche");
        Carname_edit_otherprod3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        carname_otherprod3.add(Carname_edit_otherprod3, java.awt.BorderLayout.CENTER);

        JP_otherprod3.add(carname_otherprod3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 120, 20));

        image_otherprod3.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo23.png")); // NOI18N
        image_otherprod3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        JP_otherprod3.add(image_otherprod3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 90));

        javax.swing.GroupLayout JP_OtherprodLayout = new javax.swing.GroupLayout(JP_Otherprod);
        JP_Otherprod.setLayout(JP_OtherprodLayout);
        JP_OtherprodLayout.setHorizontalGroup(
            JP_OtherprodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JP_OtherprodLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JP_OtherprodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JP_OtherprodLayout.createSequentialGroup()
                        .addComponent(Label_prods)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(JP_OtherprodLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(JP_otherprod1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JP_otherprod2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JP_otherprod3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15))))
        );
        JP_OtherprodLayout.setVerticalGroup(
            JP_OtherprodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JP_OtherprodLayout.createSequentialGroup()
                .addComponent(Label_prods)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JP_OtherprodLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JP_otherprod1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JP_otherprod2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JP_otherprod3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jSeparator5.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator5.setForeground(new java.awt.Color(80, 82, 83));

        javax.swing.GroupLayout JPgeneralLayout = new javax.swing.GroupLayout(JPgeneral);
        JPgeneral.setLayout(JPgeneralLayout);
        JPgeneralLayout.setHorizontalGroup(
            JPgeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Topbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jSeparator5)
            .addGroup(JPgeneralLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JPgeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Image_edit_default)
                    .addComponent(Image_edit_details))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JPgeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JP_carinfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(JP_name_price, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addComponent(JP_Otherprod, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        JPgeneralLayout.setVerticalGroup(
            JPgeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPgeneralLayout.createSequentialGroup()
                .addComponent(Topbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JPgeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(JPgeneralLayout.createSequentialGroup()
                        .addComponent(Image_edit_default)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Image_edit_details))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JPgeneralLayout.createSequentialGroup()
                        .addComponent(JP_name_price, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JP_carinfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JP_Otherprod, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jMenu1.setText("Inicio");
        jMenu1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu1MouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu1);

        jMenu5.setText("Explorar");
        jMenu5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu5MouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu5);

        jMenu2.setText("Mis compras");
        jMenu2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu2MouseClicked(evt);
            }
        });
        jMenuBar1.add(jMenu2);

        jMenu4.setText("Cuenta");

        jMenuItem3.setText("Wishlist");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu4.add(jMenuItem3);

        jMenuItem1.setText("Informacion");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu4.add(jMenuItem1);

        jMenuItem2.setText("Cerrar Sesión");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu4.add(jMenuItem2);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JPgeneral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JPgeneral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Wishlist_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Wishlist_buttonActionPerformed
        if(Wish.isEmpty()){
            String[] Datos = {userid.get(0).get(0).toString(),Infoprod.get(0).get(8).toString()};
            String[] Columnas = {"usuario","producto"};
            SQL.SentenciaInsert("db_dam.wishlist",Columnas,Datos);
            JOptionPane.showMessageDialog(this, "Producto añadido a la lista.");
        }
        else{
            SQL.SentenciaDelete("db_dam.wishlist", "usuario = " + userid.get(0).get(0).toString() + " AND producto = " +  Infoprod.get(0).get(8).toString());
            JOptionPane.showMessageDialog(this, "Producto eliminado de la lista.");
        }
        SetWishButton();
    }//GEN-LAST:event_Wishlist_buttonActionPerformed

    private void Buy_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Buy_buttonActionPerformed
        CambioJFrame.ProdConfirm(this);
    }//GEN-LAST:event_Buy_buttonActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        //Cambio de fotos
        Image_edit_default.setIcon(new ImageIcon(Infoprod.get(0).get(7).toString()));
        ArrayList<ArrayList> FotoDetails = SQL.Select_Arraylist("producto, enlace", "db_dam.fotografias", "producto = "+ Infoprod.get(0).get(8).toString()+ " ORDER BY producto asc;");
        Image_edit_details.setIcon(new ImageIcon(FotoDetails.get(1).get(1).toString()));
        //Insercion de datos principales
        Name_edit.setText(Infoprod.get(0).get(0).toString());
        Price_edit.setText(Datos.FormatoNumeros(Infoprod.get(0).get(1).toString())+ "€");
        Location_edit.setText(Infoprod.get(0).get(2).toString());
        Km_edit.setText(Datos.FormatoNumeros(Infoprod.get(0).get(3).toString())+" Km's");
        Year_edit.setText(Infoprod.get(0).get(4).toString());
        Sealer_edit.setText(Infoprod.get(0).get(5).toString());
        Descr_edit.setText(Infoprod.get(0).get(6).toString());
        //Inserción de datos secundarios
        JLabel[] ImagesBelow = {image_otherprod1,image_otherprod2,image_otherprod3};
        JLabel[] CarBelow = {Carname_edit_otherprod1,Carname_edit_otherprod2,Carname_edit_otherprod3};
        for (int i = 1; i < Infoprod.size(); i++){
            ImagesBelow[i-1].setIcon(new ImageIcon(Infoprod.get(i).get(7).toString()));
            ImagesBelow[i-1].addMouseListener(hyperlinkListener);
            ImagesBelow[i-1].setName("image_otherprod"+i);
            CarBelow[i-1].setText(Infoprod.get(i).get(0).toString());
        } 
        //Cambio de boton wishlist
        SetWishButton();
    }//GEN-LAST:event_formWindowOpened

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        CambioJFrame.InfoSesion(this);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        CambioJFrame.CerrarSesion(this);
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu1MouseClicked
        CambioJFrame.Inicio(this);
    }//GEN-LAST:event_jMenu1MouseClicked

    private void jMenu5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu5MouseClicked
        CambioJFrame.Explorer(this);
    }//GEN-LAST:event_jMenu5MouseClicked

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        CambioJFrame.Wishlist(this);
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenu2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu2MouseClicked
       CambioJFrame.Myprod(this);
    }//GEN-LAST:event_jMenu2MouseClicked
    private void SetWishButton(){
        Wish = SQL.Select_Arraylist("id_wishlist", "db_dam.wishlist", "usuario = " + userid.get(0).get(0).toString() + " AND producto = " +  Infoprod.get(0).get(8).toString());
        //Hay un select que seleccionaria exactamente como si fuese la opcion de wishlist que se haria, lo comprueba si existe
        if(Wish.isEmpty()){
            Wishlist_button.setText("Añadir a la lista de deseos");
        }else{
            Wishlist_button.setText("Eliminar de la lista de deseos");
        }
    }
   
    
    public MouseListener hyperlinkListener;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Año;
    private javax.swing.JToggleButton Buy_button;
    private javax.swing.JLabel Carname_edit_otherprod1;
    private javax.swing.JLabel Carname_edit_otherprod2;
    private javax.swing.JLabel Carname_edit_otherprod3;
    private javax.swing.JTextPane Descr_edit;
    private javax.swing.JLabel Image_edit_default;
    private javax.swing.JLabel Image_edit_details;
    private javax.swing.JPanel JP_Otherprod;
    private javax.swing.JPanel JP_carinfo;
    private javax.swing.JPanel JP_name_price;
    private javax.swing.JPanel JP_otherprod1;
    private javax.swing.JPanel JP_otherprod2;
    private javax.swing.JPanel JP_otherprod3;
    private javax.swing.JPanel JPgeneral;
    private javax.swing.JScrollPane JSP_descr;
    private javax.swing.JLabel Kilometraje;
    private javax.swing.JLabel Km_edit;
    private javax.swing.JLabel Label_prods;
    private javax.swing.JLabel Localizacion;
    private javax.swing.JLabel Location_edit;
    private javax.swing.JLabel Name_edit;
    private javax.swing.JLabel Price_edit;
    private javax.swing.JLabel Sealer_edit;
    private javax.swing.JPanel Topbar;
    private javax.swing.JLabel Vendedor;
    private javax.swing.JToggleButton Wishlist_button;
    private javax.swing.JLabel Year_edit;
    private javax.swing.JPanel carname_otherprod1;
    private javax.swing.JPanel carname_otherprod2;
    private javax.swing.JPanel carname_otherprod3;
    private javax.swing.Box.Filler filler1;
    private javax.swing.JLabel image_otherprod1;
    private javax.swing.JLabel image_otherprod2;
    private javax.swing.JLabel image_otherprod3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    // End of variables declaration//GEN-END:variables
}
