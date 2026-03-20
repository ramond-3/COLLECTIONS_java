package parte1;

import java.util.HashMap;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, String> usuarios = new HashMap<>();

        // Usuarios de ejemplo precargados
        usuarios.put("admin", "admin123");
        usuarios.put("juan", "pass456");

        System.out.println("=== Ejercicio 8: Control de Acceso ===");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Registro");
            System.out.println("2. Login");
            System.out.println("3. Salir");
            System.out.print("Elige opción: ");

            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1": // Registro
                    System.out.print("Nuevo nombre de usuario: ");
                    String nuevoUsuario = scanner.nextLine().trim();

                    if (nuevoUsuario.isEmpty()) {
                        System.out.println("  ✘ El nombre de usuario no puede estar vacío.");
                        break;
                    }
                    if (usuarios.containsKey(nuevoUsuario)) {
                        System.out.println("  ✘ El usuario \"" + nuevoUsuario + "\" ya existe.");
                        break;
                    }

                    System.out.print("Contraseña: ");
                    String nuevaPass = scanner.nextLine().trim();

                    if (nuevaPass.isEmpty()) {
                        System.out.println(" La contraseña no puede estar vacía.");
                        break;
                    }

                    usuarios.put(nuevoUsuario, nuevaPass);
                    System.out.println(" Usuario \"" + nuevoUsuario + "\" registrado correctamente.");
                    break;

                case "2": // Login con máximo 3 intentos
                    int intentos = 0;
                    boolean acceso = false;

                    while (intentos < 3 && !acceso) {
                        System.out.print("Usuario: ");
                        String usuario = scanner.nextLine().trim();
                        System.out.print("Contraseña: ");
                        String contrasena = scanner.nextLine().trim();

                        if (usuarios.containsKey(usuario) && usuarios.get(usuario).equals(contrasena)) {
                            acceso = true;
                            System.out.println(" Ha accedido al área restringida.");
                        } else {
                            intentos++;
                            int restantes = 3 - intentos;
                            if (restantes > 0) {
                                System.out.println("Datos incorrectos. Te quedan " + restantes + " intento(s).");
                            }
                        }
                    }

                    if (!acceso) {
                        System.out.println(" Lo siento, no tiene acceso al área restringida.");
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