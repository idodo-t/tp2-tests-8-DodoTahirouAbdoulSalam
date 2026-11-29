package ma.emsi.dodo;

import ma.emsi.dodo.outil.meteo.MeteoTool;

public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool meteo = new MeteoTool();
        // Rabat, 3 jours à partir d'aujourd'hui
        boolean pluie = meteo.isPluiePrevue(34.02, -6.84, 0, 3);
        System.out.println("Pluie prévue à Rabat ? " + pluie);
    }
}