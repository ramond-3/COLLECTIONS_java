package parte1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Ejercicio3 {
    public static void main(String[] args) {
        Random random = new Random();
        // ArrayList ordenado manualmente; también podría usarse un TreeMultiset de Guava
        // pero con clases estándar Java usamos ArrayList + sort
        ArrayList<Integer> lista = new ArrayList<>();

        System.out.println("=== Ejercicio 3 ===");

        for (int i = 0; i < 30; i++) {
            int num = 1 + random.nextInt(10); // 1 a 10
            lista.add(num);
        }

        Collections.sort(lista);

        System.out.println("Colección ordenada (30 números del 1 al 10):");
        System.out.println(lista);
    }
}
