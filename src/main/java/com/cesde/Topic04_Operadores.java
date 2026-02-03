package com.cesde;

/**
 * TEMA 4: Operadores
 * 
 * Permiten realizar cálculos y lógica.
 */
public class Topic04_Operadores {

    public static void explicar() {
        System.out.println("--- TEMA 4: OPERADORES ---");

        int a = 10;
        int b = 3;

        // 1. Aritméticos
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División (entera): " + (a / b)); // 10 / 3 = 3
        System.out.println("Módulo (residuo): " + (a % b)); // 10 % 3 = 1

        // 2. Asignación
        int x = 5;
        x += 2; // x = x + 2 (7)
        System.out.println("Asignación compuesta (+=): " + x);

        // Incremental / Decremental
        x++; // x = 8
        System.out.println("Incremento (++): " + x);

        // 3. Relacionales (Devuelven boolean)
        System.out.println("10 > 3: " + (a > b));
        System.out.println("10 == 3: " + (a == b));
        System.out.println("10 != 3: " + (a != b));

        // 4. Lógicos (&&, ||, !)
        boolean mayorDeEdad = true;
        boolean tieneIdentificacion = false;

        // AND (&&): Ambas deben ser true
        System.out.println("Puede entrar (AND): " + (mayorDeEdad && tieneIdentificacion));

        // OR (||): Al menos una debe ser true
        System.out.println("Puede entrar (OR): " + (mayorDeEdad || tieneIdentificacion));

        // NOT (!): Invierte el valor
        System.out.println("Invertido (!): " + (!tieneIdentificacion));

        System.out.println("--------------------------------\n");
    }
}
