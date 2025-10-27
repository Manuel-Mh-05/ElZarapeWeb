package org.utl.dsm404.controller;



import org.utl.dsm404.model.Empleado;
import org.utl.dsm404.model.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Types;
import org.utl.dsm404.model.Persona;

public class ControllerEmpleado {

 public int insert(Empleado empleado) throws Exception {
    String sql = "{call insertarEmpleado(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}"; // Asegúrate de que la consulta coincida con tu procedimiento almacenado

    ConecctionMysql connMysql = new ConecctionMysql();
    Connection conn = connMysql.open();
    CallableStatement cstmt = conn.prepareCall(sql);

    // Establece los parámetros
    cstmt.setString(1, empleado.getPersona().getNombre());
    cstmt.setString(2, empleado.getPersona().getApellidos());
    cstmt.setString(3, empleado.getPersona().getTelefono());
    cstmt.setInt(4, empleado.getIdSucursal());
    cstmt.setString(5, empleado.getUsuario().getNombre());
    cstmt.setString(6, empleado.getUsuario().getContrasenia());
    cstmt.setInt(7, empleado.getActivo());

    // Registra los parámetros de salida
    cstmt.registerOutParameter(8, Types.INTEGER);  // @idPersona
    cstmt.registerOutParameter(9, Types.INTEGER);  // @idUsuario
    cstmt.registerOutParameter(10, Types.INTEGER); // @idEmpleado

    // Ejecuta el procedimiento
    cstmt.executeUpdate();

    // Obtiene los valores de salida (ID generados)
    int idPersona = cstmt.getInt(8);
    int idUsuario = cstmt.getInt(9);
    int idEmpleado = cstmt.getInt(10);

    // Cierra la conexión y los recursos
    cstmt.close();
    conn.close();

    return idEmpleado; // Devuelve el ID del nuevo empleado
}


public void update(Empleado e) throws Exception {
    String sql = "{call actualizarEmpleado(?, ?, ?, ?, ?, ?, ?, ?, ?)}"; // Procedimiento almacenado

    // Establecer conexión con la base de datos
    ConecctionMysql connMysql = new ConecctionMysql();
    Connection conn = connMysql.open();

    CallableStatement cstmt = conn.prepareCall(sql);

    // Asignar los valores de los parámetros
    cstmt.setInt(1, e.getIdEmpleado());                     // ID del empleado
    cstmt.setString(2, e.getPersona().getNombre());  // Nombre del empleado
    cstmt.setString(3, e.getPersona().getApellidos());      // Apellidos del empleado
    cstmt.setString(4, e.getPersona().getTelefono());       // Teléfono del empleado
    cstmt.setInt(5, e.getPersona().getIdCiudad());          // Ciudad del empleado
    cstmt.setInt(6, e.getIdSucursal());                     // Sucursal del empleado
    cstmt.setString(7, e.getUsuario().getNombre());         // Nombre de usuario
    cstmt.setString(8, e.getUsuario().getContrasenia());    // Contraseña del usuario
    cstmt.setInt(9, e.getActivo());                         // Activo/Inactivo

    // Ejecutar la actualización
    cstmt.executeUpdate();

    // Cerrar conexiones
    cstmt.close();
    conn.close();
}




public void delete(int idEmpleado) throws Exception {
    String sql = "UPDATE zarape.empleado SET activo = 0 WHERE idEmpleado = ?";  // Actualiza el estatus a baja

    // Conexión a la base de datos
    ConecctionMysql connMysql = new ConecctionMysql();
    Connection conn = connMysql.open();
    PreparedStatement pstmt = null;

    try {
        // Preparar la consulta
        pstmt = conn.prepareStatement(sql);

        // Configurar el parámetro de entrada
        pstmt.setInt(1, idEmpleado);  // Establecer el idUsuario que se va a actualizar

        // Ejecutar la consulta
        pstmt.executeUpdate();  // Ejecuta la actualización
    } finally {
        // Cerrar recursos en el bloque finally
        if (pstmt != null) try { pstmt.close(); } catch (java.sql.SQLException ex) { ex.printStackTrace(); }
        if (conn != null) try { conn.close(); } catch (Exception ex) { ex.printStackTrace(); }
    }
}
public List<Empleado> getAll(int filtro) throws Exception {
    // Definir la consulta SQL según el filtro
    String sql;
    if (filtro == 0) {
        sql = "SELECT * FROM zarape.vista_persona_usuario_empleado WHERE activo = 0";
    } else if (filtro == 1) {
        sql = "SELECT * FROM zarape.vista_persona_usuario_empleado WHERE activo = 1";
    } else if (filtro == 2) {
        sql = "SELECT * FROM zarape.vista_persona_usuario_empleado";
    } else {
        throw new IllegalArgumentException("Parámetro de estatus no válido.");
    }

    // Crear la conexión a la base de datos y los recursos necesarios
   //Con este objeto conectamos a la BD
        ConecctionMysql connMysql = new ConecctionMysql();
        //Abrimos la conexión con la BD
        
    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;

    // Lista para almacenar los empleados
    List<Empleado> empleados = new ArrayList<>();

    // Abrir la conexión y preparar la consulta
    conn = connMysql.open();
    pstmt = conn.prepareStatement(sql);
    rs = pstmt.executeQuery();
    // Iterar sobre los resultados
    while (rs.next()) {
        // Crear un nuevo objeto Empleado
       // Crear un nuevo objeto Empleado
Empleado e = new Empleado();

// Configurar datos de Persona
Persona p = new Persona();
p.setNombre(rs.getString("nombrePersona")); // Nombre de la persona
p.setApellidos(rs.getString("apellidos"));        // Apellidos de la persona
p.setTelefono(rs.getString("telefono"));          // Teléfono de la persona
p.setIdCiudad(rs.getInt("idCiudad"));             // ID de la ciudad
e.setPersona(p);

// Configurar datos de Usuario
Usuario u = new Usuario();
u.setNombre(rs.getString("nombreUsuario"));       // Nombre del usuario
u.setContrasenia(rs.getString("contrasenia"));    // Contraseña del usuario
e.setUsuario(u);

// Configurar datos de Empleado
e.setIdEmpleado(rs.getInt("idEmpleado"));         // ID del empleado
e.setIdSucursal(rs.getInt("idSucursal"));         // ID de la sucursal
e.setActivo(rs.getInt("empleadoActivo"));         // Estatus del empleado

// Agregar el empleado a la lista
empleados.add(e);
    }
    // Cerrar recursos en el bloque finally
//    if (rs != null) try { rs.close(); } catch (SQLException ex) { ex.printStackTrace(); }
//    if (pstmt != null) try { pstmt.close(); } catch (SQLException ex) { ex.printStackTrace(); }
    if (conn != null) try { conn.close(); } catch (Exception ex) { ex.printStackTrace(); }

    return empleados;
}


//
//    public void update(Empleado e) throws Exception {
//        String sql = "{call actualizarEmpleado(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
//        ConexionMySQL connMySQL = new ConexionMySQL();
//        Connection conn = connMySQL.open();
//        CallableStatement cstmt = conn.prepareCall(sql);
//
//        cstmt.setString(1, e.getNombre());
//        cstmt.setString(2, e.getApellidoPaterno());
//        cstmt.setString(3, e.getApellidoMaterno());
//        cstmt.setString(4, e.getGenero());
//        cstmt.setString(5, e.getFechaNacimiento());
//        cstmt.setString(6, e.getCalle());
//        cstmt.setString(7, e.getNumero());
//        cstmt.setString(8, e.getColonia());
//        cstmt.setString(9, e.getCp());
//        cstmt.setString(10, e.getCiudad());
//        cstmt.setString(11, e.getEstado());
//        cstmt.setString(12, e.getTelCasa());
//        cstmt.setString(13, e.getTelMovil());
//        cstmt.setString(14, e.getEmail());
//        cstmt.setString(15, e.getUsuario().getNombre());
//        cstmt.setString(16, e.getUsuario().getContrasenia());
//        cstmt.setString(17, e.getUsuario().getRol());
//        cstmt.setInt(18, e.getIdPersona());
//        cstmt.setInt(19, e.getUsuario().getIdUsuario());
//        cstmt.setInt(20, e.getIdEmpleado());
//        cstmt.executeUpdate();
//        cstmt.close();
//        connMySQL.close();
//    }

//    public void delete(Empleado e) throws Exception {
//        String sql = "{call eliminarEmpleado(?)}";
//        ConexionMySQL connMySQL = new ConexionMySQL();
//        Connection conn = connMySQL.open();
//        CallableStatement cstmt = conn.prepareCall(sql);
//        cstmt.setInt(1, e.getIdEmpleado());
//        cstmt.executeUpdate();
//        cstmt.close();
//        connMySQL.close();
//    }
//
//    public List<Empleado> getAll(int filtro) throws Exception {
//        String sql;
//        if (filtro == 0) {
//            sql = "SELECT * FROM optik.v_empleados WHERE estatus = 0";
//        } else if (filtro == 1) {
//            sql = "SELECT * FROM optik.v_empleados WHERE estatus = 1";
//        } else if (filtro == 2) {
//            sql = "SELECT * FROM optik.v_empleados";
//        } else {
//            throw new IllegalArgumentException("Parámetro de estatus no válido.");
//        }
//        ConexionMySQL connMySQL = new ConexionMySQL();
//        Connection conn = connMySQL.open();
//        PreparedStatement pstmt = conn.prepareStatement(sql);
//        ResultSet rs = pstmt.executeQuery();
//        List<Empleado> empleados = new ArrayList<>();
//        while (rs.next()) {
//            Empleado e = new Empleado();
//            Usuario u = new Usuario();
//            e.setIdEmpleado(rs.getInt("idEmpleado"));
//            e.setNumeroUnico(rs.getString("numeroUnico"));
//            e.setNombre(rs.getString("nombre"));
//            e.setApellidoPaterno(rs.getString("apellidoPaterno"));
//            e.setApellidoMaterno(rs.getString("apellidoMaterno"));
//            e.setGenero(rs.getString("genero"));
//            e.setFechaNacimiento(rs.getString("fechaNacimiento"));
//            e.setCalle(rs.getString("calle"));
//            e.setNumero(rs.getString("numero"));
//            e.setColonia(rs.getString("colonia"));
//            e.setCp(rs.getString("cp"));
//            e.setCiudad(rs.getString("ciudad"));
//            e.setEstado(rs.getString("estado"));
//            e.setTelCasa(rs.getString("telCasa"));
//            e.setTelMovil(rs.getString("telMovil"));
//            e.setEmail(rs.getString("email"));
//            e.setEstatus(rs.getInt("estatus"));
//            u.setIdUsuario(rs.getInt("idUsuario"));
//            u.setNombre(rs.getString("usuario"));
//            u.setContrasenia(rs.getString("contrasenia"));
//            u.setRol(rs.getString("rol"));
//            e.setUsuario(u);
//            empleados.add(e);
//        }
//        rs.close();
//        pstmt.close();
//        connMySQL.close();
//        return empleados;
//    }

    private static class SQLException {

        public SQLException() {
        }
    }
}
