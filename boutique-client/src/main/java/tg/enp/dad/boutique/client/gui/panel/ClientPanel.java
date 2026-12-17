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
import tg.enp.dad.boutique.Client;
import tg.enp.dad.boutique.client.ClientClient;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.gui.UiComposant;
import tg.enp.dad.boutique.client.gui.UiMessage;

/**
 *
 * @author tkossi
 */
public class ClientPanel extends JPanel {

    private final JTextField txtNom = new JTextField(25);
    private final JTextField txtPrenom = new JTextField(25);

    private final DefaultTableModel tableModel;
    private final JTable table;

    private List<Client> clients;
    private Client clientSelectionne;

    public ClientPanel() {
        UiComposant.initialiserPanel(this);

        JPanel haut = new JPanel(new BorderLayout(0, 10));
        haut.setBackground(Color.WHITE);

        haut.add(UiComposant.creerTitre("Clients"), BorderLayout.NORTH);
        JPanel form = UiComposant.creerFormulaire();
        UiComposant.ajouterChamp(form, 0, "Nom", txtNom);
        UiComposant.ajouterChamp(form, 1, "Prénom", txtPrenom);
        haut.add(form, BorderLayout.CENTER);
        haut.add(UiComposant.creerBarreBoutons(this::enregistrer, this::supprimer, this::nettoyer), BorderLayout.SOUTH);
        add(haut, BorderLayout.NORTH);

        tableModel = UiComposant.creerTableModel("ID", "Nom", "Prénom");
        table = UiComposant.creerTable(tableModel, this::chargerSelection);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void rafraichir() {
        try {
            clients = ClientClient.getInstance().lister();
            tableModel.setRowCount(0);
            for (Client c : clients) {
                tableModel.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getPrenom()
                });
            }
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void chargerSelection() {
        int row = table.getSelectedRow();
        if (row >= 0 && clients != null && row < clients.size()) {
            clientSelectionne = clients.get(row);
            txtNom.setText(clientSelectionne.getNom());
            txtPrenom.setText(clientSelectionne.getPrenom());
        }
    }

    private void enregistrer() {
        String nom = txtNom.getText().trim();
        String prenom = txtPrenom.getText().trim();

        if (nom.isEmpty() || prenom.isEmpty()) {
            UiMessage.avertissement(this, "Le nom et le prénom sont obligatoires.");
            return;
        }

        try {
            if (clientSelectionne == null) {
                Client c = new Client();
                c.setNom(nom);
                c.setPrenom(prenom);
                ClientClient.getInstance().ajouter(c);
                UiMessage.succes(this, "Client ajouté avec succès.");
            } else {
                clientSelectionne.setNom(nom);
                clientSelectionne.setPrenom(prenom);
                ClientClient.getInstance().modifier(clientSelectionne);
                UiMessage.succes(this, "Client modifié avec succès.");
            }
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void supprimer() {
        if (clientSelectionne == null) {
            UiMessage.avertissement(this, "Sélectionnez d'abord un client dans le tableau.");
            return;
        }
        if (!UiMessage.confirmer(this, "Supprimer ce client ?")) {
            return;
        }
        try {
            ClientClient.getInstance().supprimer(clientSelectionne.getId());
            UiMessage.succes(this, "Client supprimé.");
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void nettoyer() {
        clientSelectionne = null;
        UiComposant.viderChamps(txtNom, txtPrenom);
        table.clearSelection();
    }
}
