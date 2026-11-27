/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gymad;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author 2DAM
 */
public class GestorConexion {
    Connection conn1 = null;
    
    public GestorConexion(){
        try{
            String url =  "jdbc:mysql://localhost:3306/gym";
            String usuario = "root";
            String pass = "";
            conn1= DriverManager.getConnection(url, usuario, pass);
            if(conn1!=null){
                System.out.println("Conectado al gym");
            }
        }catch(SQLException ex){
            System.out.println("Error en la conexión");
        }
    }
     public void cerrarConexion (){
        
        try {
        conn1.close();
        } catch (SQLException ex) {
        System.out.println("ERROR: al cerrar la conexión");
        }
    }

    public Connection getConn1() {
        return conn1;
    }
     
     
    
    
}
