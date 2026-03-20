package parte2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio1 {

    public static void main(String[] args) {
        // Crear lista original del 1 al 10
        List<Integer> listaOriginal = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            listaOriginal.add(i);
        }

        // Crear copia y mezclarla aleatoriamente
        List<Integer> listaMezclada = new ArrayList<>(listaOriginal);
        Collections.shuffle(listaMezclada);

        System.out.println("Lista original: " + listaOriginal);
        System.out.println("Lista mezclada: " + listaMezclada);
    }
}