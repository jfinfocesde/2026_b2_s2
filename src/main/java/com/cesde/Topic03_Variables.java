package com.cesde;

/**
 * TEMA 3: Variables y Constantes
 * 
 * Una variable es un espacio en memoria para guardar datos.
 * Una constante es similar, pero su valor no puede cambiar una vez asignado.
 */
public class Topic03_Variables {

    public static void explicar() {
        System.out.println("--- TEMA 3: VARIABLES Y CONSTANTES ---");

        // Declaración e inicialización
        int edad; // Declaración
        edad = 25; // Inicialización

        int puntos = 100; // Declaración e inicialización en una línea

        System.out.println("Valor inicial de puntos: " + puntos);

        puntos = 200; // Asignación de nuevo valor (Variable)
        System.out.println("Valor modificado de puntos: " + puntos);

        // Inferencia de tipos (Java 10+)
        var mensaje = "Hola con var"; // El compilador deduce que es String
        System.out.println(mensaje);

        // Constantes (final)
        // Se usa la palabra reservada 'final'. Por convención, usamos MAYÚSCULAS.
        final double PI = 3.14159;
        final int MAX_VIDAS = 3;

        System.out.println("El valor de PI es constante: " + PI);

        // PI = 3.14; // Esto daría error de compilación: cannot assign a value to final
        // variable PI

        System.out.println("--------------------------------\n");
    }
}
