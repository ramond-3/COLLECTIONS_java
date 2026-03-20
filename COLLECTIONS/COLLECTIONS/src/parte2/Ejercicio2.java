package parte2;

import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;

public class Ejercicio2 {

    public static void main(String[] args) {
        // LinkedHashSet: no permite duplicados y mantiene el orden de insercion
        Set<Integer> numeros = new LinkedHashSet<>();
        Random random = new Random();

        while (numeros.size() < 10) {
            int numero = random.nextInt(20) + 1; // rango 1-20
            numeros.add(numero); // si ya existe, no lo agrega
        }

        System.out.println("10 numeros enteros aleatorios distintos (rango 1-20):");
        System.out.println(numeros);
    }
}