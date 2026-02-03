package com.cesde;

/**
 * TEMA 6: Librería Math y funciones matemáticas
 * 
 * La clase java.lang.Math contiene métodos estáticos para operaciones
 * matemáticas comunes.
 * No es necesario importarla explícitamente.
 */
public class Topic06_Math {

    public static void explicar() {
        System.out.println("--- TEMA 6: LIBRERÍA MATH ---");

        double a = 9.0;
        double b = 2.0;

        // Potencia
        System.out.println("Potencia (9^2): " + Math.pow(a, b));

        // Raíz cuadrada
        System.out.println("Raíz cuadrada de 9: " + Math.sqrt(a));

        // Valor absoluto
        System.out.println("Valor absoluto de -50: " + Math.abs(-50));

        // Máximo y Mínimo
        System.out.println("Máximo entre 10 y 20: " + Math.max(10, 20));
        System.out.println("Mínimo entre 10 y 20: " + Math.min(10, 20));

        // Redondeo
        System.out.println("Redondeo (round) de 3.6: " + Math.round(3.6)); // 4
        System.out.println("Redondeo hacia arriba (ceil) de 3.1: " + Math.ceil(3.1)); // 4.0
        System.out.println("Redondeo hacia abajo (floor) de 3.9: " + Math.floor(3.9)); // 3.0

        // Aleatorio (0.0 a 1.0)
        double random = Math.random();
        System.out.println("Aleatorio (0.0-1.0): " + random);
        System.out.println("Aleatorio (1-100): " + (int) (random * 100 + 1));

        // Constantes
        System.out.println("Valor de PI: " + Math.PI);
        System.out.println("Valor de E: " + Math.E);

        System.out.println("--------------------------------\n");
    }
}
