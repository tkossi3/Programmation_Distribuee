/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.exception;

/**
 *
 * @author tkossi
 */
public class ErreurServeurException extends BoutiqueClientException {
    
    public ErreurServeurException(int status, String detail) {
        super("Erreur serveur",
              "Erreur serveur (HTTP " + status + ")" + (detail.isEmpty() ? "." : " : " + detail));
    }
    
}
