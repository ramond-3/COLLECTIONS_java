package parte2;

import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Ejercicio7 {

    public static void main(String[] args) {
        // TreeMap: claves (longitudes) ordenadas numericamente
        // TreeSet: conjunto de palabras sin duplicados, ordenadas alfabeticamente
        Map<Integer, Set<String>> mapa = new TreeMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Clasificador de palabras por longitud.");
        System.out.println("Introduce palabras separadas por espacios:");
        String linea = scanner.nextLine();
        String[] palabras = linea.trim().split("\\s+");

        for (String palabra : palabras) {
            if (!palabra.isEmpty()) {
                int longitud = palabra.length();
                // Si no existe aun la clave, inicializar con un TreeSet vacio
                mapa.putIfAbsent(longitud, new TreeSet<>());
                mapa.get(longitud).add(palabra.toLowerCase());
            }
        }

        System.out.println("\nClasificacion de palabras por longitud:");
        for (Map.Entry<Integer, Set<String>> entrada : mapa.entrySet()) {
            System.out.println("Longitud " + entrada.getKey() + ": " + entrada.getValue());
        }

        scanner.close();
    }
}