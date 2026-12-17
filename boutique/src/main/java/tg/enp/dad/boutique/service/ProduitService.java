/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.Produit;

/**
 *
 * @author tkossi
 */
public class ProduitService {
    
    private List<Produit> listesProduits;
    private static ProduitService instance;
    private int compteurId = 1;
    
    private ProduitService() {
        this.listesProduits = new ArrayList<>();
    }
    
    public static synchronized ProduitService getInstance() {
        if (instance == null) {
            instance = new ProduitService();
        }
        return instance;
    }
    
    public void ajouter(Produit produit) {
        if (produit.getId() == null || produit.getId() == 0) {
            produit.setId(compteurId++);
        }
        listesProduits.add(produit);
    }
    
    public Produit modifier(Integer id, String libelle, double prixUnitaire, LocalDate datePeremption, Categorie categorie) {
        Produit produit = trouver(id);
        if (produit != null) {
            produit.setLibelle(libelle);
            produit.setPrixUnitaire(prixUnitaire);
            produit.setDatePeremption(datePeremption);
            produit.setCategorie(categorie);
        }
        return produit;
    }
    
    public void modifier(Produit produit) {
        try {
            if (produit != null) {
                int index = this.listesProduits.indexOf(produit);
                if (index != -1) {
                    this.listesProduits.set(index, produit);
                }
                System.out.println(produit);
            }
        } catch (Exception ex) {
            System.out.println("Produit non trouvé !");
        }
    }
    
    public Produit trouver(Integer id) {
        Produit produit = new Produit();
        try {
            for (Produit p : listesProduits) {
                if (p.getId() == id) {
                    produit = p;
                }
            }
        } catch(Exception ex) {
            System.out.println("Produit non trouvé");
        }
        return produit;
    }
    
    public void supprimer(Integer id) {
        Produit produit = trouver(id);
        if (produit != null && this.listesProduits.contains(produit)) {
            listesProduits.remove(produit);
        }
    }
    
    public void supprimer(Produit produit) {
        if (this.listesProduits.contains(produit)) {
            listesProduits.remove(produit);
        }
    }
    
    public int compter() {
        return listesProduits.size();
    }
    
//    public void lister() {
//        for (Produit p : listesProduits) {
//            System.out.println(p);
//        }
//    }
    
    public List<Produit> lister() {
        return this.listesProduits;
    }
    
    public List<Produit> listerPerimes() {
        List<Produit> listeProduitsPerimes = new LinkedList<>();
        for (Produit p : listesProduits) {
            if (p.estPerime()) {
                listeProduitsPerimes.add(p);
            }
        }
        return listeProduitsPerimes;
    }
    
}
