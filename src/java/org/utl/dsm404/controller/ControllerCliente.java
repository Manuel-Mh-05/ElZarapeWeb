package org.utl.dsm404.controller;

import java.util.List;
import org.utl.dsm404.model.*;
import java.sql.*;
import java.util.ArrayList;
import org.utl.dsm404.controller.ConecctionMysql;

/**
 *
 * @author alexl
 */
public class ControllerCliente {

    public List<Cliente> getAllClientes() throws SQLException {
        String query = "SELECT * FROM r_clientes";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(query);
        ResultSet rs = pstm.executeQuery();
        List<Cliente> clientes = new ArrayList<>();
        while (rs.next()) {
            clientes.add(fillCliente(rs));
        }
        rs.close();
        conn.close();
        return clientes;
    }

    private Cliente fillCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        Persona persona = new Persona();
        Usuario usuario = new Usuario();

        // Populate Persona object
        persona.setIdPersona(rs.getInt("idPersona"));
        persona.setNombre(rs.getString("nombre"));
        persona.setApellidos(rs.getString("apellidos"));
        persona.setTelefono(rs.getString("telefono"));
        persona.setIdCiudad(rs.getInt("idCiudad"));

        // Populate Usuario object
        usuario.setIdUsuario(rs.getString("idUsuario"));
        usuario.setNombre(rs.getString("nombre_usuario"));
        usuario.setContrasenia(rs.getString("contrasenia"));
        usuario.setActivo(1); // Assumes active records in `r_clientes` view are always active

        // Populate Cliente object
        cliente.setIdCliente(rs.getInt("idCliente"));
        cliente.setPersona(persona);
        cliente.setUser(usuario);
        cliente.setActivo((byte) 1); // Assumes active records in `r_clientes` view are always active

        return cliente;
    }

    public int insertCliente(Cliente cliente) throws SQLException {
        String query = "{CALL insertar_clientes(?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        CallableStatement cstm = conn.prepareCall(query);

        // Setting Persona parameters
        cstm.setString(1, cliente.getPersona().getNombre());
        cstm.setString(2, cliente.getPersona().getApellidos());
        cstm.setString(3, cliente.getPersona().getTelefono());
        cstm.setInt(4, cliente.getPersona().getIdCiudad());

        // Setting Usuario parameters
        cstm.setString(5, cliente.getUser().getNombre());
        cstm.setString(6, cliente.getUser().getContrasenia());

        // Output parameters for generated IDs
        cstm.registerOutParameter(7, java.sql.Types.INTEGER); // v_idPer
        cstm.registerOutParameter(8, java.sql.Types.INTEGER); // v_idUs
        cstm.registerOutParameter(9, java.sql.Types.INTEGER); // v_idCl

        // Execute the procedure
        cstm.executeUpdate();

        // Retrieve the generated IDs
        int idPersona = cstm.getInt(7);
        int idUsuario = cstm.getInt(8);
        int idCliente = cstm.getInt(9);

        // Close connections
        cstm.close();
        conn.close();

        // Update the Cliente object with generated IDs
        cliente.getPersona().setIdPersona(idPersona);
        cliente.getUser().setIdUsuario(String.valueOf(idUsuario));
        cliente.setIdCliente(idCliente);

        return idCliente;
    }

    public void deleteCliente(Cliente cliente) throws SQLException {
        String query = "{CALL delete_clientes(?, ?, ?)}";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        CallableStatement cstm = conn.prepareCall(query);

        // Setting IDs for deletion
        cstm.setInt(1, cliente.getIdCliente()); // ID of the Cliente
        cstm.setInt(2, Integer.parseInt(cliente.getUser().getIdUsuario())); // ID of the Usuario

        // Output parameter for confirmation
        cstm.registerOutParameter(3, java.sql.Types.INTEGER); // id (confirmation ID)

        // Execute the procedure
        cstm.executeUpdate();

        // Retrieve confirmation ID
        int confirmationId = cstm.getInt(3);

        // Close connections
        cstm.close();
        conn.close();

        if (confirmationId != cliente.getIdCliente()) {
            throw new SQLException("Delete failed. Confirmation ID does not match.");
        }
    }

    public void updateCliente(Cliente cliente) throws SQLException {
        String query = "{CALL update_clientes(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        CallableStatement cstm = conn.prepareCall(query);

        // Setting Persona parameters
        cstm.setString(1, cliente.getPersona().getNombre());
        cstm.setString(2, cliente.getPersona().getApellidos());
        cstm.setString(3, cliente.getPersona().getTelefono());
        cstm.setInt(4, cliente.getPersona().getIdCiudad());

        // Setting Usuario parameters
        cstm.setString(5, cliente.getUser().getNombre());
        cstm.setString(6, cliente.getUser().getContrasenia());

        // Setting IDs
        cstm.setInt(7, cliente.getIdCliente());
        cstm.setInt(8, cliente.getPersona().getIdPersona());
        cstm.setInt(9, Integer.parseInt(cliente.getUser().getIdUsuario()));

        // Output parameter for confirmation
        cstm.registerOutParameter(10, java.sql.Types.INTEGER); // id (confirmation ID)

        // Execute the procedure
        cstm.executeUpdate();

        // Retrieve confirmation ID
        int confirmationId = cstm.getInt(10);

        // Close connections
        cstm.close();
        conn.close();

        if (confirmationId != cliente.getPersona().getIdPersona()) {
            throw new SQLException("Update failed. Confirmation ID does not match.");
        }
    }
    public List<Ciudad> getAllCiudad(String filtro) throws SQLException {
        String query = "SELECT * FROM ciudad WHERE nombre LIKE '" + filtro + "%' ORDER BY nombre;";
        ConecctionMysql connMysql = new ConecctionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(query);
        ResultSet rs = pstm.executeQuery();
        List<Ciudad> ciudades = new ArrayList<>();
        while (rs.next()) {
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

}
