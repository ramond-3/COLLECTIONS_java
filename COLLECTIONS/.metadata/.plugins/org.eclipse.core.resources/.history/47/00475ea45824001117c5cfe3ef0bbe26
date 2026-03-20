package parte1;

import java.util.Random;
import java.util.TreeSet;

public class Ejercicio4 {
    public static void main(String[] args) {
        Random random = new Random();
        // TreeSet garantiza: sin duplicados + orden ascendente automático
        TreeSet<Integer> conjunto = new TreeSet<>();

        System.out.println("=== Ejercicio 4 ===");
        System.out.println("Generando 20 números enteros distintos menores que 100...");

        while (conjunto.size() < 20) {
            int num = random.nextInt(100); // 0 a 99
            conjunto.add(num); // Si ya existe, simplemente no se añade
        }

        System.out.println("Colección resultante (20 elementos distintos, ordenados):");
        System.out.println(conjunto);
    }
}

