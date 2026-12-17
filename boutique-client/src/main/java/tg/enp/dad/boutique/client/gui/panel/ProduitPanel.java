/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui.panel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.client.CategorieClient;
import tg.enp.dad.boutique.client.ProduitClient;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.gui.UiComposant;
import tg.enp.dad.boutique.client.gui.UiMessage;

/**
 *
 * @author tkossi
 */
public class ProduitPanel extends JPanel {

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final JTextField txtLibelle = new JTextField(25);
    private final JTextField txtPu = new JTextField(15);
    private final JTextField txtDatePeremption = new JTextField(15);
    private final JComboBox<Categorie> cbCategorie = new JComboBox<>();

    private final DefaultTableModel tableModel;
    private final JTable table;

    private List<Produit> produits;
    private Produit produitSelectionne;

    public ProduitPanel() {
        UiComposant.initialiserPanel(this);

        txtDatePeremption.setToolTipText("Format : AAAA-MM-JJ (ex: 2027-12-31)");
        UiComposant.configurerCombo(cbCategorie, "-- Choisir une catégorie --", Categorie::getLibelle);

        JPanel haut = new JPanel(new BorderLayout(0, 10));
        haut.setBackground(Color.WHITE);
        haut.add(UiComposant.creerTitre("Produits"), BorderLayout.NORTH);

        JPanel form = UiComposant.creerFormulaire();
        UiComposant.ajouterChamp(form, 0, "Libellé", txtLibelle);
        UiComposant.ajouterChamp(form, 1, "Prix unitaire", txtPu);
        UiComposant.ajouterChamp(form, 2, "Date de péremption (AAAA-MM-JJ)", txtDatePeremption);
        UiComposant.ajouterChamp(form, 3, "Catégorie", cbCategorie);
        haut.add(form, BorderLayout.CENTER);
        haut.add(UiComposant.creerBarreBoutons(this::enregistrer, this::supprimer, this::nettoyer), BorderLayout.SOUTH);
        add(haut, BorderLayout.NORTH);

        tableModel = UiComposant.creerTableModel("Libellé", "Prix unitaire", "Date de péremption", "Catégorie");
        table = UiComposant.creerTable(tableModel, this::chargerSelection);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void rafraichir() {
        try {
            List<Categorie> listeCat = CategorieClient.getInstance().lister();
            UiComposant.remplirCombo(cbCategorie, listeCat);

            produits = ProduitClient.getInstance().lister();
            tableModel.setRowCount(0);
            for (Produit p : produits) {
                String nomCat = (p.getCategorie() != null) ? p.getCategorie().getLibelle() : "";
                String dp = (p.getDatePeremption() != null) ? p.getDatePeremption().format(FORMAT_DATE) : "";
                tableModel.addRow(new Object[]{
                    p.getLibelle(),
                    p.getPrixUnitaire(),
                    dp,
                    nomCat
                });
            }
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void chargerSelection() {
        int row = table.getSelectedRow();
        if (row >= 0 && produits != null && row < produits.size()) {
            produitSelectionne = produits.get(row);
            txtLibelle.setText(produitSelectionne.getLibelle());
            txtPu.setText(String.valueOf(produitSelectionne.getPrixUnitaire()));
            txtDatePeremption.setText(
                    produitSelectionne.getDatePeremption() != null
                    ? produitSelectionne.getDatePeremption().format(FORMAT_DATE)
                    : ""
            );
            cbCategorie.setSelectedItem(produitSelectionne.getCategorie());
        }
    }

    private void enregistrer() {
        String libelle = txtLibelle.getText().trim();
        if (libelle.isEmpty()) {
            UiMessage.avertissement(this, "Le libellé est obligatoire.");
            return;
        }

        double pu;
        try {
            pu = Double.parseDouble(txtPu.getText().trim());
        } catch (NumberFormatException e) {
            UiMessage.avertissement(this, "Le prix unitaire (PU) doit être un nombre valide.");
            return;
        }

        LocalDate datePeremption;
        try {
            datePeremption = LocalDate.parse(txtDatePeremption.getText().trim(), FORMAT_DATE);
        } catch (DateTimeParseException e) {
            UiMessage.avertissement(this, "Format de date invalide. Utilisez AAAA-MM-JJ (ex: 2027-06-30).");
            return;
        }

        Categorie categorie = (Categorie) cbCategorie.getSelectedItem();
        if (categorie == null) {
            UiMessage.avertissement(this, "Veuillez sélectionner une catégorie.");
            return;
        }

        try {
            if (produitSelectionne == null) {
                Produit nouveau = new Produit();
                nouveau.setLibelle(libelle);
                nouveau.setPrixUnitaire(pu);
                nouveau.setDatePeremption(datePeremption);
                nouveau.setCategorie(categorie);
                ProduitClient.getInstance().ajouter(nouveau);
                UiMessage.succes(this, "Produit ajouté avec succès.");
            } else {
                produitSelectionne.setLibelle(libelle);
                produitSelectionne.setPrixUnitaire(pu);
                produitSelectionne.setDatePeremption(datePeremption);
                produitSelectionne.setCategorie(categorie);
                ProduitClient.getInstance().modifier(produitSelectionne);
                UiMessage.succes(this, "Produit modifié avec succès.");
            }
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void supprimer() {
        if (produitSelectionne == null) {
            UiMessage.avertissement(this, "Sélectionnez d'abord un produit dans le tableau.");
            return;
        }
        if (!UiMessage.confirmer(this, "Supprimer ce produit ?")) {
            return;
        }
        try {
            ProduitClient.getInstance().supprimer(produitSelectionne.getId());
            UiMessage.succes(this, "Produit supprimé.");
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void nettoyer() {
        produitSelectionne = null;
        UiComposant.viderChamps(txtLibelle, txtPu, txtDatePeremption);
        cbCategorie.setSelectedIndex(-1);
        table.clearSelection();
    }
}
