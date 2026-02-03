package com.cesde;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * TEMA 16: Lectura y escritura de archivos simple (java.io)
 * 
 * Usamos File, FileWriter y Scanner para operaciones básicas de texto.
 * Es vital manejar las excepciones (try-catch) ya que el disco puede fallar o
 * el archivo no existir.
 */
public class Topic16_Archivos {

    public static void explicar() {
        System.out.println("--- TEMA 16: ARCHIVOS ---");

        String nombreArchivo = "mi_diario_java.txt";
        File archivo = new File(nombreArchivo);

        // 1. Escritura (Sobreescribir vs Anexar)
        System.out.println("Intentando escribir en: " + archivo.getAbsolutePath());

        // try-with-resources (cierra automáticamente) - Introducción avanzada
        // Pero usaremos el try clásico para claridad
        FileWriter escritor = null;
        try {
            // El segundo parámetro 'true' indica modo "append" (agregar al final)
            // Si es 'false' o no se pone, borra el contenido anterior.
            boolean modoAnexar = false;
            escritor = new FileWriter(archivo, modoAnexar);

            escritor.write("Línea 1: Aprendiendo Java.\n");
            escritor.write("Línea 2: Manipulando archivos de texto.\n");
            escritor.write("Línea 3: Fin del registro.\n");

            System.out.println("¡Escritura exitosa!");

        } catch (IOException e) {
            System.out.println("Error crítico al escribir: " + e.getMessage());
        } finally {
            try {
                if (escritor != null)
                    escritor.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el archivo: " + e.getMessage());
            }
        }

        // 2. Lectura (Con validación previa)
        System.out.println("\nIntentando leer el archivo...");

        if (archivo.exists() && archivo.canRead()) {
            try {
                Scanner lector = new Scanner(archivo);

                System.out.println("--- CONTENIDO DEL ARCHIVO ---");
                while (lector.hasNextLine()) {
                    String linea = lector.nextLine();
                    System.out.println(linea);
                }
                System.out.println("--- FIN DEL ARCHIVO ---");

                lector.close();
            } catch (IOException e) {
                System.out.println("Error al leer: " + e.getMessage());
            }
        } else {
            System.out.println("El archivo no existe o no se puede leer.");
        }

        System.out.println("--------------------------------\n");
    }
}
