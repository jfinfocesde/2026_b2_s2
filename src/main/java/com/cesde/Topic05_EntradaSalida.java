package com.cesde;

import java.util.Scanner;

/**
 * TEMA 5: Gestión de entrada y salida estándar
 * 
 * System.in es la entrada estándar (teclado).
 * Scanner es la clase que nos facilita leer esa entrada.
 */
public class Topic05_EntradaSalida {

    public static void explicar() {
        System.out.println("--- TEMA 5: ENTRADA Y SALIDA ---");

        // Salidas (Output)
        System.out.print("1. Print normal (sin salto). ");
        System.out.println("2. Println (con salto de línea).");

        // %s = string, %d = entero, %.2f = decimal con 2 digitos, \n = salto
        String producto = "Manzana";
        double precio = 1.258;
        System.out.printf("3. Printf (Formato): El producto %s cuesta %.2f dólares.\n", producto, precio);

        // Entradas (Input) - SCANNER
        System.out.println("\n--- DEMOSTRACIÓN DE SCANNER (Simulada) ---");
        System.out.println("Nota: Descomenta el código en Topic05_EntradaSalida.java para probarlo.");

        /*
         * Scanner sc = new Scanner(System.in);
         * 
         * // Lectura de Texto
         * System.out.print("Ingresa tu nombre: ");
         * String nombre = sc.nextLine();
         * 
         * // Lectura de Números
         * System.out.print("Ingresa tu edad: ");
         * int edad = sc.nextInt();
         * 
         * // IMPORTANTE: Limpiar el buffer
         * // Cuando lees un número (nextInt) y luego quieres leer texto (nextLine),
         * // queda un "enter" (\n) pendiente en memoria que se salta la siguiente
         * lectura.
         * // Solución: invocar sc.nextLine() extra después de leer números.
         * sc.nextLine();
         * 
         * System.out.print("Ingresa tu ciudad: ");
         * String ciudad = sc.nextLine(); // Ahora sí funcionará bien
         * 
         * System.out.println("Resumen: " + nombre + " tiene " + edad +
         * " años y vive en " + ciudad);
         */

        System.out.println(" Consejo pro: Cuidado al mezclar nextInt() con nextLine().");
        System.out.println(" Siempre usa un sc.nextLine() extra para limpiar el buffer.");

        System.out.println("--------------------------------\n");
    }
}
