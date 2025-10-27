/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm404.rest;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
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
import org.utl.dsm404.controller.ControllerBebida;
import org.utl.dsm404.model.Producto;

/**
 *
 * @author marti
 */

@Path("bebida")
public class RestBebida {

    @Path("prueba")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response prueba() {
        String out = "{response = 'Funcionando al 100'}";
        return Response.ok().entity(out).build();
    }

    @Path("insertar")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response save(@FormParam("datosProducto") @DefaultValue("") String datosProducto) {
        String out = null;
        Producto producto = null;
        ControllerBebida cb = null;
        Gson gson = new Gson();
        try {
            System.out.println(datosProducto);
            // Convertimos los datos JSON de la bebida en un objeto java
            producto = gson.fromJson(datosProducto, Producto.class);
            //Creamos una instancia del controlador de bebidas
            cb = new ControllerBebida();
            
                cb.insert(producto);
                out=gson.toJson(producto);
        } catch (JsonParseException jpe) {
            out="""
                {"error":"Formato de datos no valido."}
                """;
            jpe.printStackTrace();
        } catch(Exception e){
            out="""
                {"error":"Error interno del servidor. Intente mas tarde."}
                """;
            e.printStackTrace();
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }
    
    @Path("update")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@FormParam("datosProducto") @DefaultValue("") String datosProducto){
        String out =null;
        Producto producto = null;
        ControllerBebida cb = null;
        Gson gson = new Gson();
        try{
            System.out.println(datosProducto);
            producto = gson.fromJson(datosProducto, Producto.class);
            cb = new ControllerBebida();
            
            cb.update(producto);
            out=gson.toJson(producto);
        }catch(JsonParseException jpe){
            out="""
                {"error":"Formato de datos no valido."}
                """;
            jpe.printStackTrace();
        }catch(Exception e){
            out="""
                {"error":"Error interno del servidor. Intente mas tarde"}
                """;
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }
    
    @Path("delete")
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@FormParam("datosProducto") @DefaultValue("") String datosProducto){
        String out =null;
        Producto producto = null;
        ControllerBebida cb = null;
        Gson gson = new Gson();
        try{
            System.out.println(datosProducto);
            producto = gson.fromJson(datosProducto, Producto.class);
            cb = new ControllerBebida();
            
            cb.delete(producto);
            out=gson.toJson(producto);
        }catch(JsonParseException jpe){
            out="""
                {"error":"Formato de datos no valido."}
                """;
            jpe.printStackTrace();
        }catch(Exception e){
            out="""
                {"error":"Error interno del servidor. Intente mas tarde"}
                """;
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }

    @Path("getAll")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(@QueryParam("filtro") @DefaultValue("0") int filtro) {
        List<Producto> lista = null;
        Gson gson = new Gson();
        String out = "";
        ControllerBebida cb = null;
        try {
            cb = new ControllerBebida();
            lista = cb.getAll(filtro);
            out = gson.toJson(lista);
        } catch (Exception e) {
            e.printStackTrace();
            out = """
            {"result":"Error de servidor"}
            """;
        }
        return Response.status(Response.Status.OK).entity(out).build();
    }
}

