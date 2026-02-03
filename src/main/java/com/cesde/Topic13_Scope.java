package com.cesde;

/**
 * TEMA 13: Ámbito de las variables (Scope)
 * 
 * El scope define dónde "vive" y es accesible una variable.
 * Variables locales: Dentro de un método o bloque.
 * Variables estáticas (de clase): Accesibles en toda la clase (o fuera si son
 * públicas).
 */
public class Topic13_Scope {

    // Variable estática (Global a la clase)
    static int variableGlobal = 100;

    public static void explicar() {
        System.out.println("--- TEMA 13: SCOPE (ÁMBITO) ---");

        System.out.println("Variable global inicial: " + variableGlobal);

        // Variable local
        int variableLocal = 10;
        System.out.println("Variable local en main: " + variableLocal);

        cambiarValores();

        System.out.println("Variable global después de llamar función: " + variableGlobal);
        // System.out.println(otraVariableLocal); // Error: No existe aquí

        {
            // Bloque de código independiente
            int variableDeBloque = 999;
            System.out.println("Dentro del bloque: " + variableDeBloque);
        }
        // System.out.println(variableDeBloque); // Error: Murió al cerrar el bloque

        System.out.println("--------------------------------\n");
    }

    public static void cambiarValores() {
        variableGlobal = 200; // Puedo acceder a la global

        int otraVariableLocal = 50; // Sólo existe en este método
        System.out.println("Local en cambiarValores: " + otraVariableLocal);
    }
}
