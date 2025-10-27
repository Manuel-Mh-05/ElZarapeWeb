/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm404.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jivmz
 */
public class ConecctionMysql {
    Connection conn;

    public Connection open() throws SQLException {
        String user = "root";
        String password = "root";
        String url = "jdbc:mysql://127.0.0.1:3306/zarape";
        String parametros = "?useSSL=false&useUnicode=true&characterEncoding=utf-8";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url+parametros,user,password);
            return conn;
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
            Logger.getLogger(ConecctionMysql.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
}
