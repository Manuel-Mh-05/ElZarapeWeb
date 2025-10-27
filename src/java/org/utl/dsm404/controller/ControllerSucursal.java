package org.utl.dsm404.controller;

import java.util.List;
import org.utl.dsm404.model.*;
import java.sql.*;
import java.util.ArrayList;

public class ControllerSucursal {
    
    public void insertarSucursal(Sucursal sucursal) throws SQLException {
        String query = "{CALL InsertarSucursal(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        CallableStatement cstm = conn.prepareCall(query);

        try {
            // Set parameters for the stored procedure
            cstm.setString(1, sucursal.getNombre());
            cstm.setString(2, sucursal.getLatitud());
            cstm.setString(3, sucursal.getLongitud());
            cstm.setString(4, sucursal.getFoto());
            cstm.setString(5, sucursal.getUrlWeb());
            cstm.setString(6, sucursal.getHorarios());
            cstm.setString(7, sucursal.getCalle());
            cstm.setString(8, sucursal.getNumCalle());
            cstm.setString(9, sucursal.getColonia());
            cstm.setInt(10, sucursal.getCiudad().getIdCiudad());

            // Execute the stored procedure
            cstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            // Close the connection
            cstm.close();
            conn.close();
        }
    }
    
    public List<Sucursal> getAll() throws SQLException{
        System.out.println("Llegamos al controller");
        String query = "SELECT * FROM sucursal INNER JOIN ciudad ON sucursal.idCiudad = ciudad.idCiudad;";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn =  connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(query);
        ResultSet rs = pstm.executeQuery();
        List<Sucursal> sucursales = new ArrayList<>();
        while(rs.next()){
            sucursales.add(fill(rs));
        }
        rs.close();
        conn.close();
        return sucursales;
    }

    private Sucursal fill(ResultSet rs) throws SQLException {
        Sucursal s = new Sucursal();
        Ciudad c = new Ciudad();
        
        s.setIdSucursal(rs.getInt("idSucursal"));
        s.setNombre(rs.getString("nombre"));
        s.setLatitud(rs.getString("latitud"));
        s.setLongitud(rs.getString("longitud"));
        s.setFoto(rs.getString("foto"));
        s.setUrlWeb(rs.getString("urlWeb"));
        s.setHorarios(rs.getString("horarios"));
        s.setCalle(rs.getString("calle"));
        s.setNumCalle(rs.getString("numCalle"));
        s.setColonia(rs.getString("colonia"));
        s.setActivo(rs.getInt("activo"));
        
        c.setIdCiudad(rs.getInt("idCiudad"));
        //c.setNombre(rs.getNString(""));
        s.setCiudad(c);
        return s;
    }
    
    public List<Ciudad> getAllCiudad(String filtro) throws SQLException{
        String query = "SELECT * FROM ciudad WHERE nombre LIKE '"+filtro+"%' ORDER BY nombre;";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn =  connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(query);
        ResultSet rs = pstm.executeQuery();
        List<Ciudad> ciudades = new ArrayList<>();
        while(rs.next()){
            ciudades.add(fillCiudad(rs));
        }
        rs.close();
        conn.close();
        return ciudades;
    }

    private Ciudad fillCiudad(ResultSet rs) throws SQLException {
        Ciudad c = new Ciudad();
        c.setIdCiudad(rs.getInt("idCiudad"));
        c.setNombre(rs.getString("nombre"));
        return c;
    }
    
    // Método para eliminación lógica
    public void eliminarSucursal(int idSucursal) throws SQLException {
        String query = "{CALL eliminarSucursal(?)}";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        CallableStatement cstm = conn.prepareCall(query);

        try {
            cstm.setInt(1, idSucursal);
            cstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            cstm.close();
            conn.close();
        }
    }
    
    // Método para modificar sucursal
    public void modificarSucursal(Sucursal sucursal) throws SQLException {
        String query = "{CALL actualizarSucursal(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        CallableStatement cstm = conn.prepareCall(query);

        try {
            cstm.setInt(1, sucursal.getIdSucursal());
            cstm.setString(2, sucursal.getNombre());
            cstm.setString(3, sucursal.getLatitud());
            cstm.setString(4, sucursal.getLongitud());
            cstm.setString(5, sucursal.getFoto());
            cstm.setString(6, sucursal.getUrlWeb());
            cstm.setString(7, sucursal.getHorarios());
            cstm.setString(8, sucursal.getCalle());
            cstm.setString(9, sucursal.getNumCalle());
            cstm.setString(10, sucursal.getColonia());
            cstm.setInt(11, sucursal.getCiudad().getIdCiudad());
            cstm.setInt(12, sucursal.getActivo());
            cstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            cstm.close();
            conn.close();
        }
    }
     
}
