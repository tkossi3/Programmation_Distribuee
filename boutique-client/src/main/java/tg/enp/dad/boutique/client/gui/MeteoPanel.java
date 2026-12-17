/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import tg.enp.dad.boutique.Meteo;
import tg.enp.dad.boutique.client.MeteoClient;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;

/**
 *
 * @author tkossi
 */
public class MeteoPanel extends JPanel{
    
    private static final int INTERVALLE_SECONDES = 1;

    private final JLabel lblVilleTemp = new JLabel("Chargement météo...", SwingConstants.CENTER);
    private final JLabel lblCiel = new JLabel(" ", SwingConstants.CENTER);
    private final ScheduledExecutorService scheduler;

    public MeteoPanel() {
        setLayout(new GridLayout(2, 1, 0, 2));
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(230, 55));
        setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        lblVilleTemp.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblVilleTemp.setForeground(new Color(30, 30, 30));

        lblCiel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblCiel.setForeground(new Color(90, 90, 90));

        add(lblVilleTemp);
        add(lblCiel);

        this.scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "meteo-refresh-thread");
            t.setDaemon(true);
            return t;
        });

        demarrerRafraichissement();
    }

    private void demarrerRafraichissement() {
        scheduler.scheduleWithFixedDelay(
                this::actualiserMeteo,
                0,
                INTERVALLE_SECONDES,
                TimeUnit.SECONDS
        );
    }

    private void actualiserMeteo() {
        try {
            Meteo meteo = MeteoClient.getInstance().getMeteoLome();
            SwingUtilities.invokeLater(() -> {
                lblVilleTemp.setText(meteo.getVille() + " : " + meteo.getTemperature() + " °C");
                lblCiel.setText(meteo.getDescription() + " (" + meteo.getHeureMaj() + ")");
            });
        } catch (BoutiqueClientException e) {
            SwingUtilities.invokeLater(() -> {
                lblVilleTemp.setText("Météo indisponible");
                lblCiel.setText(e.getTitre());
            });
        }
    }

    public void arreter() {
        scheduler.shutdownNow();
    }
    
}
