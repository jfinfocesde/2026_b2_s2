package com.cesde;

/**
 * TEMA 7: Estructuras de control de flujo
 * 
 * Permiten tomar decisiones en el código.
 */
public class Topic07_ControlFlujo {

    public static void explicar() {
        System.out.println("--- TEMA 7: CONTROL DE FLUJO ---");

        int nota = 85;

        // IF - ELSE IF - ELSE
        if (nota >= 90) {
            System.out.println("Calificación: A");
        } else if (nota >= 80) {
            System.out.println("Calificación: B");
        } else if (nota >= 70) {
            System.out.println("Calificación: C");
        } else {
            System.out.println("Reprobado");
        }

        // SWITCH
        // Útil para evaluar una variable contra múltiples casos fijos.
        int diaSemana = 3;
        String nombreDia;

        switch (diaSemana) {
            case 1:
                nombreDia = "Lunes";
                break;
            case 2:
                nombreDia = "Martes";
                break;
            case 3:
                nombreDia = "Miércoles";
                break;
            case 4:
                nombreDia = "Jueves";
                break;
            case 5:
                nombreDia = "Viernes";
                break;
            default:
                nombreDia = "Fin de semana";
                break;
        }
        System.out.println("Hoy es: " + nombreDia);

        // Operador Ternario (Forma corta de if-else)
        // condición ? valor_si_true : valor_si_false
        String estado = (nota >= 60) ? "Aprobado" : "Reprobado";
        System.out.println("Estado final: " + estado);

        System.out.println("--------------------------------\n");
    }
}
