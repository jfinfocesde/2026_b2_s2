package com.cesde;

/**
 * TEMA 14: Recursividad básica
 * 
 * Un método recursivo es aquel que se llama a sí mismo.
 * Debe tener siempre una "condición base" para detenerse y no causar un bucle
 * infinito (StackOverflow).
 */
public class Topic14_Recursividad {

    public static void explicar() {
        System.out.println("--- TEMA 14: RECURSIVIDAD ---");

        int numero = 5;

        // Ejemplo clásico: Factorial
        // 5! = 5 * 4 * 3 * 2 * 1 = 120
        long resultado = factorial(numero);

        System.out.println("El factorial de " + numero + " es: " + resultado);

        // Ejemplo: Cuenta regresiva
        System.out.println("Cuenta regresiva:");
        cuentaRegresiva(5);

        System.out.println("--------------------------------\n");
    }

    public static long factorial(int n) {
        // Caso Base: Factorial de 0 o 1 es 1
        if (n <= 1) {
            return 1;
        }
        // Llamada Recursiva
        return n * factorial(n - 1);
    }

    public static void cuentaRegresiva(int n) {
        if (n < 0)
            return; // Caso base

        System.out.print(n + " ");
        cuentaRegresiva(n - 1);

        if (n == 0)
            System.out.println(); // Salto de línea al final
    }
}
