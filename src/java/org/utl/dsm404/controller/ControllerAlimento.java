/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm404.controller;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.utl.dsm404.model.Categoria;
import org.utl.dsm404.model.Producto;

/**
 *
 * @author marti
 */
public class ControllerAlimento {
    // ---------------------- INSERT ---------------------------
    public void insert(Producto p) throws SQLException {
        //Definimos la consulta SQL que invoca al Stored Procedure
        String sql = "{call insertar_producto(?,?,?,?,?)}"; //Datos producto

        //Con este objeto nos conectamos a la base de datos
        ConecctionMysql connMysql = new ConecctionMysql();
        //Abrimos la conexión con la base de datos
        Connection conn = connMysql.open();
        //Con este objeto invocamos al store procedure
        CallableStatement cstmt = conn.prepareCall(sql);
        // Establecemos los parámetros de los datos personales en el orden
        // en que son pedidos por el store procedure, comenzando en 1
        cstmt.setString(1, p.getNombre());
        cstmt.setString(2, p.getDescripcion());
        cstmt.setString(3, p.getFoto());
        cstmt.setDouble(4, p.getPrecio());
        cstmt.setInt(5, p.getCategoria().getIdCategoria());
        //Ejecutamos el stored procedure
        cstmt.executeUpdate();

        //Cerramos los objetos de BD
        cstmt.close();
        conn.close();
    }
    
    // ---------------------- UPDATE ---------------------------
    public void update(Producto p) throws SQLException {
        //Definimos la consulta SQL que invoca al stored procedure
        String sql = "{call actualizar_producto(?,?,?,?,?,?,?)}";//Datos producto
        //Con este objeto conectamos a la BD
        ConecctionMysql connMysql = new ConecctionMysql();
        //Abrimos la conexión con la BD
        Connection conn = connMysql.open();
        //Con este objeto invocaremos al stored procedure
        CallableStatement cstmt = conn.prepareCall(sql);
        //Establecemos los parámetros de los datos personales en el orden
        // en que los pide el stored procedure, comenzando en 1
        cstmt.setInt(1, p.getIdProducto());
        cstmt.setString(2, p.getNombre());
        cstmt.setString(3, p.getDescripcion());
        cstmt.setString(4, p.getFoto());
        cstmt.setDouble(5, p.getPrecio());
        cstmt.setInt(6, p.getCategoria().getIdCategoria());
        cstmt.setInt(7, p.getActivo());
        //Ejecutamos el stored procedure
        cstmt.executeUpdate();
        cstmt.close();
        conn.close();
    }
    
    // ---------------------- DELETE ---------------------------
    public void delete(Producto p) throws SQLException {
        //Definimos la consulta SQL que invoca al stored procedure
        String sql = "{call eliminar_producto(?)}";
        //Con este objeto nos conectamos a la BD
        ConecctionMysql connMysql = new ConecctionMysql();
        //Abrimos la conexión con la BD
        Connection conn = connMysql.open();
        //Con este objeto invocaremos al stored procedure
        CallableStatement cstmt = conn.prepareCall(sql);
        //Establecemos los parámetros de los datos personales en el orden
        //en que los pide el procedimiento almacenado, comenzando en 1:
        cstmt.setInt(1, p.getIdProducto());
        //Ejecutamos el stored procedure
        cstmt.executeUpdate();
        cstmt.close();
        conn.close();
    }
    
    // ---------------------- GET ALL --------------------------
    public List<Producto> getAll(int filtro) throws SQLException {
        System.out.println("Llegamos al controller");
        String query = "";
        if (filtro == 1) {
            query = "SELECT * FROM vista_producto WHERE activo=1;";
        } else if (filtro == 0) {
            query = "SELECT * FROM vista_producto WHERE activo=0;";
        } else if (filtro == 2) {
            query = "SELECT * FROM vista_alimento;";
        }
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        List<Producto> productos = new ArrayList<>();

        try {
            conn = connMysql.open();
            pstm = conn.prepareStatement(query);
            rs = pstm.executeQuery();
            while (rs.next()) {
                productos.add(fill(rs));
            }
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (pstm != null) {
                pstm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return productos;
    }
    // ----------------------- FILL ---------------------------
    private Producto fill(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        Categoria c = new Categoria();
        p.setIdProducto(rs.getInt("idProducto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setFoto(rs.getString("foto"));
        p.setPrecio(rs.getFloat("precio"));
        c.setIdCategoria(rs.getInt("idCategoria"));
        p.setIdCategoria(c);
        c.setTipo(rs.getString("tipo"));
        p.setTipo(c);
        p.setActivo(rs.getInt("activo"));
        return p;
    }
}
