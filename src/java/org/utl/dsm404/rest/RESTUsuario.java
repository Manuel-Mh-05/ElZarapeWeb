package org.utl.dsm404.rest;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.utl.dsm404.controller.ControllerUsuario;
import org.utl.dsm404.model.Usuario;

import java.util.List;

@ApplicationPath("/api")
@Path("/usuario")
public class RESTUsuario extends Application {
    private final Gson gson = new Gson();

    /**
     * Insertar un nuevo usuario.
     */
    @POST
    @Path("/insert")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response insert(String jsonUsuario) {
        try {
            Usuario usuario = gson.fromJson(jsonUsuario, Usuario.class);
            ControllerUsuario controller = new ControllerUsuario();
            int idGenerado = controller.insert(usuario);
            return Response.ok("{\"idUsuario\":" + idGenerado + "}").build();
        } catch (JsonParseException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Error en el formato JSON.\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Actualizar un usuario existente.
     */
    @POST
@Path("/update")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response update(String jsonUsuario) {
    try {
        // Convertir el JSON recibido en un objeto Usuario
        Usuario usuario = gson.fromJson(jsonUsuario, Usuario.class);

        // Validar campos obligatorios
        if (usuario.getIdUsuario() == null || usuario.getNombre() == null || usuario.getContrasenia() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Todos los campos obligatorios deben estar presentes.\"}")
                    .build();
        }

        // Llamar al controlador para actualizar
        ControllerUsuario controller = new ControllerUsuario();
        controller.update(usuario);

        // Respuesta exitosa
        return Response.ok("{\"message\":\"Usuario actualizado correctamente.\"}").build();
    } catch (JsonParseException e) {
        // Error en el formato JSON
        return Response.status(Response.Status.BAD_REQUEST)
                .entity("{\"error\":\"Error en el formato JSON.\"}")
                .build();
    } catch (Exception e) {
        // Error interno
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\":\"" + e.getMessage() + "\"}")
                .build();
    }
}


    /**
     * Eliminar un usuario por su ID.
     */
@POST // Cambiado a POST para que sea compatible
@Path("/delete")
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
@Produces(MediaType.APPLICATION_JSON)
public Response delete(@FormParam("datosUsuario") String datosUsuario) {
    try {
        // Convertir el string JSON recibido en un objeto
        Gson gson = new Gson();
        Usuario usuario = gson.fromJson(datosUsuario, Usuario.class);

        // Llamar al controlador para eliminar el usuario
        ControllerUsuario controller = new ControllerUsuario();
        controller.delete(Integer.parseInt(usuario.getIdUsuario()));

        return Response.ok("{\"message\":\"Usuario eliminado correctamente.\"}").build();
    } catch (Exception e) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\":\"" + e.getMessage() + "\"}")
                .build();
    }
}



    /**
     * Obtener la lista de usuarios con filtro de estado.
     */
    @GET
    @Path("/getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(@DefaultValue("2") @QueryParam("filtro") int filtro) {
        try {
            ControllerUsuario controller = new ControllerUsuario();
            List<Usuario> usuarios = controller.getAll(filtro);
            return Response.ok(gson.toJson(usuarios)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}
