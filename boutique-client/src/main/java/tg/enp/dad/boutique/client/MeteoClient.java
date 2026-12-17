/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tg.enp.dad.boutique.Meteo;
import tg.enp.dad.boutique.client.exception.BoutiqueClientException;
import tg.enp.dad.boutique.client.exception.ErreurServeurException;
import tg.enp.dad.boutique.client.exception.ServeurInjoignableException;

/**
 *
 * @author tkossi
 */
public class MeteoClient {

    private static final String URL = "https://api.open-meteo.com/v1/forecast";
    private static final double LATITUDE_LOME = 6.1375;
    private static final double LONGITUDE_LOME = 1.2123;

    private static MeteoClient instance;
    private final Client client;

    private MeteoClient() {
        this.client = ClientBuilder.newBuilder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .build();
    }

    public static synchronized MeteoClient getInstance() {
        if (instance == null) {
            instance = new MeteoClient();
        }
        return instance;
    }

    public Meteo getMeteoLome() throws BoutiqueClientException {
        return getMeteo("Lomé", LATITUDE_LOME, LONGITUDE_LOME);
    }

    public Meteo getMeteo(String ville, double latitude, double longitude) throws BoutiqueClientException {
        try (Response response = client.target(URL)
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("current_weather", true)
                .request(MediaType.APPLICATION_JSON)
                .get()) {

            verifierReponse(response);

            String json = response.readEntity(String.class);
            double temperature = extraireNombre(json, "temperature");
            double vitesseVent = extraireNombre(json, "windspeed");
            int codeMeteo = (int) extraireNombre(json, "weathercode");

            return new Meteo(ville, temperature, vitesseVent, traduireCodeMeteo(codeMeteo));

        } catch (ProcessingException e) {
            e.printStackTrace();// Permet de voir la cause exacte dans l'onglet Output si ça échoue encore
            throw new ServeurInjoignableException(e);
        }
    }

    private double extraireNombre(String json, String cle) throws ErreurServeurException {
        Pattern pattern = Pattern.compile("\"" + cle + "\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        throw new ErreurServeurException(200, "Champ météo introuvable : " + cle);
    }

    private void verifierReponse(Response response) throws BoutiqueClientException {
        int status = response.getStatus();
        if (status >= 200 && status < 300) {
            return;
        }
        String brut = response.hasEntity() ? response.readEntity(String.class) : null;
        String detail = (brut != null) ? brut.trim() : "";
        if (status == 429) {
            throw new ErreurServeurException(status, "Trop de requêtes vers Open-Meteo.");
        }
        throw new ErreurServeurException(status, detail);
    }

    private String traduireCodeMeteo(int code) {
        return switch (code) {
            case 0 ->
                "Ciel dégagé";

            case 1, 2, 3 ->
                "Nuageux";

            case 45, 48 ->
                "Brouillard";

            case 51, 53, 55, 61, 63, 65, 80, 81, 82 ->
                "Pluie";

            case 95, 96, 99 ->
                "Orage";

            default ->
                "Temps variable";
        };
    }

}
