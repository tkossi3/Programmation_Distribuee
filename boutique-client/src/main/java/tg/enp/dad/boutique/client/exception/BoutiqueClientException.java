/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.exception;

/**
 *
 * @author tkossi
 */
public abstract class BoutiqueClientException extends Exception {
    
    private final String titre;
    
    protected BoutiqueClientException(String titre, String message) {
        super(message);
        this.titre = titre;
    }
    
    protected BoutiqueClientException(String titre, String message, Throwable cause) {
        super(message, cause);
        this.titre = titre;
    }
    
    public String getTitre() {
        return this.titre;
    }
    
}
