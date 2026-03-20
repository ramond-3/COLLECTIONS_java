package parte2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        // HashMap<categoria, List<tarea>>
        Map<String, List<String>> tareas = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- GESTOR DE TAREAS POR CATEGORIA ---");
            System.out.println("1. Anadir tarea");
            System.out.println("2. Eliminar tarea");
            System.out.println("3. Listar tareas por categoria");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Categoria (ej: trabajo, personal): ");
                    String categoriaAnadir = scanner.nextLine().toLowerCase();
                    System.out.print("Tarea a anadir: ");
                    String tareaAnadir = scanner.nextLine();
                    tareas.putIfAbsent(categoriaAnadir, new ArrayList<>());
                    tareas.get(categoriaAnadir).add(tareaAnadir);
                    System.out.println("Tarea '" + tareaAnadir + "' anadida en la categoria '" + categoriaAnadir + "'.");
                    break;

                case 2:
                    System.out.print("Categoria: ");
                    String categoriaElim = scanner.nextLine().toLowerCase();
                    if (!tareas.containsKey(categoriaElim) || tareas.get(categoriaElim).isEmpty()) {
                        System.out.println("No hay tareas en la categoria '" + categoriaElim + "'.");
                    } else {
                        System.out.println("Tareas en '" + categoriaElim + "': " + tareas.get(categoriaElim));
                        System.out.print("Tarea a eliminar: ");
                        String tareaElim = scanner.nextLine();
                        if (tareas.get(categoriaElim).remove(tareaElim)) {
                            System.out.println("Tarea eliminada correctamente.");
                            // Eliminar la categoria si queda vacia
                            if (tareas.get(categoriaElim).isEmpty()) {
                                tareas.remove(categoriaElim);
                                System.out.println("La categoria '" + categoriaElim + "' quedo vacia y fue eliminada.");
                            }
                        } else {
                            System.out.println("La tarea '" + tareaElim + "' no se encontro en esa categoria.");
                        }
                    }
                    break;

                case 3:
                    if (tareas.isEmpty()) {
                        System.out.println("No hay tareas registradas.");
                    } else {
                        System.out.print("Introduce una categoria para filtrar (o pulsa Enter para ver todas): ");
                        String filtro = scanner.nextLine().toLowerCase();
                        if (filtro.isEmpty()) {
                            System.out.println("\n--- Todas las tareas ---");
                            for (Map.Entry<String, List<String>> entrada : tareas.entrySet()) {
                                System.out.println("[" + entrada.getKey() + "]: " + entrada.getValue());
                            }
                        } else {
                            if (tareas.containsKey(filtro)) {
                                System.out.println("[" + filtro + "]: " + tareas.get(filtro));
                            } else {
                                System.out.println("No existe la categoria '" + filtro + "'.");
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intentalo de nuevo.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}