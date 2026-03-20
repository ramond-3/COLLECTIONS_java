package parte2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio5 {

    // HashMap: clave = nombre de serie, valor = valoracion
    private static Map<String, Double> series = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1 -> agregarSerie();
                case 2 -> buscarSerie();
                case 3 -> eliminarSerie();
                case 4 -> System.out.println("Saliendo del programa.");
                default -> System.out.println("Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 4);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- GESTION DE SERIES ---");
        System.out.println("1. Agregar serie");
        System.out.println("2. Buscar serie");
        System.out.println("3. Eliminar serie");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void agregarSerie() {
        System.out.print("Nombre de la serie: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        System.out.print("Valoracion (0.0 - 10.0): ");
        try {
            double valoracion = Double.parseDouble(scanner.nextLine().trim());
            if (valoracion < 0 || valoracion > 10) {
                System.out.println("La valoracion debe estar entre 0.0 y 10.0.");
                return;
            }
            series.put(nombre, valoracion);
            System.out.println("Serie \"" + nombre + "\" agregada con valoracion " + valoracion + ".");
        } catch (NumberFormatException e) {
            System.out.println("Valoracion no valida.");
        }
    }

    private static void buscarSerie() {
        System.out.print("Nombre de la serie a buscar: ");
        String nombre = scanner.nextLine().trim();

        if (series.containsKey(nombre)) {
            System.out.println("Serie encontrada: \"" + nombre + "\" - Valoracion: " + series.get(nombre));
        } else {
            System.out.println("La serie \"" + nombre + "\" no existe en el sistema.");
        }
    }

    private static void eliminarSerie() {
        System.out.print("Nombre de la serie a eliminar: ");
        String nombre = scanner.nextLine().trim();

        if (series.remove(nombre) != null) {
            System.out.println("Serie \"" + nombre + "\" eliminada correctamente.");
        } else {
            System.out.println("La serie \"" + nombre + "\" no existe en el sistema.");
        }
    }
}