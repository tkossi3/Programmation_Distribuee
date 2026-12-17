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
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import tg.enp.dad.boutique.Employe;
import tg.enp.dad.boutique.client.EmployeClient;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.gui.UiComposant;
import tg.enp.dad.boutique.client.gui.UiMessage;

/**
 *
 * @author tkossi
 */
public class EmployePanel extends JPanel {

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final JTextField txtNom = new JTextField(25);
    private final JTextField txtPrenom = new JTextField(25);
    private final JTextField txtDateNaissance = new JTextField(15);

    private final DefaultTableModel tableModel;
    private final JTable table;

    private List<Employe> employes;
    private Employe employeSelectionne;

    public EmployePanel() {
        UiComposant.initialiserPanel(this);

        txtDateNaissance.setToolTipText("Format : AAAA-MM-JJ (ex: 1998-05-14)");

        JPanel haut = new JPanel(new BorderLayout(0, 10));
        haut.setBackground(Color.WHITE);

        haut.add(UiComposant.creerTitre("Employés"), BorderLayout.NORTH);
        JPanel form = UiComposant.creerFormulaire();
        UiComposant.ajouterChamp(form, 0, "Nom", txtNom);
        UiComposant.ajouterChamp(form, 1, "Prénom", txtPrenom);
        UiComposant.ajouterChamp(form, 2, "Date naissance (AAAA-MM-JJ)", txtDateNaissance);
        haut.add(form, BorderLayout.CENTER);
        haut.add(UiComposant.creerBarreBoutons(this::enregistrer, this::supprimer, this::nettoyer), BorderLayout.SOUTH);
        add(haut, BorderLayout.NORTH);

        tableModel = UiComposant.creerTableModel("ID", "Nom", "Prénom", "Date naissance");
        table = UiComposant.creerTable(tableModel, this::chargerSelection);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void rafraichir() {
        try {
            employes = EmployeClient.getInstance().lister();
            tableModel.setRowCount(0);
            for (Employe emp : employes) {
                String dn = (emp.getDateNaissance() != null) ? emp.getDateNaissance().format(FORMAT_DATE) : "";
                tableModel.addRow(new Object[]{
                    emp.getId(),
                    emp.getNom(),
                    emp.getPrenom(),
                    dn
                });
            }
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void chargerSelection() {
        int row = table.getSelectedRow();
        if (row >= 0 && employes != null && row < employes.size()) {
            employeSelectionne = employes.get(row);
            txtNom.setText(employeSelectionne.getNom());
            txtPrenom.setText(employeSelectionne.getPrenom());
            txtDateNaissance.setText(
                    employeSelectionne.getDateNaissance() != null
                            ? employeSelectionne.getDateNaissance().format(FORMAT_DATE)
                            : ""
            );
        }
    }

    private void enregistrer() {
        String nom = txtNom.getText().trim();
        String prenom = txtPrenom.getText().trim();

        if (nom.isEmpty() || prenom.isEmpty()) {
            UiMessage.avertissement(this, "Le nom et le prénom sont obligatoires.");
            return;
        }

        LocalDate dateNaissance;
        try {
            dateNaissance = LocalDate.parse(txtDateNaissance.getText().trim(), FORMAT_DATE);
        } catch (DateTimeParseException e) {
            UiMessage.avertissement(this, "Format de date invalide. Utilisez AAAA-MM-JJ (ex: 1998-05-14).");
            return;
        }

        try {
            if (employeSelectionne == null) {
                Employe emp = new Employe();
                emp.setNom(nom);
                emp.setPrenom(prenom);
                emp.setDateNaissance(dateNaissance);
                EmployeClient.getInstance().ajouter(emp);
                UiMessage.succes(this, "Employé ajouté avec succès.");
            } else {
                employeSelectionne.setNom(nom);
                employeSelectionne.setPrenom(prenom);
                employeSelectionne.setDateNaissance(dateNaissance);
                EmployeClient.getInstance().modifier(employeSelectionne);
                UiMessage.succes(this, "Employé modifié avec succès.");
            }
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void supprimer() {
        if (employeSelectionne == null) {
            UiMessage.avertissement(this, "Sélectionnez d'abord un employé dans le tableau.");
            return;
        }
        if (!UiMessage.confirmer(this, "Supprimer cet employé ?")) {
            return;
        }
        try {
            EmployeClient.getInstance().supprimer(employeSelectionne.getId());
            UiMessage.succes(this, "Employé supprimé.");
            nettoyer();
            rafraichir();
        } catch (BoutiqueClientException e) {
            UiMessage.erreur(this, e);
        }
    }

    private void nettoyer() {
        employeSelectionne = null;
        UiComposant.viderChamps(txtNom, txtPrenom, txtDateNaissance);
        table.clearSelection();
    }
}
