package parte1;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // LinkedHashSet: conserva orden de inserción + no permite duplicados
        LinkedHashSet<String> nombres = new LinkedHashSet<>();

        System.out.println("=== Ejercicio 5 ===");
        System.out.println("Introduce nombres (escribe 'fin' para terminar):");

        while (true) {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine().trim();
            if (nombre.equalsIgnoreCase("fin")) break;
            if (nombre.isEmpty()) continue;

            boolean añadido = nombres.add(nombre);
            if (!añadido) {
                System.out.println("  \"" + nombre + "\" ya existe, no se añade.");
            }
        }

        System.out.println("Colección final (orden de inserción):");
        System.out.println(nombres);

        scanner.close();
    }
}

