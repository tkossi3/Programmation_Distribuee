/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author tkossi
 */
@XmlRootElement(name = "produit")
@XmlAccessorType(XmlAccessType.FIELD)
public class Produit implements Serializable {
    
    private Integer id;
    private String libelle;
    private double prixUnitaire;
    
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate datePeremption;
    private Categorie categorie;
    
    public Produit() {
        
    }
    
    public Produit(Integer id, String libelle, double prixUnitaire, LocalDate datePeremption, Categorie categorie) {
        this.id = id;
        this.libelle = libelle;
        this.prixUnitaire = prixUnitaire;
        this.datePeremption = datePeremption;
        this.categorie = categorie;
    }
    
    public Produit(Integer id, String libelle, double prixUnitaire, LocalDate datePeremption) {
        this.id = id;
        this.libelle = libelle;
        this.prixUnitaire = prixUnitaire;
        this.datePeremption = datePeremption;
    }
    
    public Integer getId() {
        return id;
    }
    
    public String getLibelle() {
        return libelle;
    }
    
    public double getPrixUnitaire() {
        return prixUnitaire;
    }
    
    public LocalDate getDatePeremption() {
        return datePeremption;
    }
    
    public Categorie getCategorie() {
        return categorie;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    
    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
    
    public void setDatePeremption(LocalDate datePeremption) {
        this.datePeremption = datePeremption;
    }
    
    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }
    
    public boolean estPerime() {
        return LocalDate.now().isAfter(this.datePeremption);
    }
    
    public boolean estPerime(LocalDate dateReference) {
        return dateReference.isAfter(this.datePeremption);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 23 * hash + (int) (this.id ^ (this.id >>> 32));
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Produit other = (Produit) obj;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        return "Produit{" + "id=" + id + ", libelle=" + libelle + ", prixUnitaire=" + prixUnitaire + ", datePeremption=" + datePeremption + ", categorie=" + categorie + '}';
    }
    
}
