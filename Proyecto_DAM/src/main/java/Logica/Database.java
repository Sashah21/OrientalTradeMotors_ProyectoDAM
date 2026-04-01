package Logica;

import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Database {
    //Datos de conexion a la base de datos de forma inicial
    private final String db = "db_dam";
    private final String url = "jdbc:mysql://localhost:3307/" + db;
    private final String user = "acceso";
    private final String password = "root";
    //constructor de la clase
    public Database(){}
    //Estructuras de sentencia
    public boolean SentenciaUpdate(String Tabla,String valores, String Condicion){
        //Define si la sentencia tiene condición o no, y la estructura como sentencia en sí
        //Para colocar los valores es 
        String[] valores_arr = valores.split(" ");
        String SentenciaSet = "";
        int count = 0;
        String sentenciaSQL;
        for (String valor : valores_arr) {
            //Si es el valor final, tiene un formato diferente
            if(!(valores_arr[valores_arr.length-1].equals(valor))){
                //Impar = Dato a cambiar, Par = valor que sustituye
                if (count % 2 == 0){SentenciaSet = SentenciaSet +(valor + " = ");}
                else{SentenciaSet = SentenciaSet + ('"'+valor+'"'+", ");}
            }else{
                SentenciaSet = SentenciaSet + ('"'+valor+'"');
            }
            count++;
        }
        if (Condicion == null){
            sentenciaSQL = ("UPDATE " + Tabla + " SET " + SentenciaSet);
        }else{
            sentenciaSQL = ("UPDATE " + Tabla + " SET " + SentenciaSet + " WHERE "+ Condicion);
        }
        System.out.print(sentenciaSQL);
        //crea la conexion y ejecuta la sentencia
        try {
        Statement Update = DriverManager.getConnection(url, user, password).createStatement();
        Update.executeUpdate(sentenciaSQL);
        Update.close();
        return true;
        } 
        catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,"Error al ejecutar la sentencia");
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, null, ex);
        return false;
        }
    }
    public void SentenciaDelete(String Tabla,String Condicion){
        //Estructura los datos como sentencia
        String sentenciaSQL = ("DELETE FROM " + Tabla + " WHERE " + Condicion);
        //Crea la conexion y ejecuta la sentencia
        try {
           Statement Delete = DriverManager.getConnection(url, user, password).createStatement();
           Delete.executeUpdate(sentenciaSQL);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,"Error al ejecutar la sentencia");
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    /**
     * @param Tabla Tabla de cual saldrán las consultas
     * @param Columnas deben ir separados por un espacio
     * @param Valores deben ir separados por un espacio
     */
    public boolean SentenciaInsert(String Tabla, String[] Columnas, String[] Valores){
        //Estructura los datos como sentencia
        System.out.print("columnas = "+Arrays.toString(Columnas)+"\n"+"valores = "+Arrays.toString(Valores)+"\n");
        String StringValores = "(";
        String StringColumnas = "(";
        for (String columna_nombre : Columnas) {
                    StringColumnas = StringColumnas +(columna_nombre+ ", ");
        }
        for (String Valor : Valores) {
            if(Valor.equals("false")||Valor.equals("true")){
                StringValores = StringValores +(Valor+ ", ");
            }else{
                StringValores = StringValores +('"'+Valor+'"'+ ", ");
            }
        }
        StringColumnas = StringColumnas.substring(0, StringColumnas.length()-2) + StringColumnas.substring(StringColumnas.length()-1) +")";
        StringValores = StringValores.substring(0,StringValores.length()-2) + StringValores.substring(StringValores.length()-1)+")";
        System.out.print(StringColumnas+"\n"+StringValores+"\n");
        String sentenciaSQL = "INSERT INTO " + Tabla + StringColumnas +" VALUES " + StringValores;
         System.out.print(sentenciaSQL);
        //Crea la conexion y ejecuta la sentencia
        try {
            Statement Insert = DriverManager.getConnection(url, user, password).createStatement();
            Insert.executeUpdate(sentenciaSQL);
            Insert.close();
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,"Error al ejecutar la sentencia");
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }  
    /**
     * @param Columnas Deben de ir separados por una coma
     * @param Tabla
     * @param Condicion
     * @return ArrayList bidimensional donde cada Array hijo es una fila del resultado de la sentencia
     */
    public ArrayList Select_Arraylist(String Columnas, String Tabla,String Condicion){
        try {
            String sentenciaSQL;
            if (!(Condicion == null)){
                sentenciaSQL = ("SELECT "+Columnas+" FROM "+Tabla+" WHERE "+Condicion);
            }else{
                sentenciaSQL = "SELECT "+Columnas+" FROM "+Tabla;
            }
//          System.out.print("Sentencia SQL: " + sentenciaSQL + "\n");
            //Crea la conexion y ejecuta la sentencia
            Statement Select = DriverManager.getConnection(url, user, password).createStatement();
            ResultSet sentencia = Select.executeQuery(sentenciaSQL);

            //Comprobación de la sesión
            if(Tabla == "`db_dam`.`usuarios`" && Datos.isInicioSesion() == false && sentencia.next()){
                ArrayList<String> Lectura_sentencia = new ArrayList();
                Lectura_sentencia.add(sentencia.getObject("usuario").toString());
                Datos.setInicioSesion(true);
                Select.close();
                sentencia.close();
                return Lectura_sentencia;
                }
            //adicion de datos al ArrayList Bidimensional
            ArrayList<ArrayList> Lectura_sentencia = new ArrayList();
            int RScolumnas = sentencia.getMetaData().getColumnCount();
            while(sentencia.next()){
                ArrayList<String> FilaSentencia = new ArrayList();
                 for (int i = 1; i <= RScolumnas; i++) {
                    FilaSentencia.add(sentencia.getObject(i).toString());
                }
                Lectura_sentencia.add(FilaSentencia);
            }
            //final del metodo
            Select.close();
            sentencia.close();;
            return Lectura_sentencia;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,"Error al ejecutar la sentencia");
            Logger.getLogger(Database.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
}
