package com.cesde;

/**
 * TEMA 12: Paso de parámetros y retorno de valores
 * 
 * Los métodos son más poderosos cuando pueden recibir datos y devolver
 * resultados.
 */
public class Topic12_Parametros {

    public static void explicar() {
        System.out.println("--- TEMA 12: PARÁMETROS Y RETORNO ---");

        // 1. Múltiples parámetros de tipos primitivos
        double precioBase = 100.0;
        double impuesto = 0.19;

        double total = calcularTotal(precioBase, impuesto);
        System.out.println("Precio: " + precioBase + " + IVA(" + (impuesto * 100) + "%): " + total);

        // 2. Parámetros de diferentes tipos
        imprimirDatosPersona("Ana", 28);

        // 3. Paso de Arrays como parámetro
        int[] misNumeros = { 2, 4, 6, 8 };
        int suma = sumarArray(misNumeros);
        System.out.println("La suma del array {2,4,6,8} es: " + suma);

        // 4. Retorno de booleanos (útil para validaciones)
        int edadUsuario = 15;
        if (esMayorDeEdad(edadUsuario)) {
            System.out.println("Acceso concedido.");
        } else {
            System.out.println("Acceso denegado. Eres menor de edad.");
        }

        // 5. Método que retorna un Array
        // Generar los primeros 5 números pares
        int[] pares = generarPares(5);
        System.out.print("Primeros 5 pares generados: ");
        for (int p : pares)
            System.out.print(p + " ");
        System.out.println();

        System.out.println("--------------------------------\n");
    }

    // Método que recibe dos doubles y retorna un double
    public static double calcularTotal(double subtotal, double iva) {
        double montoIva = subtotal * iva;
        return subtotal + montoIva;
    }

    // Método que recibe String e int (void)
    public static void imprimirDatosPersona(String nombre, int edad) {
        System.out.println(">> Ficha: Nombre=" + nombre + ", Edad=" + edad);
    }

    // Método que recibe un array y retorna un int
    public static int sumarArray(int[] numeros) {
        int acumulador = 0;
        for (int n : numeros) {
            acumulador += n;
        }
        return acumulador;
    }

    // Método de validación boolean
    public static boolean esMayorDeEdad(int edad) {
        // Retorna true si edad >= 18 directamente
        return edad >= 18;
    }

    // Método que crea y retorna un array
    public static int[] generarPares(int cantidad) {
        int[] resultado = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = (i + 1) * 2;
        }
        return resultado;
    }
}
