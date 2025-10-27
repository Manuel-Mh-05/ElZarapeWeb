package org.utl.dsm404.rest;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import org.utl.dsm404.controller.ControllerSucursal;
import org.utl.dsm404.model.Ciudad;
import org.utl.dsm404.model.Sucursal;

/**
 *
 * @author Gerardo Jasso
 */
@Path("sucursal")
public class RestSucursal {

    @Path("prueba")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response prueba() {
        String out = "{response = 'Funcionando al 100'}";
        return Response.ok().entity(out).build();
    }

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        List<Sucursal> lista = null;
        Gson gson = new Gson();
        String out = "";
        ControllerSucursal cs = null;
        try {
            System.out.println("Entro al try");
            cs = new ControllerSucursal();
            lista = cs.getAll();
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

    @Path("getAllCiudades")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllCiudades(@QueryParam("filtro") @DefaultValue("") String filtro) {
        List<Ciudad> lista = null;
        Gson gson = new Gson();
        String out = "";
        ControllerSucursal cs = null;
        try {
            cs = new ControllerSucursal();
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

    @Path("insertar")
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    public Response insertSucursal(@FormParam("datosSucursal") @DefaultValue("") String datosSucursal) {
        String out = null;
        Sucursal sucursal = null;
        ControllerSucursal controller = null;
        Gson gson = new Gson();

        try {
            // Parse JSON to Sucursal object
            sucursal = gson.fromJson(datosSucursal, Sucursal.class);

            // Create controller instance and call the insertarSucursal method
            controller = new ControllerSucursal();
            controller.insertarSucursal(sucursal);

            // Convert inserted Sucursal object to JSON
            out = gson.toJson(sucursal);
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

    // Endpoint para eliminar sucursal (eliminación lógica)
    @Path("eliminar")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response eliminarSucursal(@FormParam("idSucursal") int idSucursal) {
        String out = "";
        try {
            ControllerSucursal controller = new ControllerSucursal();
            controller.eliminarSucursal(idSucursal);
            out = "{\"message\":\"Sucursal eliminada correctamente\"}";
        } catch (Exception e) {
            e.printStackTrace();
            out = "{\"error\":\"" + e.getMessage() + "\"}";
        }
        return Response.ok().entity(out).build();
    }

    // Endpoint para modificar sucursal
    @Path("modificar")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response modificarSucursal(@FormParam("sucursal") String sucursalJson) {
        String out = "";
        Gson gson = new Gson();
        try {
            Sucursal sucursal = gson.fromJson(sucursalJson, Sucursal.class);
            ControllerSucursal controller = new ControllerSucursal();
            controller.modificarSucursal(sucursal);
            out = "{\"message\":\"Sucursal modificada correctamente\"}";
        } catch (JsonParseException jpe) {
            jpe.printStackTrace();
            out = "{\"error\":\"Error al parsear JSON\"}";
        } catch (Exception e) {
            e.printStackTrace();
            out = "{\"error\":\"" + e.getMessage() + "\"}";
        }
        return Response.ok().entity(out).build();
    }
}