/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.ws.resources;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import tg.enp.dad.boutique.Client;
import tg.enp.dad.boutique.service.ClientService;

/**
 *
 * @author tkossi
 */
@Path("/client")
public class ClientRessource {
    
    private ClientService service = ClientService.getInstance();
    
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(Client c) {
        this.service.ajouter(c);
        return Response.ok()
                .build();
    }
    
    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response modifier(Client c) {
        this.service.modifier(c);
        return Response.ok()
                .build();
    }
    
    @DELETE
    @Path("/{id}")
    public void supprimer(@PathParam("id") Integer id) {
        this.service.supprimer(id);
    }
    
    @GET
    @Path("/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response trouver(@PathParam("id") Integer id) {
        Client p = this.service.trouver(id);
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .build();
        }
        return Response.ok()
                .entity(p)
                .build();
    }
    
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Client> lister() {
        return this.service.lister();
    }
    
    @GET
    @Path("/compter")
    public int compter() {
        return this.service.compter();
    }
    
}
