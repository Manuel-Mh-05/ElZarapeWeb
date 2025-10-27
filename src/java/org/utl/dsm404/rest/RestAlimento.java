/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm404.rest;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.sql.SQLException;
import java.util.List;
import org.utl.dsm404.controller.ControllerAlimento;
import org.utl.dsm404.model.Producto;

@Path("alimento")
public class RestAlimento {

    @Path("holamundo")
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    public Response holaMundo() {
        String out = """
                   {"result":"Hola Mundo"}
                   """;
        return Response.status(Response.Status.OK).entity(out).build();
    }

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        List<Producto> lista = null;
        Gson gson = new Gson();
        String out = "";
        ControllerAlimento ca = null;
        try {
            ca = new ControllerAlimento();
            lista = ca.getAll(2); // Use filtro 2 to get all products
            out = gson.toJson(lista);
        } catch (Exception e) {
            e.printStackTrace();
            out = """
                {"result":"Error en el Servidor"}
              """;
        }
        return Response.ok(out).build();
    }

    @Path("save")
    @Produces(MediaType.APPLICATION_JSON)
    @POST
    public Response save(@FormParam("datosAlimento") @DefaultValue("") String datosAlimento) throws SQLException {
        String out = null;
        Producto alimento = null;
        ControllerAlimento ca = null;
        Gson gson = new Gson();
        
        try {
            // Convertir datos de JSON a objeto Producto
            alimento = gson.fromJson(datosAlimento, Producto.class);
            
            System.out.println(alimento.getIdProducto());
            ca = new ControllerAlimento();

            if (alimento.getIdProducto() < 1) {
                ca.insert(alimento);
            } else if (alimento.getActivo() == 0) {
                ca.delete(alimento);
            } else {
                ca.update(alimento);
            }

            out = gson.toJson(alimento);
        } catch (JsonSyntaxException jpe) {
            out = """
                  {"error": "Formato de datos no válido."}
                  """;
        } catch (Exception e) {
            out = String.format("""
                  {"error": "Error interno del servidor. Intente más tarde. %s"}
                  """, e.getMessage());
            e.printStackTrace();
        }
        
        return Response.status(Response.Status.OK).entity(out).build();
    }
}
