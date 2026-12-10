/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import tg.enp.dad.boutique.ProduitAchete;

/**
 *
 * @author tkossi
 */
public class ProduitAcheteClient {
    
    private final static String URL = "http://localhost:8080/boutique-ws/rs";
    private static ProduitAcheteClient instance;
    private final Client client;
    
    private ProduitAcheteClient() {
        this.client = ClientBuilder.newClient();
    }
    
    public static synchronized ProduitAcheteClient getInstance() {
        if (instance == null) {
            instance = new ProduitAcheteClient();
        }
        return instance;
    }
    
    public void ajouter(ProduitAchete pa) {
        Response response = client.target(URL)
                .path("/produit")
                .request()
                .post(Entity.entity(pa, MediaType.APPLICATION_JSON));
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public void modifier(ProduitAchete pa) {
        Response response = client.target(URL)
                .path("/produit")
                .request()
                .put(Entity.entity(pa, MediaType.APPLICATION_JSON));
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public ProduitAchete trouver(long idp, long ida) {
        Response response = client.target(URL)
                .path("/produit/{idp}/{ida}")
                .resolveTemplate("idp", idp)
                .resolveTemplate("ida", ida)
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(ProduitAchete.class);
        }
        return null;
    }
    
    public void supprimer(long idp, long ida) {
        Response response = client.target(URL)
                .path("/produit/{idp}/{ida}")
                .resolveTemplate("idp", idp)
                .resolveTemplate("ida", ida)
                .request()
                .delete();
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
        }
    }
    
    public List<ProduitAchete> lister() {
        Response response = client.target(URL)
                .path("/produit")
                .request(MediaType.APPLICATION_JSON)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(new GenericType<List<ProduitAchete>>() {});
        }
        System.out.println("Error : " + response.getStatus());
        return Collections.EMPTY_LIST;
    }
    
    public long compter() {
        Response response = client.target(URL)
                .path("/produit/compter")
                .request(MediaType.TEXT_PLAIN)
                .get();
        if (response.getStatus() == Response.Status.OK.getStatusCode()) {
            return response.readEntity(long.class);
        }
        System.out.println("Error : " + response.getStatus());
        return 0L;
    }
    
}
