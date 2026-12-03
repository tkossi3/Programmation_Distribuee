/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;
import java.time.LocalDate;

/**
 *
 * @author tkossi
 */
public class LocalDateAdapter extends XmlAdapter<String, LocalDate>{
    
    @Override
    public LocalDate unmarshal(String dateTexte) {
        if (dateTexte == null || dateTexte.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateTexte.trim());
    }
    
    @Override
    public String marshal(LocalDate date){
        return (date == null) ? null : date.toString();
    }
    
}
