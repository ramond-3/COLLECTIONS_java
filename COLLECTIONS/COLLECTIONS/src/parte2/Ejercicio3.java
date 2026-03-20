package parte2;

import java.util.Map;
import java.util.TreeMap;

public class Ejercicio3 {

    public static void main(String[] args) {
        String texto = "En un agujero en el suelo, vivia un hobbit. No un agujero humedo, " +
                "sucio, repugnante, con restos de gusanos y olor a fango, ni tampoco un agujero, " +
                "seco, desnudo y arenoso, sin nada en que sentarse o que comer: era un agujero-hobbit, " +
                "y eso significa comodidad";

        // TreeMap para que las letras queden ordenadas alfabeticamente
        Map<Character, Integer> frecuencia = new TreeMap<>();

        for (char c : texto.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                frecuencia.put(c, frecuencia.getOrDefault(c, 0) + 1);
            }
        }

        System.out.println("Frecuencia de aparicion de cada letra:");
        for (Map.Entry<Character, Integer> entrada : frecuencia.entrySet()) {
            System.out.println("'" + entrada.getKey() + "' -> " + entrada.getValue());
        }
    }
}