/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import tg.enp.dad.boutique.client.gui.panel.AchatPanel;
import tg.enp.dad.boutique.client.gui.panel.CategoriePanel;
import tg.enp.dad.boutique.client.gui.panel.ClientPanel;
import tg.enp.dad.boutique.client.gui.panel.EmployePanel;
import tg.enp.dad.boutique.client.gui.panel.ProduitPanel;

/**
 *
 * @author tkossi
 */
public class BoutiqueFrame extends JFrame {

    private final ProduitPanel produitPanel = new ProduitPanel();
    private final CategoriePanel categoriePanel = new CategoriePanel();
    private final ClientPanel clientPanel = new ClientPanel();
    private final EmployePanel employePanel = new EmployePanel();
    private final AchatPanel achatPanel = new AchatPanel();
    private static final Color BLEU_CIEL = new Color(135, 206, 235);
    private static final Color BLEU_FONCE = new Color(13, 71, 161);
    private static final Color BLANC = Color.WHITE;
    private static final Color BORDURE = new Color(180, 180, 180);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel panelCentre = new JPanel(cardLayout);
    private final MeteoPanel meteoPanel = new MeteoPanel();

    private JButton boutonActif;

    public BoutiqueFrame() {
        setTitle("Ma Boutique");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 640);
        setMinimumSize(new Dimension(800, 520));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(creerEntete(), BorderLayout.NORTH);
        add(creerMenuGauche(), BorderLayout.WEST);
        add(creerZoneCentrale(), BorderLayout.CENTER);
        add(creerPiedDePage(), BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                meteoPanel.arreter();
            }
        });
    }

    private JPanel creerEntete() {
        JPanel entete = new JPanel(new BorderLayout());
        entete.setBackground(BLANC);
        entete.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDURE));
        entete.setPreferredSize(new Dimension(0, 65));

        JLabel lblTitre = new JLabel("Ma Boutique", SwingConstants.CENTER);
        lblTitre.setFont(new Font("SansSerif", Font.BOLD, 24));
        entete.add(lblTitre, BorderLayout.CENTER);

        meteoPanel.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, BORDURE));
        entete.add(meteoPanel, BorderLayout.EAST);

        return entete;
    }

    private JPanel creerMenuGauche() {
        JPanel conteneur = new JPanel(new BorderLayout());
        conteneur.setBackground(BLEU_CIEL);
        conteneur.setPreferredSize(new Dimension(180, 0));
        conteneur.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDURE));

        JPanel boutons = new JPanel(new GridLayout(5, 1, 0, 0));

        JButton btnProduits = creerBoutonMenu("Produits", "PRODUITS", produitPanel::rafraichir);
        boutons.add(btnProduits);
        boutons.add(creerBoutonMenu("Catégories", "CATEGORIES", categoriePanel::rafraichir));
        boutons.add(creerBoutonMenu("Clients", "CLIENTS", clientPanel::rafraichir));
        boutons.add(creerBoutonMenu("Employés", "EMPLOYES", employePanel::rafraichir));
        boutons.add(creerBoutonMenu("Achats", "ACHATS", achatPanel::rafraichir));

        selectionnerBouton(btnProduits);

        conteneur.add(boutons, BorderLayout.NORTH);
        return conteneur;
    }

    private JButton creerBoutonMenu(String libelle, String cleCarte, Runnable onAfficher) {
        JButton btn = new JButton(libelle);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(BLEU_FONCE);
        btn.setForeground(BLANC);
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BLEU_FONCE.darker()));

        btn.addActionListener(e -> {
            cardLayout.show(panelCentre, cleCarte);
            selectionnerBouton(btn);
            onAfficher.run();
        });
        return btn;
    }

    private void selectionnerBouton(JButton nouveau) {
        if (boutonActif != null) {
            boutonActif.setBackground(BLEU_FONCE);
            boutonActif.setForeground(BLANC);
        }
        boutonActif = nouveau;
        boutonActif.setBackground(BLANC);
        boutonActif.setForeground(BLEU_FONCE);
    }

    private JPanel creerZoneCentrale() {
        panelCentre.setBackground(BLANC);

        panelCentre.add(produitPanel, "PRODUITS");
        panelCentre.add(categoriePanel, "CATEGORIES");
        panelCentre.add(clientPanel, "CLIENTS");
        panelCentre.add(employePanel, "EMPLOYES");
        panelCentre.add(achatPanel, "ACHATS");

        cardLayout.show(panelCentre, "PRODUITS");
        return panelCentre;
    }

    private JPanel creerPiedDePage() {
        JPanel pied = new JPanel(new BorderLayout());
        pied.setBackground(BLANC);
        pied.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDURE));
        pied.setPreferredSize(new Dimension(0, 35));

        JLabel lblCopyright = new JLabel("© KOSSI Kossivi Tinè", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("SansSerif", Font.PLAIN, 12));
        pied.add(lblCopyright, BorderLayout.CENTER);

        return pied;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BoutiqueFrame frame = new BoutiqueFrame();
            frame.setVisible(true);
            frame.produitPanel.rafraichir();
        });
    }

}
