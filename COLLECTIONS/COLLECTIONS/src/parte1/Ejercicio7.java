package parte1;

import java.util.Scanner;
import java.util.TreeMap;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TreeMap<String, String> diccionario = new TreeMap<>();

        // 20 palabras iniciales
        diccionario.put("agua", "water");
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("coche", "car");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("árbol", "tree");
        diccionario.put("flor", "flower");
        diccionario.put("cielo", "sky");
        diccionario.put("mar", "sea");
        diccionario.put("ciudad", "city");
        diccionario.put("tiempo", "time");
        diccionario.put("amigo", "friend");
        diccionario.put("trabajo", "work");
        diccionario.put("comida", "food");
        diccionario.put("música", "music");

        System.out.println("=== Ejercicio 7: Mini Diccionario Español-Inglés ===");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Insertar palabra");
            System.out.println("2. Buscar palabra");
            System.out.println("3. Salir");
            System.out.print("Elige opción: ");

            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Palabra en español: ");
                    String esp = scanner.nextLine().trim().toLowerCase();
                    System.out.print("Traducción en inglés: ");
                    String eng = scanner.nextLine().trim().toLowerCase();
                    diccionario.put(esp, eng);
                    System.out.println("Añadido: " + esp + " -> " + eng);
                    break;

                case "2":
                    System.out.print("Palabra en español a buscar: ");
                    String buscar = scanner.nextLine().trim().toLowerCase();
                    if (diccionario.containsKey(buscar)) {
                        System.out.println("  Traducción: " + diccionario.get(buscar));
                    } else {
                        System.out.println("  Palabra no encontrada en el diccionario.");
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
}
