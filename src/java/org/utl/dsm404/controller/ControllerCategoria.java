package org.utl.dsm404.controller;

import org.utl.dsm404.controller.ConecctionMysql;
import java.util.List;
import org.utl.dsm404.model.Categoria;
import java.sql.*;
import java.util.ArrayList;

public class ControllerCategoria {

    
    public List<Categoria> getAll() throws SQLException {
        String query = "SELECT * FROM categoria;";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        List<Categoria> categorias = new ArrayList<>();
        
        try {
            conn = connMysql.open();
            pstm = conn.prepareStatement(query);
            rs = pstm.executeQuery();
            while (rs.next()) {
                categorias.add(fill(rs));
            }
        } finally {
            if (rs != null) rs.close();
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        }
        
        return categorias;
    }

    private Categoria fill(ResultSet rs) throws SQLException {
        Categoria c = new Categoria();
        c.setIdCategoria(rs.getInt("IdCategoria"));
        c.setDescripcion(rs.getString("Descripcion"));
        c.setTipo(rs.getString("Tipo"));
        c.setActivo(rs.getInt("Activo"));
        return c;
    }

    public int insert(Categoria c) throws SQLException {
        String sql = "{CALL insertar_categoria(?,?)}";
        ConecctionMysql connMySQL = new ConecctionMysql();
        Connection conn = null;
        CallableStatement cstmt = null;
        
        try {
            conn = connMySQL.open();
            cstmt = conn.prepareCall(sql);
            cstmt.setString(1, c.getDescripcion());
            cstmt.setString(2, c.getTipo());
            cstmt.executeUpdate();
        } finally {
            if (cstmt != null) cstmt.close();
            if (conn != null) conn.close();
        }
        
        return c.getIdCategoria();
    }

    public void update(Categoria c) throws SQLException {
        String sql = "{call actualizar_categoria (?,?,?,?) }";
        ConecctionMysql connMySQL = new ConecctionMysql();
        Connection conn = null;
        CallableStatement cstmt = null;
        
        try {
            conn = connMySQL.open();
            cstmt = conn.prepareCall(sql);
            cstmt.setInt(1, c.getIdCategoria());
            cstmt.setString(2, c.getDescripcion());
            cstmt.setString(3, c.getTipo());
            cstmt.setInt(4, c.getActivo());
            cstmt.executeUpdate();
        } finally {
            if (cstmt != null) cstmt.close();
            if (conn != null) conn.close();
        }
    }

    public void delete(Categoria c) throws SQLException {
        String sql = "{call eliminar_Categoria( ? )}";
        ConecctionMysql connMySQL = new ConecctionMysql();
        Connection conn = null;
        CallableStatement cstmt = null;
        
        try {
            conn = connMySQL.open();
            cstmt = conn.prepareCall(sql);
            cstmt.setInt(1, c.getIdCategoria());
            cstmt.executeUpdate();
        } finally {
            if (cstmt != null) cstmt.close();
            if (conn != null) conn.close();
        }
    }
}
