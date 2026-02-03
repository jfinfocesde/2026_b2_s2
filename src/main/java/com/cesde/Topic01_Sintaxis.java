package com.cesde;

/**
 * TEMA 1: Sintaxis básica y estructura de un programa Java
 * 
 * En Java, todo el código debe estar dentro de una clase.
 * Aunque nos enfoquemos en lógica procedural, necesitamos la "cáscara" de la
 * clase.
 * 
 * Puntos clave:
 * 1. El nombre del archivo debe coincidir con el nombre de la clase
 * (Topic01_Sintaxis).
 * 2. Java es sensible a mayúsculas y minúsculas (Case Sensitive).
 * 3. El punto de entrada de un programa es el método: public static void
 * main(String[] args).
 * 4. Las sentencias terminan con punto y coma (;).
 * 5. Los bloques de código se agrupan con llaves { }.
 */
public class Topic01_Sintaxis {

    // Método estático que ejecutaremos desde el Main principal para ver el ejemplo
    public static void explicar() {
        System.out.println("--- TEMA 1: SINTAXIS BÁSICA ---");

        // Esto es un comentario de una sola línea

        /*
         * Esto es un comentario
         * de múltiples líneas
         */

        System.out.println("Hola, Java!"); // Imprime texto en consola y salta de línea
        System.out.print("Esto se imprime "); // Imprime sin salto de línea
        System.out.print("en la misma línea.\n"); // \n fuerza un salto de línea

        System.out.println("La estructura básica es:");
        System.out.println("public class NombreClase {");
        System.out.println("    public static void main(String[] args) {");
        System.out.println("        // Código aquí");
        System.out.println("    }");
        System.out.println("}");

        System.out.println("--------------------------------\n");
    }
}
