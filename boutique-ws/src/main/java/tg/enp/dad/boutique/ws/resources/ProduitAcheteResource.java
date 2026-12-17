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
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.service.ProduitAcheteService;

/**
 *
 * @author tkossi
 */
@Path("/produit-achete")
public class ProduitAcheteResource {
    
    private ProduitAcheteService service = ProduitAcheteService.getInstance();
    
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(ProduitAchete pa) {
        this.service.ajouter(pa);
        return Response.ok()
                .build();
    }
    
    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response modifier(ProduitAchete pa) {
        this.service.modifier(pa);
        return Response.ok()
                .build();
    }
    
    @DELETE
    @Path("/{id}/{id}")
    public void supprimer(@PathParam("id") Integer idP, @PathParam("id") Integer idA) {
        this.service.supprimer(idP, idA);
    }
    
    @GET
    @Path("/{id}/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response trouver(@PathParam("id") Integer idP, @PathParam("id") Integer idA) {
        ProduitAchete pa = this.service.trouver(idP, idP);
        if (pa == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .build();
        }
        return Response.ok()
                .entity(pa)
                .build();
    }
    
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<ProduitAchete> lister() {
        return this.service.lister();
    }
    
    @GET
    @Path("/compter")
    public int compter() {
        return this.service.compter();
    }
    
}
