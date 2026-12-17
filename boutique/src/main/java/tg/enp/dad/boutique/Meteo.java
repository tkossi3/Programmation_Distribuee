/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author tkossi
 */
public class Meteo {

    private static final DateTimeFormatter FORMAT_HEURE = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final String ville;
    private final double temperature;
    private final double vitesseVent;
    private final String description;
    private final String heureMaj;

    public Meteo(String ville, double temperature, double vitesseVent, String description) {
        this.ville = ville;
        this.temperature = temperature;
        this.vitesseVent = vitesseVent;
        this.description = description;
        this.heureMaj = LocalTime.now().format(FORMAT_HEURE);
    }

    public String getVille() {
        return ville;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getVitesseVent() {
        return vitesseVent;
    }

    public String getDescription() {
        return description;
    }

    public String getHeureMaj() {
        return heureMaj;
    }

    @Override
    public String toString() {
        return ville + " : " + temperature + " °C (" + description + ") - " + heureMaj;
    }

}
