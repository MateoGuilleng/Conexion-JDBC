/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitaldb.connectivity;
import java.sql.*;
/**
 *
 * @author USER
 */
public class dbConnection {
    static String url = "jdbc:mysql://localhost:3306/hospitaldb";
    static String user = "root";
    static String pass = "7099";
    
    public static Connection conectar(){
        Connection conn = null;
        try{
            conn = DriverManager.getConnection(url, user, pass);
            
            System.out.println(conn + "Conexion exitosa");
        }catch (SQLException e){
            e.printStackTrace();
        }
        
        return conn;
    }
}
    