/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm.vista;

import java.sql.*;


/**
 *
 * @author juanp
 */
public class ConexionBaseDatos {
    Connection conn;
    
    public Connection open(){
        String user = "root";
        String password = "admin";
        String url = "jdbc:mysql://127.0.0.1:3306/daq1";
        String parametros = "?useSSL=false&useUnicode=true&characterEncoding=utf-8";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url+parametros,user,password);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
