/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.exception;

/**
 *
 * @author tkossi
 */
public class DonneeInvalideException extends BoutiqueClientException {
    
    public DonneeInvalideException(String message) {
        super("Données invalides", message);
    }
    
}
