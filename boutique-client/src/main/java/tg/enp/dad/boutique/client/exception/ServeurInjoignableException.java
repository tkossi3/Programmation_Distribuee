/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.exception;

/**
 *
 * @author tkossi
 */
public class ServeurInjoignableException extends BoutiqueClientException {
    
    public ServeurInjoignableException(Throwable cause) {
        super("Serveur hors ligne",
              "Impossible de contacter le serveur. Vérifiez qu'il est démarré.",
              cause);
    }
    
}
