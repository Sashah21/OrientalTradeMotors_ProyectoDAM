
package GUI.Compra;

import Logica.Database;
import Logica.Datos;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
public class ConfirmaCompra extends javax.swing.JFrame {
    Boolean Confirmar = false;
    LocalDate ActualDate = LocalDate.now();
    LocalDate Llegada = Datos.Sumadefecha(ActualDate, 15);
    Database SQL = new Database();
    Datos datos = new Datos();
    ArrayList<ArrayList> Infoprod = Datos.GetProductosEnPantalla();
    public ConfirmaCompra() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Topbar = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        Image_label = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        CardValidation = new javax.swing.JLabel();
        Datedata = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        Confirm_button = new javax.swing.JButton();
        Cancel_button = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        AdressField = new javax.swing.JTextField();
        CardField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(60, 63, 64));

        Topbar.setBackground(new java.awt.Color(60, 63, 64));
        Topbar.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel12.setBackground(new java.awt.Color(60, 63, 63));
        jLabel12.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(187, 187, 185));
        jLabel12.setText("Confirmación de compra");

        javax.swing.GroupLayout TopbarLayout = new javax.swing.GroupLayout(Topbar);
        Topbar.setLayout(TopbarLayout);
        TopbarLayout.setHorizontalGroup(
            TopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TopbarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        TopbarLayout.setVerticalGroup(
            TopbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TopbarLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addContainerGap())
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        jPanel2.setOpaque(false);

        jLabel2.setBackground(new java.awt.Color(60, 63, 63));
        jLabel2.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(187, 187, 185));
        jLabel2.setText("NOMBRE COCHE");

        jSeparator1.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator1.setForeground(new java.awt.Color(80, 82, 83));

        jLabel3.setBackground(new java.awt.Color(60, 63, 63));
        jLabel3.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(187, 187, 185));
        jLabel3.setText("Coste");

        jLabel4.setBackground(new java.awt.Color(60, 63, 63));
        jLabel4.setForeground(new java.awt.Color(187, 187, 185));
        jLabel4.setText("12345€");

        jLabel5.setBackground(new java.awt.Color(60, 63, 63));
        jLabel5.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(187, 187, 185));
        jLabel5.setText("Costo de envío");

        jLabel6.setBackground(new java.awt.Color(60, 63, 63));
        jLabel6.setForeground(new java.awt.Color(187, 187, 185));
        jLabel6.setText("12345€");

        jSeparator2.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator2.setForeground(new java.awt.Color(80, 82, 83));

        jLabel7.setBackground(new java.awt.Color(60, 63, 63));
        jLabel7.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(187, 187, 185));
        jLabel7.setText("Total");

        jLabel8.setBackground(new java.awt.Color(60, 63, 63));
        jLabel8.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(187, 187, 185));
        jLabel8.setText("1234567€");

        jLabel15.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(187, 187, 185));
        jLabel15.setText("IVA (21%)");

        jLabel16.setForeground(new java.awt.Color(187, 187, 185));
        jLabel16.setText("12345€");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8)
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                                .addComponent(jLabel16))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel6))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4)))
                        .addGap(34, 34, 34))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel16))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(20, 20, 20))
        );

        Image_label.setIcon(new javax.swing.ImageIcon("C:\\Users\\aessa\\Documents\\NetBeansProjects\\Proyectoaplicacion\\src\\Recursos\\Cars\\Coche_ejemplo23.png")); // NOI18N

        jSeparator3.setBackground(new java.awt.Color(60, 63, 64));
        jSeparator3.setForeground(new java.awt.Color(80, 82, 83));

        jPanel3.setOpaque(false);

        Datedata.setBackground(new java.awt.Color(60, 63, 63));
        Datedata.setFont(new java.awt.Font("Roboto Black", 1, 14)); // NOI18N
        Datedata.setForeground(new java.awt.Color(187, 187, 185));
        Datedata.setText("Llega el 66/66");

        jLabel10.setBackground(new java.awt.Color(60, 63, 63));
        jLabel10.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(187, 187, 185));
        jLabel10.setText("Llegará en:");

        Confirm_button.setBackground(new java.awt.Color(78, 80, 84));
        Confirm_button.setForeground(new java.awt.Color(187, 187, 184));
        Confirm_button.setText("Confirmar");
        Confirm_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Confirm_buttonActionPerformed(evt);
            }
        });

        Cancel_button.setBackground(new java.awt.Color(78, 80, 84));
        Cancel_button.setForeground(new java.awt.Color(187, 187, 184));
        Cancel_button.setText("Cancelar");
        Cancel_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cancel_buttonActionPerformed(evt);
            }
        });

        jLabel13.setBackground(new java.awt.Color(60, 63, 63));
        jLabel13.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(187, 187, 185));
        jLabel13.setText("Metodo de pago:");

        jLabel14.setBackground(new java.awt.Color(60, 63, 63));
        jLabel14.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(187, 187, 185));
        jLabel14.setText("Destino: ");

        AdressField.setBackground(new java.awt.Color(70, 73, 73));
        AdressField.setForeground(new java.awt.Color(187, 187, 185));
        AdressField.setText("Ej. Calle 12 Ciudad,C.A.,50000");
        AdressField.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(87, 88, 89), 1, true));
        AdressField.setCaretColor(new java.awt.Color(187, 187, 186));
        AdressField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AdressFieldActionPerformed(evt);
            }
        });

        CardField.setBackground(new java.awt.Color(70, 73, 73));
        CardField.setForeground(new java.awt.Color(187, 187, 185));
        CardField.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(87, 88, 89), 1, true));
        CardField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                CardFieldFocusLost(evt);
            }
        });
        CardField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CardFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(Cancel_button, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(Confirm_button, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel13)
                                        .addGap(18, 18, 18))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel14)
                                        .addGap(63, 63, 63)))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(AdressField)
                                    .addComponent(CardField, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                                    .addComponent(CardValidation, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE))))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Datedata)
                        .addGap(14, 14, 14))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Datedata)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(AdressField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(CardField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CardValidation, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Confirm_button)
                    .addComponent(Cancel_button))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Topbar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(Image_label)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(Topbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Image_label)
                        .addGap(49, 49, 49)))
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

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

    private void AdressFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdressFieldActionPerformed
        
    }//GEN-LAST:event_AdressFieldActionPerformed

    private void CardFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CardFieldActionPerformed

    }//GEN-LAST:event_CardFieldActionPerformed

    private void CardFieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_CardFieldFocusLost
        String campo = CardField.getText();
        String tipo = "Null";
        if(Datos.ValidarTarjeta(campo)){
            switch(Character.getNumericValue(campo.charAt(0))){
                case 5 -> tipo = "Mastercard";
                case 4 -> tipo = "Visa";
                case 3 -> {
                    if(Character.getNumericValue(campo.charAt(1))!= 35){
                        tipo = "American Express";
                    }else {tipo = "JCB";}
                }
                case 6 -> tipo = "Discover";
            }
            CardValidation.setText(tipo +". Tarjeta valida.");
            Confirmar = true;
        }
        else{
            CardValidation.setText("No es valida");
            Confirmar = false;
        }   
        
    }//GEN-LAST:event_CardFieldFocusLost

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        Datedata.setText("Llegará el "+Llegada.getDayOfMonth()+"/"+Llegada.getMonthValue());
        //valores a introducir
        ArrayList<ArrayList> Productos = Datos.GetProductosEnPantalla();
        ImageIcon imagen = new ImageIcon(Productos.get(0).get(7).toString());
        String Nombre = Productos.get(0).get(0).toString();
        String Precio = Productos.get(0).get(1).toString();
        double iva = ((Double.parseDouble(Precio)+1273)*21)/100;
        double totalsiniva = Double.parseDouble(Precio)+1273;
        //Setters
        Image_label.setIcon(imagen);
        jLabel2.setText(Nombre);
        jLabel4.setText(Datos.FormatoNumeros(Precio)+"€");
        jLabel16.setText(Datos.FormatoNumeros("1273")+"€");
        jLabel6.setText(Datos.FormatoNumeros(Double.toString(iva))+"€");
        jLabel8.setText(Datos.FormatoNumeros(Double.toString(totalsiniva + iva))+"€");
    }//GEN-LAST:event_formWindowOpened

    private void Confirm_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Confirm_buttonActionPerformed
        int change = -1;
        if(AdressField.getText().equals("") || CardField.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Complete los campos para continuar","Error",JOptionPane.ERROR_MESSAGE);
        }
        else if(Confirmar == false || AdressField.getText().contains("\"")){
            JOptionPane.showMessageDialog(null,"Ha habido un error al insertar sus datos","Error",JOptionPane.ERROR_MESSAGE);
        }
        else{
            change = JOptionPane.showConfirmDialog(null,"¿Finalizar compra?","",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        }
        if (change == 0){
            ArrayList<ArrayList> userid = SQL.Select_Arraylist("id_usuario", "db_dam.usuarios", "usuario = " + '"' + datos.getUsuario() + '"' + " AND contraseña = " + '"' + datos.getContraseña() + '"');
            String[] Valores = {Datos.ValidarSQL(userid.get(0).get(0).toString()),Datos.ValidarSQL(Infoprod.get(0).get(8).toString()),ActualDate.toString(),Llegada.toString(),Datos.ValidarSQL(AdressField.getText()),"false"};
            String[] Columnas = {"usuario","producto","fecha_compra","fecha_entrega","lugar","entregado"};
            boolean Sentencia = SQL.SentenciaInsert("db_dam.pedidos",Columnas,Valores);
            if(Sentencia){
                JOptionPane.showMessageDialog(null,"Producto adquirido. \nPara más información del pedido acceda a la pestaña \"mis compras\"","",JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            }
        }
    }//GEN-LAST:event_Confirm_buttonActionPerformed

    private void Cancel_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Cancel_buttonActionPerformed
        int change = JOptionPane.showConfirmDialog(null,"¿Está seguro de salir?","",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if (change == 0){
            this.dispose();
        }
    }//GEN-LAST:event_Cancel_buttonActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    javax.swing.JTextField AdressField;
    javax.swing.JButton Cancel_button;
    javax.swing.JTextField CardField;
    javax.swing.JLabel CardValidation;
    javax.swing.JButton Confirm_button;
    javax.swing.JLabel Datedata;
    javax.swing.JLabel Image_label;
    javax.swing.JPanel Topbar;
    javax.swing.JLabel jLabel10;
    javax.swing.JLabel jLabel12;
    javax.swing.JLabel jLabel13;
    javax.swing.JLabel jLabel14;
    javax.swing.JLabel jLabel15;
    javax.swing.JLabel jLabel16;
    javax.swing.JLabel jLabel2;
    javax.swing.JLabel jLabel3;
    javax.swing.JLabel jLabel4;
    javax.swing.JLabel jLabel5;
    javax.swing.JLabel jLabel6;
    javax.swing.JLabel jLabel7;
    javax.swing.JLabel jLabel8;
    javax.swing.JPanel jPanel1;
    javax.swing.JPanel jPanel2;
    javax.swing.JPanel jPanel3;
    javax.swing.JSeparator jSeparator1;
    javax.swing.JSeparator jSeparator2;
    javax.swing.JSeparator jSeparator3;
    // End of variables declaration//GEN-END:variables
}
