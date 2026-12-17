/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.Component;
import javax.swing.JOptionPane;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.exception.DonneeInvalideException;

/**
 *
 * @author tkossi
 */
public class UiMessage {
    
    private UiMessage() {
    }

    public static void succes(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void avertissement(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Validation", JOptionPane.WARNING_MESSAGE);
    }

    public static void erreur(Component parent, BoutiqueClientException e) {
        int icone = (e instanceof DonneeInvalideException)
                ? JOptionPane.WARNING_MESSAGE
                : JOptionPane.ERROR_MESSAGE;
        JOptionPane.showMessageDialog(parent, e.getMessage(), e.getTitre(), icone);
    }

    public static boolean confirmer(Component parent, String message) {
        int choix = JOptionPane.showConfirmDialog(
                parent,
                message,
                "Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        return choix == JOptionPane.YES_OPTION;
    }
    
}
