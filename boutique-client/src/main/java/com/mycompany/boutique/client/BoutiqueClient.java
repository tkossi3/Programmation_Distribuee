/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.boutique.client;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import tg.enp.dad.boutique.Produit;

/**
 *
 * @author tkossi
 */
public class BoutiqueClient {
    
    private static final String URL = "http://localhost:8080/boutique-ws/rs";

    public static void main(String[] args) {
        // 0. Créer un objet client
        Client client = ClientBuilder.newClient();
        
        // 1. Créer/Exécuter la requête
        Response response = client.target(URL)
                .path("/produit")
                .request()
                .get();
        
        // 2. Exploiter la réponse
        if (response.getStatus() != 200) {
            System.out.println("Error : " + response.getStatus());
            return;
        }
//        System.out.println("Statut : " + response.getStatus());
//        String corps = response.readEntity(String.class);
//        System.out.println("Corps de la reponse : " + corps);
        List<Produit> liste = response.readEntity(new GenericType<List<Produit>>() {});
        for (Produit produit : liste) {
            System.out.println(produit);
        }
        
    }
}
