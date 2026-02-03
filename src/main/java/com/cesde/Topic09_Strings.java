package com.cesde;

/**
 * TEMA 9: Manipulación de cadenas de texto
 * 
 * String es un objeto, por lo que tiene muchos métodos útiles incorporados.
 */
public class Topic09_Strings {

    public static void explicar() {
        System.out.println("--- TEMA 9: STRINGS Y STRINGBUILDER ---");

        String texto = "  Hola Mundo Java  "; // Con espacios extra

        System.out.println("Original: '" + texto + "'");

        // 1. Limpieza y Búsqueda
        String limpio = texto.trim(); // Quita espacios iniciales y finales
        System.out.println("Trim (sin espacios): '" + limpio + "'");

        System.out.println("Index of 'Mundo': " + limpio.indexOf("Mundo")); // Posición donde empieza
        System.out.println("Last Index of 'o': " + limpio.lastIndexOf("o"));

        System.out.println("Empieza con 'Hola'?: " + limpio.startsWith("Hola"));
        System.out.println("Termina con 'Java'?: " + limpio.endsWith("Java"));

        // 2. Extracción y División
        String[] palabras = limpio.split(" "); // Divide por espacios
        System.out.println("División (split) por espacio:");
        for (String p : palabras) {
            System.out.println(" - " + p);
        }

        // 3. Transformación
        System.out.println("Minúsculas: " + limpio.toLowerCase());
        System.out.println("Mayúsculas: " + limpio.toUpperCase());

        // 4. Comparación Segura
        String a = "hola";
        String b = "HOLA";
        System.out.println("Equals (exacto): " + a.equals(b)); // false
        System.out.println("EqualsIgnoreCase: " + a.equalsIgnoreCase(b)); // true

        // 5. StringBuilder (Eficiencia)
        // Usar cuando vamos a concatenar muchas veces
        System.out.println("\n--- StringBuilder ---");
        StringBuilder sb = new StringBuilder();
        sb.append("Paso 1");
        sb.append(" -> Paso 2");
        sb.append(" -> Paso 3");

        // Insertar en medio
        sb.insert(6, " (Intermedio)");

        System.out.println("Resultado Builder: " + sb.toString());

        System.out.println("--------------------------------\n");
    }
}
