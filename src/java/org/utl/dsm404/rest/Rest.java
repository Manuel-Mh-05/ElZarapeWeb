package org.utl.dsm404.rest;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.utl.dsm404.controller.*;
import org.utl.dsm404.model.*;

@Path("cliente")
public class Rest extends Application {

    @Path("getAll")
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    public Response getAllClientes() {
        String out = null;
        List<Cliente> clientes = null;
        ControllerCliente controller = new ControllerCliente();
        try {
            // Call the SQL method getAllClientes
            clientes = controller.getAllClientes();
            // Convert list to JSON
            out = new Gson().toJson(clientes);
        } catch (Exception e) {
            out = """
                {"error":"Error interno del servidor. Intente más tarde. %s"}
                """;
            out = String.format(out, e);
            e.printStackTrace();
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }

    @Path("insert")
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    public Response insertCliente(@FormParam("datosCliente") @DefaultValue("") String datosCliente) {
        String out = null;
        Cliente cliente = null;
        ControllerCliente controller = null;
        Gson gson = new Gson();
        try {
            System.out.println(datosCliente);
            // Parse JSON to Cliente object
            cliente = gson.fromJson(datosCliente, Cliente.class);
            System.out.println(cliente.toString());
            // Create controller instance and call the insertCliente method
            controller = new ControllerCliente();
            int idCliente = controller.insertCliente(cliente);
            // Convert updated Cliente object to JSON
            out = gson.toJson(cliente);
        } catch (JsonParseException jpe) {
            out = """
                {"error":"Formato de datos no válido."}
                """;
            jpe.printStackTrace();
        } catch (Exception e) {
            out = """
                {"error":"Error interno del servidor. Intente más tarde. %s"}
                """;
            out = String.format(out, e);
            e.printStackTrace();
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }

    @Path("delete")
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    public Response deleteCliente(@FormParam("datosCliente") @DefaultValue("") String datosCliente) {
        String out = null;
        Cliente cliente = null;
        ControllerCliente controller = null;
        Gson gson = new Gson();
        try {
            // Parse JSON to Cliente object
            cliente = gson.fromJson(datosCliente, Cliente.class);
            // Create controller instance and call the deleteCliente method
            controller = new ControllerCliente();
            controller.deleteCliente(cliente);
            out = """
                {"success":"Cliente eliminado correctamente."}
                """;
        } catch (JsonParseException jpe) {
            out = """
                {"error":"Formato de datos no válido."}
                """;
            jpe.printStackTrace();
        } catch (Exception e) {
            out = """
                {"error":"Error interno del servidor. Intente más tarde. %s"}
                """;
            out = String.format(out, e);
            e.printStackTrace();
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }

    @Path("update")
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    public Response updateCliente(@FormParam("datosCliente") @DefaultValue("") String datosCliente) {
        String out = null;
        Cliente cliente = null;
        ControllerCliente controller = null;
        Gson gson = new Gson();
        try {
            // Parse the JSON data into a Cliente object
            cliente = gson.fromJson(datosCliente, Cliente.class);

            // Create a controller instance and call the updateCliente method
            controller = new ControllerCliente();
            controller.updateCliente(cliente);

            // Convert updated Cliente object back to JSON
            out = gson.toJson(cliente);
        } catch (JsonParseException jpe) {
            out = """
              {"error":"Formato de datos no válido."}
              """;
            jpe.printStackTrace();
        } catch (Exception e) {
            out = """
              {"error":"Error interno del servidor. Intente más tarde. %s"}
              """;
            out = String.format(out, e);
            e.printStackTrace();
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }
    
    @Path("getAllCiudades")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllCiudades(@QueryParam("filtro") @DefaultValue("") String filtro) {
        List<Ciudad> lista = null;
        Gson gson = new Gson();
        String out = "";
        ControllerCliente cs = null;
        try {
            cs = new ControllerCliente();
            lista = cs.getAllCiudad(filtro);
            out = gson.toJson(lista);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            out = """
                  {"result":"Error de servidor"}
                  """;
        }
        return Response.ok(out).build();
    }

}
