package uce.edu.examen.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.examen.application.VehiculoService;
import uce.edu.examen.application.Representation.VehiculoRepresentation;

@Path("/vehiculos")
public class VehiculoResource {
    @Inject
    VehiculoService vehiculoService;

    @GET
    @Path("")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response MostrarTodos() {
        List<VehiculoRepresentation> Todos = this.vehiculoService.todos();
        return Response.ok(Todos).build();
    }

    @POST
    @Path("")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response guardar(VehiculoRepresentation vehi) {
        this.vehiculoService.crearVehiculo(vehi);
        return Response.status(Response.Status.CREATED).entity(vehi).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed("admin")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarPorId(@PathParam("id") Integer id) {
        VehiculoRepresentation vehiculo = this.vehiculoService.buscarPorId(id);
        return Response.ok(vehiculo).build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response borrar(@PathParam("id") Integer id){
        this.vehiculoService.eliminar(id);
        return Response.noContent().build();
    }


}
