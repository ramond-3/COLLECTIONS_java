package parte2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        // Cada persona puede tener varios telefonos: Map<nombre, List<telefono>>
        Map<String, List<String>> libreta = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- LIBRETA DE DIRECCIONES ---");
            System.out.println("1. Anadir persona");
            System.out.println("2. Anadir telefono a una persona");
            System.out.println("3. Mostrar los telefonos de una persona");
            System.out.println("4. Eliminar el telefono de una persona");
            System.out.println("5. Eliminar una persona");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la persona a anadir: ");
                    String nombreAnadir = scanner.nextLine();
                    if (libreta.containsKey(nombreAnadir)) {
                        System.out.println("La persona '" + nombreAnadir + "' ya existe en la libreta.");
                    } else {
                        libreta.put(nombreAnadir, new ArrayList<>());
                        System.out.println("Persona '" + nombreAnadir + "' anadida correctamente.");
                    }
                    break;

                case 2:
                    System.out.print("Nombre de la persona: ");
                    String nombreTel = scanner.nextLine();
                    if (!libreta.containsKey(nombreTel)) {
                        System.out.println("La persona '" + nombreTel + "' no existe en la libreta.");
                    } else {
                        System.out.print("Telefono a anadir: ");
                        String telefono = scanner.nextLine();
                        libreta.get(nombreTel).add(telefono);
                        System.out.println("Telefono anadido correctamente a " + nombreTel + ".");
                    }
                    break;

                case 3:
                    System.out.print("Nombre de la persona: ");
                    String nombreMostrar = scanner.nextLine();
                    if (!libreta.containsKey(nombreMostrar)) {
                        System.out.println("La persona '" + nombreMostrar + "' no existe en la libreta.");
                    } else {
                        List<String> telefonos = libreta.get(nombreMostrar);
                        if (telefonos.isEmpty()) {
                            System.out.println(nombreMostrar + " no tiene telefonos registrados.");
                        } else {
                            System.out.println("Telefonos de " + nombreMostrar + ": " + telefonos);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Nombre de la persona: ");
                    String nombreElimTel = scanner.nextLine();
                    if (!libreta.containsKey(nombreElimTel)) {
                        System.out.println("La persona '" + nombreElimTel + "' no existe en la libreta.");
                    } else {
                        List<String> telefonosPersona = libreta.get(nombreElimTel);
                        if (telefonosPersona.isEmpty()) {
                            System.out.println(nombreElimTel + " no tiene telefonos registrados.");
                        } else {
                            System.out.println("Telefonos de " + nombreElimTel + ": " + telefonosPersona);
                            System.out.print("Telefono a eliminar: ");
                            String telEliminar = scanner.nextLine();
                            if (telefonosPersona.remove(telEliminar)) {
                                System.out.println("Telefono eliminado correctamente.");
                            } else {
                                System.out.println("El telefono '" + telEliminar + "' no se encontro.");
                            }
                        }
                    }
                    break;

                case 5:
                    System.out.print("Nombre de la persona a eliminar: ");
                    String nombreEliminar = scanner.nextLine();
                    if (libreta.remove(nombreEliminar) != null) {
                        System.out.println("Persona '" + nombreEliminar + "' eliminada correctamente.");
                    } else {
                        System.out.println("La persona '" + nombreEliminar + "' no existe en la libreta.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intentalo de nuevo.");
            }

        } while (opcion != 6);

        scanner.close();
    }
}
