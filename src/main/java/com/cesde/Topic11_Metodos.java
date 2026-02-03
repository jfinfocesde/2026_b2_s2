package com.cesde;

/**
 * TEMA 11: Métodos estáticos (Funciones)
 * 
 * Un método es una porción de código que realiza una tarea específica.
 * Ayudan a dividir un programa complejo en partes más pequeñas y manejables.
 * 
 * Partes de un método:
 * [Modificador] [static] [Tipo Retorno] [Nombre]( [Parámetros] ) {
 * // Cuerpo
 * }
 */
public class Topic11_Metodos {

    public static void explicar() {
        System.out.println("--- TEMA 11: MÉTODOS ESTÁTICOS ---");

        System.out.println("1. Llamada simple:");
        saludar();

        System.out.println("2. Reutilización:");
        imprimirSeparador();
        saludar();
        imprimirSeparador();

        System.out.println("3. Organización:");
        System.out.println("El código principal (main) queda más limpio si delegamos lógica a métodos.");

        System.out.println("--------------------------------\n");
    }

    // Definición de un método void (sin retorno) y sin parámetros
    public static void saludar() {
        System.out.println("   ¡Hola desde el método saludar!");
    }

    public static void imprimirSeparador() {
        System.out.println("   .......................");
    }
}
