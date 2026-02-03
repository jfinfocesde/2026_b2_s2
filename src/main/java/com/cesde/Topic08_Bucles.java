package com.cesde;

/**
 * TEMA 8: Bucles e iteración
 * 
 * Permiten ejecutar un bloque de código repetidamente.
 */
public class Topic08_Bucles {

    public static void explicar() {
        System.out.println("--- TEMA 8: BUCLES ---");

        // 1. FOR (Iteraciones definidas)
        System.out.println("Bucle FOR (1 a 5):");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. WHILE (Mientras condición sea true)
        System.out.println("\nBucle WHILE (Cuenta regresiva):");
        int contador = 3;
        while (contador > 0) {
            System.out.println("Faltan: " + contador);
            contador--; // ¡Importante no olvidar esto o será infinito!
        }

        // 3. DO-WHILE (Garantiza al menos una ejecución)
        System.out.println("\nBucle DO-WHILE:");
        int num = 10;
        do {
            System.out.println("Este mensaje sale aunque num(10) no sea < 5");
        } while (num < 5); // La condición es falsa, pero ya se ejecutó una vez

        // 4. Bucles Anidados (Nested Loops)
        System.out.println("\nBucles Anidados (Tabla de multiplicar simple):");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Tabla del " + i + ": ");
            for (int j = 1; j <= 5; j++) {
                System.out.print((i * j) + " ");
            }
            System.out.println(); // Salto al terminar la fila interna
        }

        // 5. Break y Continue
        System.out.println("\nControl de bucle (Break/Continue):");
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                continue; // Salta los pares (no imprime abajo)
            }
            if (i > 7) {
                break; // Se sale del bucle si pasa de 7
            }
            System.out.print(i + " "); // Solo impares menores o iguales a 7
        }
        System.out.println();

        System.out.println("--------------------------------\n");
    }
}
