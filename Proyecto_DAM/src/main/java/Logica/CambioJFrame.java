package Logica;

import GUI.Compra.ConfirmaCompra;
import GUI.Compra.MisCompras;
import GUI.Inicio_Registro.IniciarSesion;
import GUI.Inicio_Registro.Register;
import GUI.Explorer;
import GUI.Opciones_cuenta;
import GUI.PaginaPrincipal;
import GUI.VistaProductos;
import GUI.WishList;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class CambioJFrame {
    
    public static void CerrarSesion(JFrame ventana){
        int option = JOptionPane.showConfirmDialog(null, "¿Seguro que quieres cerrar sesión?", "", JOptionPane.YES_NO_OPTION);
        switch(option){
            case 0:
                ventana.setVisible(false);
                IniciarSesion pagina = new IniciarSesion();
                Datos restaurar = new Datos();
                restaurar.setContraseña("");
                restaurar.setUsuario("");
                Datos.setInicioSesion(false);
                pagina.setLocationRelativeTo(null);
                pagina.setVisible(true);
                ventana.dispose();
                break;
        }
    }
    public static void InfoSesion(JFrame ventana){
        String confirm_pass = JOptionPane.showInputDialog(null, null, "Confirmar contraseña", 3);
        Datos get_info = new Datos();
        try{
        if(confirm_pass != "" && confirm_pass.equals(get_info.getContraseña())){
                ventana.setVisible(false);
                Opciones_cuenta pagina = new Opciones_cuenta();
                pagina.setLocationRelativeTo(null);
                pagina.setVisible(true);
                ventana.dispose();
        } else{
            JOptionPane.showMessageDialog(null,"No se pudo acceder a la información.");
        }
        }catch(java.lang.NullPointerException e){}
    }
    public static void Explorer(JFrame ventana){
        Explorer pagina = new Explorer();
        pagina.setVisible(true);
        pagina.setLocationRelativeTo(null);
        ventana.setVisible(false);
        ventana.dispose();
    }
    public static void Inicio(JFrame ventana){
        Database SQL = new Database();
        Datos.setProductosDelMomento(SQL.Select_Arraylist("*","db_dam.producto_armado_vendedor ORDER BY RAND() LIMIT 4;",null));
        PaginaPrincipal pagina = new PaginaPrincipal();
        pagina.setVisible(true);
        pagina.setLocationRelativeTo(null);
        ventana.setVisible(false);
        ventana.dispose();
    }
    public static void Registro(JFrame ventana){
        Register pagina = new Register();
        pagina.setLocationRelativeTo(null);
        pagina.setVisible(true);
        ventana.setVisible(false);
        ventana.dispose();
    }
    public static void InicioSesion(JFrame ventana){
        IniciarSesion pagina = new IniciarSesion();
        pagina.setLocationRelativeTo(null);
        pagina.setVisible(true);
        ventana.setVisible(false);
        ventana.dispose();
     }
    public static void VistaProductos(JFrame ventana,String Prod_id){
        String where = "id_producto = "+Prod_id+" UNION (SELECT * FROM Producto_armado_vendedor WHERE id_producto != " +Prod_id+ " ORDER BY rand() LIMIT 3);";
        Database SQL = new Database();
        Datos.SetProductosEnPantalla(SQL.Select_Arraylist("*", "Producto_armado_vendedor", where));
        System.out.print(Datos.GetProductosEnPantalla().getFirst().toString()+"\n");
        VistaProductos prod = new VistaProductos();
        prod.setLocationRelativeTo(null);
        prod.setVisible(true);
        ventana.setVisible(false);
        ventana.dispose();
    }
    public static void Wishlist(JFrame ventana){
        WishList pagina = new WishList();
        pagina.setLocationRelativeTo(null);
        pagina.setVisible(true);
        ventana.setVisible(false);
        ventana.dispose();
    }
    public static void ProdConfirm(JFrame ventana){
        ConfirmaCompra pagina = new ConfirmaCompra();
        pagina.setVisible(true);
        pagina.setLocationRelativeTo(null);
    }
    public static void Myprod(JFrame ventana){
        MisCompras pagina = new MisCompras();
        pagina.setVisible(true);
        pagina.setLocationRelativeTo(null);
        ventana.setVisible(false);
        ventana.dispose();
    }
}
