package parte1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Ejercicio2 {
    public static void main(String[] args) {
        Random random = new Random();
        ArrayList<Integer> lista = new ArrayList<>();

        // Tamaño aleatorio entre 5 y 10 (inclusive)
        int tamaño = 5 + random.nextInt(6); // nextInt(6) => 0..5

        System.out.println("=== Ejercicio 2 ===");
        System.out.println("Tamaño de la lista: " + tamaño);

        for (int i = 0; i < tamaño; i++) {
            lista.add(random.nextInt(101)); // 0 a 100
        }

        System.out.println("Lista: " + lista);

        int suma = 0;
        for (int n : lista) suma += n;

        double media = (double) suma / lista.size();
        int maximo = Collections.max(lista);
        int minimo = Collections.min(lista);

        System.out.println("Suma:   " + suma);
        System.out.printf("Media:  %.2f%n", media);
        System.out.println("Máximo: " + maximo);
        System.out.println("Mínimo: " + minimo);
    }
}
