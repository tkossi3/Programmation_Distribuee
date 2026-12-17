/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui.panel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.client.CategorieClient;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.gui.UiComposant;
import tg.enp.dad.boutique.client.gui.UiMessage;

/**
 *
 * @author tkossi
 */
public class CategoriePanel extends JPanel {

    private final JTextField txtLibelle = new JTextField(25);
    private final JTextField txtDescription = new JTextField(25);

    private final DefaultTableModel tableModel;
    private final JTable table;

    private List<Categorie> categories;
    private Categorie categorieSelectionnee;

    public CategoriePanel() {
        UiComposant.initialiserPanel(this);

        JPanel haut = new JPanel(new BorderLayout(0, 10));
        haut.setBackground(Color.WHITE);

        haut.add(UiComposant.creerTitre("Catégories"), BorderLayout.NORTH);
        JPanel form = UiComposant.creerFormulaire();
        UiComposant.ajouterChamp(form, 0, "Libellé", txtLibelle);
        UiComposant.ajouterChamp(form, 1, "Description", txtDescription);
        haut.add(form, BorderLayout.CENTER);
        haut.add(UiComposant.creerBarreBoutons(this::enregistrer, this::supprimer, this::nettoyer), BorderLayout.SOUTH);
        add(haut, BorderLayout.NORTH);

        tableModel = UiComposant.creerTableModel("ID", "Libellé", "Description");
        table = UiComposant.creerTable(tableModel, this::chargerSelection);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void rafraichir() {
        try {
            categories = CategorieClient.getInstance().lister();
            tableModel.setRowCount(0);
            for (Categorie c : categories) {
                tableModel.addRow(new Object[]{
                    c.getId(),
                    c.getLibelle(),
                    c.getDescription()
                });
            }
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void chargerSelection() {
        int row = table.getSelectedRow();
        if (row >= 0 && categories != null && row < categories.size()) {
            categorieSelectionnee = categories.get(row);
            txtLibelle.setText(categorieSelectionnee.getLibelle());
            txtDescription.setText(categorieSelectionnee.getDescription());
        }
    }

    private void enregistrer() {
        String libelle = txtLibelle.getText().trim();
        String description = txtDescription.getText().trim();

        if (libelle.isEmpty()) {
            UiMessage.avertissement(this, "Le libellé est obligatoire.");
            return;
        }

        try {
            if (categorieSelectionnee == null) {
                Categorie c = new Categorie();
                c.setLibelle(libelle);
                c.setDescription(description);
                CategorieClient.getInstance().ajouter(c);
                UiMessage.succes(this, "Catégorie ajoutée avec succès.");
            } else {
                categorieSelectionnee.setLibelle(libelle);
                categorieSelectionnee.setDescription(description);
                CategorieClient.getInstance().modifier(categorieSelectionnee);
                UiMessage.succes(this, "Catégorie modifiée avec succès.");
            }
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void supprimer() {
        if (categorieSelectionnee == null) {
            UiMessage.avertissement(this, "Sélectionnez d'abord une catégorie dans le tableau.");
            return;
        }
        if (!UiMessage.confirmer(this, "Supprimer cette catégorie ?")) {
            return;
        }
        try {
            CategorieClient.getInstance().supprimer(categorieSelectionnee.getId());
            UiMessage.succes(this, "Catégorie supprimée.");
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void nettoyer() {
        categorieSelectionnee = null;
        UiComposant.viderChamps(txtLibelle, txtDescription);
        table.clearSelection();
    }

}
