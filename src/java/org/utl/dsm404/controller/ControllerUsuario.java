package org.utl.dsm404.controller;

import org.utl.dsm404.controller.ConecctionMysql;
import org.utl.dsm404.model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControllerUsuario {
public int insert(Usuario u) throws Exception { 
    String sql = "{call insertarUsuario(?, ?, ?, ?)}"; // Revisa que esta consulta coincida con el procedimiento almacenado

    ConecctionMysql connMysql = new ConecctionMysql();
    Connection conn = connMysql.open();
    CallableStatement cstmt = conn.prepareCall(sql);

    cstmt.setString(1, u.getNombre());
    cstmt.setString(2, u.getContrasenia());
    cstmt.setInt(3, u.getActivo());
    cstmt.registerOutParameter(4, Types.INTEGER); // El cuarto parámetro debe ser un OUT en la base de datos

    cstmt.executeUpdate();
    int idGenerado = cstmt.getInt(4); // Obtiene el ID generado

    cstmt.close();
    conn.close();

    return idGenerado;
}


  public void update(Usuario u) throws Exception {
    String sql = "{call actualizarUsuario(?, ?, ?)}"; // Procedimiento almacenado

    // Establecer conexión con la base de datos
    ConecctionMysql connMysql = new ConecctionMysql();
    Connection conn = connMysql.open();

    CallableStatement cstmt = conn.prepareCall(sql);

    // Asignar los valores de los parámetros
    cstmt.setString(1, u.getIdUsuario());       // ID del usuario
    cstmt.setString(2, u.getNombre());       // Nombre del usuario
    cstmt.setString(3, u.getContrasenia());  // Contraseña del usuario
    // cstmt.setInt(4, u.getActivo());       // Activo (comentado)

    // Ejecutar la actualización
    cstmt.executeUpdate();

    // Cerrar conexiones
    cstmt.close();
    conn.close();
}


   public void delete(int idUsuario) throws Exception {
    String sql = "UPDATE zarape.usuario SET activo = 0 WHERE idUsuario = ?";  // Actualiza el estatus a baja

    // Conexión a la base de datos
    ConecctionMysql connMysql = new ConecctionMysql();
    Connection conn = connMysql.open();
    PreparedStatement pstmt = null;

    try {
        // Preparar la consulta
        pstmt = conn.prepareStatement(sql);

        // Configurar el parámetro de entrada
        pstmt.setInt(1, idUsuario);  // Establecer el idUsuario que se va a actualizar

        // Ejecutar la consulta
        pstmt.executeUpdate();  // Ejecuta la actualización
    } finally {
        // Cerrar recursos en el bloque finally
        if (pstmt != null) try { pstmt.close(); } catch (SQLException ex) { ex.printStackTrace(); }
        if (conn != null) try { conn.close(); } catch (Exception ex) { ex.printStackTrace(); }
    }
}


    public List<Usuario> getAll(int filtro) throws Exception {
        String sql;
        if (filtro == 0) {
            sql = "SELECT * FROM usuario WHERE activo = 0";
        } else if (filtro == 1) {
            sql = "SELECT * FROM usuario WHERE activo = 1";
        } else {
            sql = "SELECT * FROM usuario";
        }

        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();

        List<Usuario> usuarios = new ArrayList<>();
        while (rs.next()) {
            Usuario u = new Usuario();
            u.setIdUsuario(rs.getString("idUsuario"));
            u.setNombre(rs.getString("nombre"));
            u.setContrasenia(rs.getString("contrasenia"));
            u.setActivo(rs.getInt("activo"));
            usuarios.add(u);
        }

        rs.close();
        pstmt.close();
        conn.close();

        return usuarios;
    }
}
