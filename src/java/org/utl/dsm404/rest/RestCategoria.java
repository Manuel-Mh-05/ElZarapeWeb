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
import org.utl.dsm404.controller.ControllerCategoria;
import org.glassfish.grizzly.http.util.MimeType;
import org.utl.dsm404.model.Categoria;

@Path("categoria")
public class RestCategoria {

    @Path("categoriahola")
    @Produces(MediaType.APPLICATION_JSON)
    @GET

    public Response categoria() {
        String out = """
                   {"result":"Hola Mundo"}
                   """;
        return Response.status(Response.Status.OK).entity(out).build();
    }

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        List<Categoria> lista = null;
        Gson gson = new Gson();
        String out = "";
        ControllerCategoria cs = null;
        try {
            cs = new ControllerCategoria();
            lista = cs.getAll();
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
public Response save(@FormParam("datosCategoria") @DefaultValue("") String datosCategoria) throws SQLException {
    String out = null;
    Categoria categoria = null;
    ControllerCategoria ca = null;
    Gson gson = new Gson();
    
    try {
        // Convertir datos de JSON a objeto Categoria
        categoria = gson.fromJson(datosCategoria, Categoria.class);
        
        System.out.println(categoria.getIdCategoria());
        ca = new ControllerCategoria();

        if (categoria.getIdCategoria() < 1) {
            ca.insert(categoria);
        } else if (categoria.getActivo() == 0) {
            ca.delete(categoria);
        } else {
            ca.update(categoria);
        }

        out = gson.toJson(categoria);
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