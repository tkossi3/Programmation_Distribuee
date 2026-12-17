/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.exception.DonneeInvalideException;
import tg.enp.dad.boutique.client.exception.ErreurServeurException;
import tg.enp.dad.boutique.client.exception.RessourceIntrouvableException;
import tg.enp.dad.boutique.client.exception.ServeurInjoignableException;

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
    
    public void ajouter(ProduitAchete pa) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                    .path("/produit-achete")
                    .request()
                    .post(Entity.entity(pa, MediaType.APPLICATION_JSON))) {
            verifierReponse(response);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public void modifier(ProduitAchete pa) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit-achete")
                .request()
                .put(Entity.entity(pa, MediaType.APPLICATION_JSON))) {
            verifierReponse(response);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public ProduitAchete trouver(Integer id) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit-achete/{id}")
                .resolveTemplate("id", id)
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            verifierReponse(response);
            return response.readEntity(ProduitAchete.class);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public void supprimer(Integer id) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit-achete/{id}")
                .resolveTemplate("id", id)
                .request()
                .delete()) {
            verifierReponse(response);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public List<ProduitAchete> lister() throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit-achete")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            verifierReponse(response);
            return response.readEntity(new GenericType<List<ProduitAchete>>() {});
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public long compter() throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit-achete/compter")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            verifierReponse(response);
            return response.readEntity(long.class);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    private void verifierReponse(Response response) throws BoutiqueClientException {
        int status = response.getStatus();
        if (status >= 200 && status < 300) {
            return;
        }

        String detail = response.hasEntity() ? response.readEntity(String.class).trim() : "";

        switch (status) {
            case 400, 409 -> throw new DonneeInvalideException(
                    detail.isEmpty() ? "Les données envoyées sont invalides." : detail);
            
            case 404 -> throw new RessourceIntrouvableException(
                    detail.isEmpty() ? "Le produit-achete demandé n'existe pas." : detail);
            
            default -> throw new ErreurServeurException(status, detail);
        }
    }
    
}
