/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui.panel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Achat;
import tg.enp.dad.boutique.Client;
import tg.enp.dad.boutique.Employe;
import tg.enp.dad.boutique.client.AchatClient;
import tg.enp.dad.boutique.client.ClientClient;
import tg.enp.dad.boutique.client.EmployeClient;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.gui.UiComposant;
import tg.enp.dad.boutique.client.gui.UiMessage;

/**
 *
 * @author tkossi
 */
public class AchatPanel extends JPanel {

    private static final DateTimeFormatter FORMAT_DATE_HEURE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final JTextField txtDateAchat = new JTextField(18);
    private final JTextField txtRemise = new JTextField("0", 12);
    private final JComboBox<Client> cbClient = new JComboBox<>();
    private final JComboBox<Employe> cbEmploye = new JComboBox<>();

    private final DefaultTableModel tableModel;
    private final JTable table;

    private List<Achat> achats;
    private Achat achatSelectionne;

    public AchatPanel() {
        UiComposant.initialiserPanel(this);

        txtDateAchat.setText(LocalDateTime.now().format(FORMAT_DATE_HEURE));
        txtDateAchat.setToolTipText("Format : AAAA-MM-JJ HH:mm (ex: 2026-12-16 14:30)");
        UiComposant.configurerCombo(cbClient, "-- Choisir un client --",
                client -> client.getNom() + " " + client.getPrenom());
        UiComposant.configurerCombo(cbEmploye, "-- Choisir un employé --",
                employe -> employe.getNom() + " " + employe.getPrenom());

        JPanel haut = new JPanel(new BorderLayout(0, 10));
        haut.setBackground(Color.WHITE);

        haut.add(UiComposant.creerTitre("Achats"), BorderLayout.NORTH);
        JPanel form = UiComposant.creerFormulaire();
        UiComposant.ajouterChamp(form, 0, "Date achat (AAAA-MM-JJ HH:mm)", txtDateAchat);
        UiComposant.ajouterChamp(form, 1, "Remise", txtRemise);
        UiComposant.ajouterChamp(form, 2, "Client", cbClient);
        UiComposant.ajouterChamp(form, 3, "Employé", cbEmploye);
        haut.add(form, BorderLayout.CENTER);
        haut.add(UiComposant.creerBarreBoutons(this::enregistrer, this::supprimer, this::nettoyer), BorderLayout.SOUTH);
        add(haut, BorderLayout.NORTH);

        tableModel = UiComposant.creerTableModel("ID", "Date", "Client", "Employé", "Remise", "Total");
        table = UiComposant.creerTable(tableModel, this::chargerSelection);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void rafraichir() {
        try {
            UiComposant.remplirCombo(cbClient, ClientClient.getInstance().lister());
            UiComposant.remplirCombo(cbEmploye, EmployeClient.getInstance().lister());

            achats = AchatClient.getInstance().lister();
            tableModel.setRowCount(0);
            for (Achat a : achats) {
                String date = (a.getDateAchat() != null) ? a.getDateAchat().format(FORMAT_DATE_HEURE) : "";
                String nomClient = (a.getClient() != null) ? a.getClient().getNom() + " " + a.getClient().getPrenom() : "";
                String nomEmploye = (a.getEmploye() != null) ? a.getEmploye().getNom() + " " + a.getEmploye().getPrenom() : "";
                tableModel.addRow(new Object[]{
                    a.getId(),
                    date,
                    nomClient,
                    nomEmploye,
                    a.getRemise(),
                    a.getTotalAPayer()
                });
            }
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void chargerSelection() {
        int row = table.getSelectedRow();
        if (row >= 0 && achats != null && row < achats.size()) {
            achatSelectionne = achats.get(row);
            txtDateAchat.setText(
                    achatSelectionne.getDateAchat() != null
                            ? achatSelectionne.getDateAchat().format(FORMAT_DATE_HEURE)
                            : ""
            );
            txtRemise.setText(String.valueOf(achatSelectionne.getRemise()));
            cbClient.setSelectedItem(achatSelectionne.getClient());
            cbEmploye.setSelectedItem(achatSelectionne.getEmploye());
        }
    }

    private void enregistrer() {
        LocalDateTime dateAchat;
        try {
            dateAchat = LocalDateTime.parse(txtDateAchat.getText().trim(), FORMAT_DATE_HEURE);
        } catch (DateTimeParseException e) {
            UiMessage.avertissement(this, "Format de date invalide. Utilisez AAAA-MM-JJ HH:mm.");
            return;
        }

        double remise;
        try {
            remise = Double.parseDouble(txtRemise.getText().trim());
        } catch (NumberFormatException e) {
            UiMessage.avertissement(this, "La remise doit être un nombre valide.");
            return;
        }

        Client client = (Client) cbClient.getSelectedItem();
        Employe employe = (Employe) cbEmploye.getSelectedItem();
        if (client == null || employe == null) {
            UiMessage.avertissement(this, "Veuillez sélectionner un client et un employé.");
            return;
        }

        try {
            if (achatSelectionne == null) {
                Achat a = new Achat();
                a.setDateAchat(dateAchat);
                a.setRemise(remise);
                a.setClient(client);
                a.setEmploye(employe);
                AchatClient.getInstance().ajouter(a);
                UiMessage.succes(this, "Achat enregistré avec succès.");
            } else {
                achatSelectionne.setDateAchat(dateAchat);
                achatSelectionne.setRemise(remise);
                achatSelectionne.setClient(client);
                achatSelectionne.setEmploye(employe);
                AchatClient.getInstance().modifier(achatSelectionne);
                UiMessage.succes(this, "Achat modifié avec succès.");
            }
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void supprimer() {
        if (achatSelectionne == null) {
            UiMessage.avertissement(this, "Sélectionnez d'abord un achat dans le tableau.");
            return;
        }
        if (!UiMessage.confirmer(this, "Supprimer cet achat ?")) {
            return;
        }
        try {
            AchatClient.getInstance().supprimer(achatSelectionne.getId());
            UiMessage.succes(this, "Achat supprimé.");
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void nettoyer() {
        achatSelectionne = null;
        txtDateAchat.setText(LocalDateTime.now().format(FORMAT_DATE_HEURE));
        txtRemise.setText("0");
        cbClient.setSelectedIndex(-1);
        cbEmploye.setSelectedIndex(-1);
        table.clearSelection();
    }
}
