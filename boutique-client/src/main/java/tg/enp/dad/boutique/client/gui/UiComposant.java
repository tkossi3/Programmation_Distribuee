/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import java.util.function.Function;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author tkossi
 */
public class UiComposant {

    private UiComposant() {
    }

    public static void initialiserPanel(JPanel panel) {
        panel.setLayout(new BorderLayout(10, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 35, 20, 35));
    }

    public static JLabel creerTitre(String texte) {
        JLabel lbl = new JLabel(texte);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 20));
        return lbl;
    }

    public static JPanel creerFormulaire() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(8, 30, 8, 30));
        return form;
    }

    public static void ajouterChamp(JPanel form, int ligne, String libelle, JComponent champ) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 12);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy = ligne;

        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        form.add(new JLabel(libelle), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        form.add(champ, gbc);
    }

    public static JPanel creerBarreBoutons(Runnable onEnregistrer, Runnable onSupprimer, Runnable onNettoyer) {
        JPanel barre = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        barre.setBackground(Color.WHITE);
        barre.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        Dimension taille = new Dimension(125, 34);
        barre.add(creerBouton("Enregistrer", taille, onEnregistrer));
        barre.add(creerBouton("Supprimer", taille, onSupprimer));
        barre.add(creerBouton("Nettoyer", taille, onNettoyer));
        return barre;
    }

    private static JButton creerBouton(String texte, Dimension taille, Runnable action) {
        JButton btn = new JButton(texte);
        btn.setPreferredSize(taille);
        btn.setFocusPainted(false);
        btn.addActionListener(e -> action.run());
        return btn;
    }

    public static DefaultTableModel creerTableModel(String... colonnes) {
        return new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static JTable creerTable(DefaultTableModel model, Runnable onSelection) {
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                onSelection.run();
            }
        });
        return table;
    }

    public static void viderChamps(JTextField... champs) {
        for (JTextField champ : champs) {
            champ.setText("");
        }
    }

    public static <T> void remplirCombo(JComboBox<T> combo, List<T> elements) {
        combo.removeAllItems();
        for (T element : elements) {
            combo.addItem(element);
        }
        combo.setSelectedIndex(-1);
    }

    public static <T> void configurerCombo(JComboBox<T> combo, String texteVide, Function<T, String> libelle) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            @SuppressWarnings("unchecked")
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setText(value != null ? libelle.apply((T) value) : texteVide);
                return this;
            }
        });
    }
}
