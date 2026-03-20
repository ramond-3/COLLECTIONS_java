package parte1;

import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // TreeMap: sin repetidos + ordenado por clave (el número)
        // Clave: número/estrella, Valor: veces que ha salido
        TreeMap<Integer, Integer> numeros  = new TreeMap<>();
        TreeMap<Integer, Integer> estrellas = new TreeMap<>();

        System.out.println("=== Ejercicio 9: Registro de Euromillón ===");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n¿Qué deseas hacer?");
            System.out.println("1. Introducir resultado de un sorteo");
            System.out.println("2. Ver estadísticas");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    // Leer 5 números (1-50)
                    System.out.println("\nIntroduce los 5 números del sorteo (1-50):");
                    for (int i = 1; i <= 5; i++) {
                        int num = leerEntero(scanner, "  Número " + i + ": ", 1, 50);
                        numeros.put(num, numeros.getOrDefault(num, 0) + 1);
                    }

                    // Leer 2 estrellas (1-12)
                    System.out.println("Introduce las 2 estrellas del sorteo (1-12):");
                    for (int i = 1; i <= 2; i++) {
                        int estrella = leerEntero(scanner, "  Estrella " + i + ": ", 1, 12);
                        estrellas.put(estrella, estrellas.getOrDefault(estrella, 0) + 1);
                    }

                    System.out.println(" Sorteo registrado correctamente.");
                    break;

                case "2":
                    System.out.println("\n--- ESTADÍSTICAS DE NÚMEROS ---");
                    if (numeros.isEmpty()) {
                        System.out.println("  Aún no hay datos.");
                    } else {
                        for (var entry : numeros.entrySet()) {
                            System.out.printf("  Número %2d -> %d vez/veces%n",
                                    entry.getKey(), entry.getValue());
                        }
                    }

                    System.out.println("\n--- ESTADÍSTICAS DE ESTRELLAS ---");
                    if (estrellas.isEmpty()) {
                        System.out.println("  Aún no hay datos.");
                    } else {
                        for (var entry : estrellas.entrySet()) {
                            System.out.printf("  Estrella %2d -> %d vez/veces%n",
                                    entry.getKey(), entry.getValue());
                        }
                    }
                    break;

                case "3":
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("  Opción no válida.");
            }
        }

        scanner.close();
    }

    // Método auxiliar para leer un entero dentro de un rango válido
    private static int leerEntero(Scanner scanner, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= min && valor <= max) return valor;
                System.out.println(" Debe ser un número entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println(" Entrada no válida, introduce un número entero.");
            }
        }
    }
}