package parte1;

import java.util.Scanner;
import java.util.TreeSet;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // TreeSet: orden alfabético automático + sin duplicados
        TreeSet<String> nombres = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        System.out.println("=== Ejercicio 6 ===");
        System.out.println("Introduce nombres en orden alfabético (escribe 'fin' para terminar):");

        while (true) {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine().trim();
            if (nombre.equalsIgnoreCase("fin")) break;
            if (nombre.isEmpty()) continue;

            boolean añadido = nombres.add(nombre);
            if (!añadido) {
                System.out.println("\"" + nombre + "\" ya existe, no se añade.");
            }
        }

        System.out.println("Colección final (orden alfabético):");
        System.out.println(nombres);

        scanner.close();
    }
}

