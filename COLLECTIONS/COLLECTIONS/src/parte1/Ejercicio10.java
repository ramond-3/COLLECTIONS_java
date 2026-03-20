package parte1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // HashMap: nombre producto -> precio (el orden no importa según el enunciado)
        HashMap<String, Double> productos = new HashMap<>();

        System.out.println("=== Ejercicio 10: Gestión de Productos ===");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- PRODUCTOS ---");
            System.out.println("1. Alta de producto");
            System.out.println("2. Baja de producto");
            System.out.println("4. Listar existencias");
            System.out.println("0. Salir");
            System.out.print("Elige opción: ");

            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1": // Alta de producto
                    System.out.print("Nombre del producto: ");
                    String nombre = scanner.nextLine().trim();

                    if (nombre.isEmpty()) {
                        System.out.println(" El nombre no puede estar vacío.");
                        break;
                    }
                    if (productos.containsKey(nombre)) {
                        System.out.println(" El producto \"" + nombre + "\" ya existe.");
                        break;
                    }

                    double precio = leerPrecio(scanner);
                    productos.put(nombre, precio);
                    System.out.printf("  Producto \"%s\" añadido con precio %.2f €%n", nombre, precio);
                    break;

                case "2": // Baja de producto
                    System.out.print("Nombre del producto a eliminar: ");
                    String nombreBaja = scanner.nextLine().trim();

                    if (productos.containsKey(nombreBaja)) {
                        productos.remove(nombreBaja);
                        System.out.println(" Producto \"" + nombreBaja + "\" eliminado.");
                    } else {
                        System.out.println(" Producto \"" + nombreBaja + "\" no encontrado.");
                    }
                    break;

                case "4": // Listar existencias
                    if (productos.isEmpty()) {
                        System.out.println("  No hay productos registrados.");
                    } else {
                        System.out.println("\n  PRODUCTO                        PRECIO");
                        System.out.println("  " + "-".repeat(45));
                        for (Map.Entry<String, Double> entry : productos.entrySet()) {
                            System.out.printf("  %-32s %.2f €%n", entry.getKey(), entry.getValue());
                        }
                        System.out.println("  Total de productos: " + productos.size());
                    }
                    break;

                case "0":
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("  Opción no válida.");
            }
        }

        scanner.close();
    }

    // Método auxiliar para leer un precio válido (positivo)
    private static double leerPrecio(Scanner scanner) {
        while (true) {
            System.out.print("Precio (€): ");
            try {
                double precio = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (precio >= 0) return precio;
                System.out.println("El precio no puede ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Precio no válido, introduce un número.");
            }
        }
    }
}