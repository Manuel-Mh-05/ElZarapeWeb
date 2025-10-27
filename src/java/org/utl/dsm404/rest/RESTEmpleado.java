package org.utl.dsm404.rest;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.utl.dsm404.controller.ControllerEmpleado;
import org.utl.dsm404.model.Empleado;
import org.utl.dsm404.model.Persona;


import java.util.List;
import org.utl.dsm404.model.Usuario;

@ApplicationPath("/api")
@Path("/empleado")
public class RESTEmpleado extends Application {
    private final Gson gson = new Gson();

    /**
     * Insertar un nuevo empleado.
     */
@POST
@Path("/insert")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response insertEmpleado(String jsonEmpleado) {
    try {
        // Convierte el JSON a un objeto de tipo Empleado
        Empleado empleado = gson.fromJson(jsonEmpleado, Empleado.class);

        // Crea una instancia del controlador y llama al método insert
        ControllerEmpleado controller = new ControllerEmpleado();
        int idEmpleado = controller.insert(empleado);

        // Devuelve la respuesta con el ID generado
        return Response.ok("{\"idEmpleado\":" + idEmpleado + "}").build();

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
     * Actualizar un empleado existente.
     */
  @POST
@Path("/update")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response updateEmpleado(String jsonEmpleado) {
    try {
        // Convertir el JSON recibido en un objeto Empleado
        Empleado empleado = gson.fromJson(jsonEmpleado, Empleado.class);

        // Validar campos obligatorios
        if (empleado.getIdEmpleado() == 0 || empleado.getPersona().getNombre() == null 
            || empleado.getPersona().getApellidos() == null || empleado.getUsuario().getNombre() == null 
            || empleado.getUsuario().getContrasenia() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Todos los campos obligatorios deben estar presentes.\"}")
                    .build();
        }

        // Llamar al controlador para actualizar
        ControllerEmpleado controller = new ControllerEmpleado();
        controller.update(empleado);

        // Respuesta exitosa
        return Response.ok("{\"message\":\"Empleado actualizado correctamente.\"}").build();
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
     * Eliminar un empleado por su ID.
     */
   @POST // Cambiado a POST para que sea compatible
@Path("/delete")
@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
@Produces(MediaType.APPLICATION_JSON)
public Response delete(@FormParam("datosEmpleado") String datosEmpleado) {
    try {
        // Convertir el string JSON recibido en un objeto
        Gson gson = new Gson();
        Empleado empleado = gson.fromJson(datosEmpleado, Empleado.class);

        // Llamar al controlador para eliminar el usuario
        ControllerEmpleado controller = new ControllerEmpleado();
        controller.delete(empleado.getIdEmpleado());

        return Response.ok("{\"message\":\"Empleado eliminado correctamente.\"}").build();
    } catch (Exception e) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\":\"" + e.getMessage() + "\"}")
                .build();
    }
}

    /**
     * Obtener la lista de empleados con filtro de estatus.
     */
    @GET
    @Path("/getAll")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll(@DefaultValue("2") @QueryParam("filtro") int filtro) {
        try {
            ControllerEmpleado controller = new ControllerEmpleado();
            List<Empleado> empleados = controller.getAll(filtro);
            return Response.ok(gson.toJson(empleados)).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"" + e.getMessage() + "\"}")
                    .build();
        }
    }
}
