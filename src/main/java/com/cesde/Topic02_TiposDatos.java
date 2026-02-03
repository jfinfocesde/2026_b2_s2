package com.cesde;

/**
 * TEMA 2: Tipos de datos primitivos
 * 
 * Java es un lenguaje de tipado estático, significa que debemos declarar el
 * tipo de dato.
 * Existen 8 tipos primitivos básicos.
 */
public class Topic02_TiposDatos {

    public static void explicar() {
        System.out.println("--- TEMA 2: TIPOS DE DATOS PRIMITIVOS ---");

        // 1. Enteros
        byte numeroMuyPequeno = 127; // 8 bits (-128 a 127)
        short numeroPequeno = 32000; // 16 bits
        int numeroEntero = 2147483647; // 32 bits (El más usado para enteros)
        long numeroLargo = 9223372036854775807L; // 64 bits (Requiere sufijo L)

        // 2. Decimales (Punto flotante)
        float decimalCorto = 3.1416f; // 32 bits (Requiere sufijo f)
        double decimalLargo = 3.14159265359; // 64 bits (El estándar para decimales)

        // 3. Carácter
        char letra = 'A'; // Un solo carácter entre comillas simples
        char codigoAscii = 65; // También acepta el valor numérico ASCII

        // 4. Booleano
        boolean esVerdadero = true;
        boolean esFalso = false;

        System.out.println("Byte: " + numeroMuyPequeno);
        System.out.println("Short: " + numeroPequeno);
        System.out.println("Int: " + numeroEntero);
        System.out.println("Long: " + numeroLargo);
        System.out.println("Float: " + decimalCorto);
        System.out.println("Double: " + decimalLargo);
        System.out.println("Char: " + letra + " (ASCII: " + (int) letra + ")");
        System.out.println("Boolean: " + esVerdadero);

        System.out.println("--------------------------------\n");
    }
}
