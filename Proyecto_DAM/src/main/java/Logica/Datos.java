package Logica;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.GridLayout;
import java.awt.event.MouseListener;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextPane;

public class Datos{
    //valores declarados
    private static boolean InicioSesion = false;    
    private static String Usuario;
    private static String Contraseña;
    public static int Prod_num = 0;
    private static ArrayList<ArrayList> ProductosEnPantalla;
    private static ArrayList<ArrayList> ProductosDelMomento;
        //      0 nombre, 1 precio, 2 localizacion, 3 kilometraje, 
        //      4 año, 5 vendedor, 6 descripcion, 7 Prod_foto, 8 Prod_id
    
    //Getters y setters
    public static void setInicioSesion(boolean InicioSesion) {
        Datos.InicioSesion = InicioSesion;
    }
    public static boolean isInicioSesion() {
        return InicioSesion;
    }
    public String getUsuario() {
        return Usuario;
    }
    public String getContraseña() {
        return Contraseña;
    }
    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }
    public void setContraseña(String Contraseña) {
        this.Contraseña = Contraseña;
    }
    public static ArrayList GetProductosEnPantalla() {
        return ProductosEnPantalla;
    }
    public static void SetProductosEnPantalla(ArrayList DatosDeProducto) {
        Datos.ProductosEnPantalla = DatosDeProducto;
    }
    public static ArrayList getProductosDelMomento() {
        return ProductosDelMomento;
    }
    public static void setProductosDelMomento(ArrayList ProductosDelMomento) {
        Datos.ProductosDelMomento = ProductosDelMomento;
    }

    //Métodos de validación y formato
    public static boolean ValidarTarjeta(String Tarjeta){
        if(Tarjeta.contains(" ")){
           Tarjeta = Tarjeta.replace(" ", "");
        }
        if(Tarjeta.matches("\\d+")){
            boolean alternar = false;
            int suma = 0;
            for (int i = Tarjeta.length()-1;i >= 0; i--){
                int numero = Integer.parseInt(Character.toString(Tarjeta.charAt(i)));
            if (alternar){
               numero = numero*2;
               if (numero > 9){
                   numero = numero - 9;
                }
                }
                suma += numero; 
                alternar = !alternar;
            }
            return (suma % 10 == 0);
        }
        else{
            return (false);
        }
    }
    public static LocalDate Sumadefecha(LocalDate fecha, int suma_de_dias){
        //31 28/29 31 30 31 31 30 31 30 31 30 31
        // 1   2    3  4  5  6  7  8  9 10 11 12
        ArrayList<Integer> meses_treinta_uno = new ArrayList<>(Arrays.asList(1, 3, 5, 6, 8, 10, 12));
        ArrayList<Integer> meses_treinta = new ArrayList<>(Arrays.asList(4, 7, 9, 11));
        int dia = fecha.getDayOfMonth();
        int mes = fecha.getMonthValue();
        int año = fecha.getYear();
        dia = dia + suma_de_dias;
        if (meses_treinta_uno.contains(mes)){
            while (dia > 31){
                dia = dia-31;
                mes++;
            }
        }
        else if(meses_treinta.contains(mes)){
            while(dia > 30){
                dia = dia-30;
                mes++;
            }
        } 
        else{
            if((año % 4 == 0 && año % 100 != 0) || año % 400 == 0){
                while(dia > 29){
                    dia = dia-29;
                mes++;
                }
            }
            else{
                while(dia > 29){
                    dia = dia-28;
                mes++;  
                }
            }
        }
        if (mes > 12){
            mes = mes-12;
        }
        return (LocalDate.of(año, mes, dia));
    }
    public static String ValidarSQL (String SQL){
        String regex = "['\";:()\\[\\]<>*+=%]";
        String SQL_Formateado = SQL.replaceAll(regex, "");
        return SQL_Formateado;
    }
    public static boolean ValidarCorreo(String Email){
        String FiltroCorreos = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        if(Email.matches(FiltroCorreos)){
            return true;
        }else{return false;}
    };
    public static boolean ValidarContraseña(String Contraseña){
        String FiltroContraseña = "[^\"]{10,}";
        if(Contraseña.matches(FiltroContraseña)){
            return true;
        }else{return false;}
    };
    public static boolean ValidarUsuarios(String Usuario){
        String FiltroUsuarios = "[a-zA-Z0-9]{5,}";
        if(Usuario.matches(FiltroUsuarios)){
            return true;
        }else{return false;}
    };
    public static boolean ValidarNombres(String Nombre){
        String FiltroNombres = "[A-Za-z]{3,}";
        if(Nombre.matches(FiltroNombres)){
            return true;
        }else{return false;}
    };
    public static boolean VerificarDatos(String Nombre,String Apellido,String Usuario, String Email,String Contraseña){
        boolean iscorrect = false;
        String regex = "^[^\\s@\"]+@[^\\s@\"]+\\.[^\\s@\"]+$";
        //identifica si falta algún dato
        if (Nombre.equals("")|| Apellido.equals("")||Usuario.equals("")|| Contraseña.equals("") || Email.equals("") ){
            JOptionPane.showMessageDialog(null,"Algún dato está incompleto");
        //identifica si los datos concuerdan con los filtros
        }
        else if(!(ValidarNombres(Nombre))
                ||!(ValidarNombres(Apellido))
                ||!(ValidarUsuarios(Usuario))
                ||!(ValidarContraseña(Contraseña))
                ||!(ValidarCorreo(Email))){
                JOptionPane.showMessageDialog(null,"Algún dato está incorrecto");
        } 
        else {
            iscorrect = true;
        } return(iscorrect);
    }
    public static String FormatoNumeros(String StringNum){
        String decimal = StringNum.substring(StringNum.length()-3);
        if (!decimal.contains(".")|| decimal.equals(".00")){
            DecimalFormat FormatoDinero = new DecimalFormat("###,###");
            if (decimal.equals(".00")){
                StringNum = StringNum.substring(0, StringNum.length()-3);
            }
            double numero = Double.parseDouble(StringNum);
            return FormatoDinero.format(numero);
        }
        else{
            DecimalFormat FormatoDinero = new DecimalFormat("###,###.##");
            double numero = Double.parseDouble(StringNum);
            return FormatoDinero.format(numero);
        }
    }
    public static String FormatoUpdate(String[] CampoSentencia, String[] DatosSentencia){
        String FormatoUpdate;
        ArrayList<String> SetUpdateArr = new ArrayList();
        int i = 0, j = 0;
        while (i < CampoSentencia.length || j < DatosSentencia.length) {
            if (i < CampoSentencia.length) {
                SetUpdateArr.add(CampoSentencia[i++]);
            }
            if (j < DatosSentencia.length) {
                SetUpdateArr.add(DatosSentencia[j++]);
            }
        }
        FormatoUpdate = String.join(" ", SetUpdateArr);
        return(FormatoUpdate);
    }
    public static String[] OpcionesDatos(String[] Campos, String[] Respaldo){
        String DatosSentencia[] = new String[Campos.length];
        int i = 0;
        //Creación de la sentencia
        for (String Valor : Campos) {
            if (Valor.isEmpty()){
                DatosSentencia[i] = Respaldo[i];
            }else{
                DatosSentencia[i] = Valor;
            }
            i++;
        }
        return(DatosSentencia);
    }
    //Métodos de Clonación
    public static Component ClonarComp(Component OriginalComp){
        switch (OriginalComp.getClass().getSimpleName()){
            case "JLabel" -> {
                JLabel LabelClon = new JLabel();
                JLabel Labeloriginal = (JLabel) OriginalComp;
                //parametros de texto
                LabelClon.setFont(Labeloriginal.getFont());
                LabelClon.setHorizontalAlignment(Labeloriginal.getHorizontalAlignment());
                LabelClon.setVerticalAlignment(Labeloriginal.getVerticalAlignment());
                LabelClon.setText(Labeloriginal.getText());
                //parametros de borde y customizacion
                LabelClon.setBackground(Labeloriginal.getBackground());
                LabelClon.setForeground(Labeloriginal.getForeground());
                LabelClon.setBorder(Labeloriginal.getBorder());
                //parametros de tamaño y posicion
                LabelClon.setSize(Labeloriginal.getSize());
                LabelClon.setLocation(Labeloriginal.getLocation());
                LabelClon.setBounds(Labeloriginal.getBounds());
                LabelClon.setPreferredSize(Labeloriginal.getPreferredSize());
                LabelClon.setMinimumSize(Labeloriginal.getMinimumSize());
                return LabelClon;
            }
            case "JTextPane" -> {
                JTextPane JTPClon = new JTextPane();
                JTextPane JTPOriginal = (JTextPane) OriginalComp;
                //parametros de texto
                JTPClon.setText(JTPOriginal.getText());
                JTPClon.setFont(JTPOriginal.getFont());
                JTPClon.setEnabled(false);
                JTPClon.setForeground(JTPOriginal.getForeground());
                JTPClon.setBackground(JTPOriginal.getBackground());
                //parametros de borde 
                JTPClon.setBorder(JTPOriginal.getBorder());
                //parametros de tamaño y posicion
                JTPClon.setSize(JTPOriginal.getSize());
                JTPClon.setLocation(JTPOriginal.getLocation());
                JTPClon.setBounds(JTPOriginal.getBounds());
                JTPClon.setPreferredSize(JTPOriginal.getPreferredSize());
                JTPClon.setDisabledTextColor(JTPOriginal.getDisabledTextColor());
                return JTPClon;
            }
            case "JPanel" -> {
                JPanel JPOriginal = (JPanel) OriginalComp;
                JPanel JPCloned = new JPanel(JPOriginal.getLayout());
                if(((JPanel) OriginalComp).getLayout() instanceof GroupLayout){
                    GroupLayout LayCloned = new GroupLayout(null);
                    JPCloned.setLayout(LayCloned);
                }else{
                    JPCloned.setLayout(((JPanel) OriginalComp).getLayout());
                }
                if(OriginalComp.isOpaque()){
                    JPCloned.setOpaque(true);
                }else{JPCloned.setOpaque(false);}
                if(OriginalComp.isFocusable()){
                    JPCloned.setFocusable(true);
                }else{JPCloned.setFocusable(false);}
                if(OriginalComp.isEnabled()){
                    JPCloned.setEnabled(true);
                }else{JPCloned.setEnabled(false);}
                if(OriginalComp.isDoubleBuffered()){
                    JPCloned.setDoubleBuffered(true);
                }else{JPCloned.setDoubleBuffered(false);}
                //escala
                JPCloned.setSize(JPOriginal.getSize());
                JPCloned.setPreferredSize(JPOriginal.getSize());
                JPCloned.setMinimumSize(JPOriginal.getMinimumSize());
                JPCloned.setMaximumSize(JPOriginal.getMaximumSize());
                //Disposicion
                JPCloned.setBackground(JPOriginal.getBackground());
                JPCloned.setBorder(JPOriginal.getBorder());
                JPCloned.setLocation(JPOriginal.getLocation());
                JPCloned.setAlignmentX(JPOriginal.getAlignmentX());
                JPCloned.setAlignmentY(JPOriginal.getAlignmentX());
                JPCloned.setFont(JPOriginal.getFont());
                JPCloned.setCursor(JPOriginal.getCursor());
                return JPCloned;
            }
            case "JCheckBox" -> {
                JCheckBox JCBOriginal = (JCheckBox) OriginalComp;
                JCheckBox JCBCloned = new JCheckBox();
                
                JCBCloned.setSize(JCBOriginal.getSize());
                JCBCloned.setLocation(JCBOriginal.getLocation());
                JCBCloned.setBounds(JCBOriginal.getBounds());
                JCBCloned.setPreferredSize(JCBOriginal.getPreferredSize());
                JCBCloned.setMinimumSize(JCBOriginal.getMinimumSize());
                JCBCloned.setOpaque(JCBOriginal.isOpaque());
                
                JCBCloned.setBackground(JCBOriginal.getBackground());
                JCBCloned.setForeground(JCBOriginal.getForeground());
                JCBCloned.setFont(JCBOriginal.getFont());
                JCBCloned.setHorizontalAlignment(JCBOriginal.getHorizontalAlignment());
                JCBCloned.setVerticalAlignment(JCBOriginal.getVerticalAlignment());
                
                JCBCloned.setEnabled(JCBOriginal.isEnabled());
                JCBCloned.setSelected(JCBOriginal.isSelected());
                return JCBCloned;
            }
        }
        return null;
    }
    public static JPanel ClonarPlantilla(JPanel originalJP){
        //Panel nuevo
        JPanel ClonJP = new JPanel(originalJP.getLayout());
        javax.swing.GroupLayout GroupLayout = new javax.swing.GroupLayout(ClonJP);
        for (Component OriginalComp: originalJP.getComponents()){
            Component CompCloned = ClonarComp(OriginalComp);
            ClonJP.add(CompCloned);
        }
        //parametros de tamaño y layout
        ClonJP.setBorder(originalJP.getBorder());
        ClonJP.setPreferredSize(originalJP.getPreferredSize());
        //parametro de fondo y visualizacion
        ClonJP.setOpaque(false);
        ClonJP.setLayout(GroupLayout);
        ClonJP.setBackground(originalJP.getBackground());
        ClonJP.setVisible(true);
        //Return
        return ClonJP;
    }
    public static ArrayList ExplorerJPanels(JPanel Expositor, JPanel Plantilla,ArrayList<ArrayList> info_productos,MouseListener Hiperlink){
        GridLayout cambiolayout = (GridLayout) Expositor.getLayout();
        cambiolayout.setRows(info_productos.size());
        Expositor.removeAll();
        ArrayList<JPanel> ListJPanel = new ArrayList();
        int num = 1;
        //Componentes
        for(ArrayList Producto : info_productos){
            //nuevo JPanel
            JPanel Clon = ClonarPlantilla(Plantilla);
            //Editar por cada componente en el JP clonado
            for(Component comp : Clon.getComponents()){
                //Segun el tipo de componente
                switch(comp.getClass().getSimpleName()){
                    case "JLabel":
                        JLabel original = (JLabel)comp;
                        //Set segun el tipo de JLabel
                        switch(original.getText()){
                            case "name_edit" ->{ 
                                original.setText(Producto.get(0).toString());
                                original.setCursor(new Cursor(Cursor.HAND_CURSOR));
                                original.setName("Coche"+num);
                            }
                            case "price_edit" -> original.setText(FormatoNumeros(Producto.get(1).toString())+"€");
                            case "km_edit" -> original.setText(FormatoNumeros(Producto.get(2).toString())+" KM's");
                            case "year_edit" -> original.setText(Producto.get(3).toString());
                            case "image_edit" -> {
                                ImageIcon icono = new ImageIcon(Producto.get(5).toString());
                                original.setIcon(icono);
                            }
                        }
                        System.out.print("Componente clonado: "+ ((JLabel) comp).getText()+"\n");
                        break;
                    case "JTextPane":
                        ((JTextPane) comp).setText(Producto.get(4).toString());
                        System.out.print("Componente clonado: "+ ((JTextPane) comp).getText()+"\n");
                        break;
                }
            }
            ListJPanel.add(Clon);
            num++;
            System.out.print("\nJPanel Clonado\n\n");
        }
        //Listeners
        for(Component componente : ListJPanel){
            JPanel jpanel = (JPanel)componente;
            for(Component subcomp : jpanel.getComponents()){
                try{
                if(subcomp instanceof JLabel && subcomp.getName().contains("Coche")){
                    subcomp.addMouseListener(Hiperlink);
                }
                }catch(java.lang.NullPointerException e){}
            }
        }
        return (ListJPanel);
    }
    public static ArrayList<JPanel> MisComprasJPanels(JPanel Expositor, JPanel Plantilla,ArrayList<ArrayList> info_productos){
        // 0 Nombre 1 Precio 2 Vendedor 3 Descripcion 4 Fecha de compra 5 Fecha de entrega 6 lugar 7 entregado
        GridLayout cambiolayout = (GridLayout) Expositor.getLayout();
        cambiolayout.setRows(info_productos.size());
        Expositor.removeAll();
        ArrayList<JPanel> ListJPanel = new ArrayList();
        for(ArrayList Producto : info_productos){
            //nuevo JPanel
            JPanel Clon = ClonarPlantilla(Plantilla);
            //Editar por cada componente en el JP clonado
            for(Component comp : Clon.getComponents()){
                //Segun el tipo de componente
                switch(comp.getClass().getSimpleName()){
                    case "JLabel" -> {
                        JLabel original = (JLabel)comp;
                        //Set segun el tipo de JLabel
                        switch(original.getText()){
                            case "nombre_lbl_edit" -> original.setText(Producto.get(0).toString());
                            case "fecha_llegada_edit" -> original.setText(Producto.get(5).toString());
                            case "fecha_compra_edit" -> original.setText(Producto.get(4).toString());
                            case "Adress_edit" -> original.setText(Producto.get(6).toString());
                            case "price_lbl_edit" -> original.setText(FormatoNumeros(Producto.get(1).toString())+"€");
                            case "Seller_edit" -> original.setText(Producto.get(2).toString());
                        }
                        System.out.print("Componente clonado: "+ ((JLabel) comp).getText()+"\n");
                    }
                    case "JTextPane" -> {
                        ((JTextPane) comp).setText(Producto.get(3).toString());
                        System.out.print("Componente clonado: "+ ((JTextPane) comp).getText()+"\n");
                    }
                    case "JCheckBox" -> {
                        if (Integer.parseInt(Producto.get(7).toString()) == 0){
                            ((JCheckBox) comp).setSelected(false);
                        } else {
                            ((JCheckBox) comp).setSelected(true);
                        }
                    }
                }
            }
            ListJPanel.add(Clon);
            System.out.print("\nJPanel Clonado\n\n");
        }
        return (ListJPanel);
    }
}