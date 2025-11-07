/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.controlador.crudweb.reportes;


import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author PC
 */
public class conexion {
    
    private final String base="bdwis";
    private final String user="root";
    private final String password="12345";
    private final String url="jdbc:mysql://localhost:3306/bdwis";
    private Connection con= null;
    
    public Connection getConexion(){
        try {
        Class.forName("com.mysql.jdbc.Driver");
        con=(Connection) DriverManager.getConnection(this.url, this.user, this.password);
        } catch (Exception e) {
        
        System.err.println(e);
        
        }
        return con;
        
    
    }
}
