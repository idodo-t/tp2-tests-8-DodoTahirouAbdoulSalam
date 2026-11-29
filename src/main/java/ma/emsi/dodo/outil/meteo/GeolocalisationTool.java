package ma.emsi.dodo.outil.meteo;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class GeolocalisationTool {

    @Tool("Retourne la latitude et la longitude d'une ville, sous la forme d'un tableau [latitude, longitude].")
    public double[] getCoordonnees(@P(value = "Nom de la ville", name = "ville") String ville) {
        try {
            String baseUrl = "https://geocoding-api.open-meteo.com/v1/search?name=";
            String encodedVille = URLEncoder.encode(ville, StandardCharsets.UTF_8);
            String apiUri = baseUrl + encodedVille;

            HttpURLConnection connection = (HttpURLConnection) new URI(apiUri).toURL().openConnection();
            connection.setRequestMethod("GET");

            Scanner scanner = new Scanner(connection.getInputStream(), StandardCharsets.UTF_8);
            String response = scanner.useDelimiter("\\A").next();
            scanner.close();

            Gson gson = new Gson();
            JsonObject jsonResponse = gson.fromJson(response, JsonObject.class);

            // On prend la première correspondance trouvée pour la ville
            if (jsonResponse.has("results")) {
                JsonArray results = jsonResponse.getAsJsonArray("results");
                if (!results.isEmpty()) {
                    JsonObject premierResultat = results.get(0).getAsJsonObject();
                    double latitude = premierResultat.get("latitude").getAsDouble();
                    double longitude = premierResultat.get("longitude").getAsDouble();
                    return new double[]{latitude, longitude};
                }
            }

            throw new RuntimeException("Aucune coordonnée trouvée pour la ville : " + ville);
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la récupération des coordonnées pour la ville : " + ville, e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}