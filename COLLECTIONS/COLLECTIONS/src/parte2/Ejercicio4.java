package parte2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Ejercicio4 {

    private static List<String> nombres = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1 -> anyadirNombre();
                case 2 -> eliminarNombre();
                case 3 -> ordenarLista();
                case 4 -> buscarNombre();
                case 5 -> System.out.println("Saliendo del programa.");
                default -> System.out.println("Opcion no valida. Intente de nuevo.");
            }
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENU DE NOMBRES ---");
        System.out.println("1. Anadir nuevo nombre a la lista");
        System.out.println("2. Eliminar un nombre especifico");
        System.out.println("3. Ordenar la lista alfabeticamente");
        System.out.println("4. Buscar si un nombre esta en la lista");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void anyadirNombre() {
        System.out.print("Introduce el nombre a anadir: ");
        String nombre = scanner.nextLine().trim();
        if (!nombre.isEmpty()) {
            nombres.add(nombre);
            System.out.println("Nombre \"" + nombre + "\" anadido. Lista actual: " + nombres);
        } else {
            System.out.println("El nombre no puede estar vacio.");
        }
    }

    private static void eliminarNombre() {
        System.out.print("Introduce el nombre a eliminar: ");
        String nombre = scanner.nextLine().trim();
        if (nombres.remove(nombre)) {
            System.out.println("Nombre \"" + nombre + "\" eliminado. Lista actual: " + nombres);
        } else {
            System.out.println("El nombre \"" + nombre + "\" no se encuentra en la lista.");
        }
    }

    private static void ordenarLista() {
        Collections.sort(nombres);
        System.out.println("Lista ordenada alfabeticamente: " + nombres);
    }

    private static void buscarNombre() {
        System.out.print("Introduce el nombre a buscar: ");
        String nombre = scanner.nextLine().trim();
        if (nombres.contains(nombre)) {
            System.out.println("El nombre \"" + nombre + "\" SI esta en la lista.");
        } else {
            System.out.println("El nombre \"" + nombre + "\" NO esta en la lista.");
        }
    }
}