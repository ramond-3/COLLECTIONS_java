package parte1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();

        System.out.println("=== Ejercicio 1 ===");
        System.out.println("Introduce números enteros positivos (uno negativo para terminar):");

        while (true) {
            System.out.print("Número: ");
            int num = scanner.nextInt();
            if (num < 0) break;
            lista.add(num);
        }

        System.out.println("Índices de elementos con valor PAR:");
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) % 2 == 0) {
                System.out.println("Índice " + i + " -> valor: " + lista.get(i));
            }
        }

        scanner.close();
    }
}
