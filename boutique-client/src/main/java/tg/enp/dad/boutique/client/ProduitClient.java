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
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.exception.DonneeInvalideException;
import tg.enp.dad.boutique.client.exception.ErreurServeurException;
import tg.enp.dad.boutique.client.exception.RessourceIntrouvableException;
import tg.enp.dad.boutique.client.exception.ServeurInjoignableException;

/**
 *
 * @author tkossi
 */
public class ProduitClient {
    
    private final static String URL = "http://localhost:8080/boutique-ws/rs";
    private static ProduitClient instance;
    private final Client client;
    
    private ProduitClient() {
        this.client = ClientBuilder.newClient();
    }
    
    public static synchronized ProduitClient getInstance() {
        if (instance == null) {
            instance = new ProduitClient();
        }
        return instance;
    }
    
    public void ajouter(Produit p) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                    .path("/produit")
                    .request()
                    .post(Entity.entity(p, MediaType.APPLICATION_JSON))) {
            verifierReponse(response);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public void modifier(Produit p) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit")
                .request()
                .put(Entity.entity(p, MediaType.APPLICATION_JSON))) {
            verifierReponse(response);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public Produit trouver(Integer id) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit/{id}")
                .resolveTemplate("id", id)
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            verifierReponse(response);
            return response.readEntity(Produit.class);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public void supprimer(Integer id) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit/{id}")
                .resolveTemplate("id", id)
                .request()
                .delete()) {
            verifierReponse(response);
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public List<Produit> lister() throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit")
                .request(MediaType.APPLICATION_JSON)
                .get()) {
            verifierReponse(response);
            return response.readEntity(new GenericType<List<Produit>>() {});
        } catch (ProcessingException e) {
            throw new ServeurInjoignableException(e);
        }
    }
    
    public long compter() throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .path("/produit/compter")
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
                    detail.isEmpty() ? "Le produit demandé n'existe pas." : detail);
            
            default -> throw new ErreurServeurException(status, detail);
        }
    }
    
}
