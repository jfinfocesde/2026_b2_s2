package com.cesde;

import java.util.Arrays;

/**
 * TEMA 10: Arreglos unidimensionales y multidimensionales
 * 
 * Los arrays tienen un tamaño fijo una vez creados.
 * Se pueden inicializar con valores directos o especificando el tamaño.
 */
public class Topic10_Arrays {

    public static void explicar() {
        System.out.println("--- TEMA 10: ARRAYS (ARREGLOS) ---");

        // 1. Array Unidimensional

        // Forma A: Declaración e inicialización directa (cuando conocemos los valores)
        int[] numeros = { 10, 50, 20, 40, 30 };

        // Forma B: Declaración con tamaño fijo (valores por defecto 0)
        int[] edades = new int[5]; // Crea 5 espacios vacíos (0)
        edades[0] = 18;
        edades[1] = 25;
        // ... los índices 2, 3 y 4 quedan en 0

        // Acceso por índice
        System.out.println("Primer elemento numeros: " + numeros[0]);
        System.out.println("Segundo elemento edades: " + edades[1]);

        // Ordenamiento (Clase Helper java.util.Arrays)
        System.out.println("Array original: " + Arrays.toString(numeros));
        Arrays.sort(numeros); // Ordena de menor a mayor
        System.out.println("Array ordenado: " + Arrays.toString(numeros));

        // Copia de Arrays (Crear un nuevo array independiente)
        int[] copiaNumeros = Arrays.copyOf(numeros, numeros.length);
        System.out.println("Copia del array: " + Arrays.toString(copiaNumeros));

        // Recorrido y Modificación (For tradicional)
        // Usamos este cuando necesitamos el índice "i" para modificar
        System.out.print("Multiplicando por 2: ");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i] * 2;
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // Recorrido de Lectura (For-Each)
        // Usamos este cuando solo queremos leer valor por valor
        System.out.print("Leyendo con For-Each: ");
        for (int n : numeros) {
            System.out.print("[" + n + "] ");
        }
        System.out.println();

        // 2. Array Multidimensional (Matriz)
        System.out.println("\n--- MATRICES ---");

        // Matriz de 3x3 pre-cargada
        int[][] matriz = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        // Matriz vacía de 2x2
        String[][] tablero = new String[2][2];
        tablero[0][0] = "X";
        tablero[0][1] = "O";
        tablero[1][0] = "O";
        tablero[1][1] = "X";

        System.out.println("Valor en fila 1, columna 2 de matriz: " + matriz[1][2]);

        System.out.println("Imprimiendo matriz numérica:");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[f][c] + "\t");
            }
            System.out.println();
        }

        // Búsqueda simple (ejemplo lógico)
        int buscado = 5;
        boolean encontrado = false;
        for (int n : numeros) {
            if (n == buscado) {
                encontrado = true;
                break;
            }
        }
        System.out.println("¿El número " + buscado + " está en el array modificado? " + encontrado);

        System.out.println("--------------------------------\n");
    }
}
