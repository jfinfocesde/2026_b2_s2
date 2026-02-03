package com.cesde;

/**
 * TEMA 15: Manejo de excepciones básico (try-catch)
 * 
 * Permite manejar errores en tiempo de ejecución para que el programa no se
 * detenga abruptamente.
 */
public class Topic15_Excepciones {

    public static void explicar() {
        System.out.println("--- TEMA 15: EXCEPCIONES (TRY-CATCH) ---");

        try {
            // Código propenso a error
            int divisor = 0;
            int resultado = 10 / divisor; // Esto lanza ArithmeticException
            System.out.println("Resultado: " + resultado); // No se ejecuta

        } catch (ArithmeticException e) {
            // Manejo del error específico
            System.out.println("¡Error! No se puede dividir por cero.");
            System.out.println("Mensaje técnico: " + e.getMessage());

        } catch (Exception e) {
            // Manejo genérico
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());

        } finally {
            // Bloque opcional que SIEMPRE se ejecuta
            System.out.println("Bloque 'finally': Ejecutando limpieza o cierre de recursos.");
        }

        System.out.println("El programa continúa normalmente después del error.");
        System.out.println("--------------------------------\n");
    }
}
