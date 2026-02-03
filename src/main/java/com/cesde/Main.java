package com.cesde;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        System.out.println("===========================================");
        System.out.println("   TUTORIAL DE LÓGICA DE PROGRAMACIÓN JAVA ");
        System.out.println("===========================================");

        while (opcion != 0) {
            mostrarMenu();
            System.out.print("\nSeleccione un tema (0 para salir): ");

            try {
                // Leemos como string y convertimos para evitar problemas con el buffer
                String entrada = scanner.nextLine();
                opcion = Integer.parseInt(entrada);

                switch (opcion) {
                    case 0:
                        System.out.println("Saliendo del tutorial. ¡Hasta luego!");
                        break;
                    case 1:
                        Topic01_Sintaxis.explicar();
                        break;
                    case 2:
                        Topic02_TiposDatos.explicar();
                        break;
                    case 3:
                        Topic03_Variables.explicar();
                        break;
                    case 4:
                        Topic04_Operadores.explicar();
                        break;
                    case 5:
                        Topic05_EntradaSalida.explicar();
                        break;
                    case 6:
                        Topic06_Math.explicar();
                        break;
                    case 7:
                        Topic07_ControlFlujo.explicar();
                        break;
                    case 8:
                        Topic08_Bucles.explicar();
                        break;
                    case 9:
                        Topic09_Strings.explicar();
                        break;
                    case 10:
                        Topic10_Arrays.explicar();
                        break;
                    case 11:
                        Topic11_Metodos.explicar();
                        break;
                    case 12:
                        Topic12_Parametros.explicar();
                        break;
                    case 13:
                        Topic13_Scope.explicar();
                        break;
                    case 14:
                        Topic14_Recursividad.explicar();
                        break;
                    case 15:
                        Topic15_Excepciones.explicar();
                        break;
                    case 16:
                        Topic16_Archivos.explicar();
                        break;
                    default:
                        System.out.println("Opción no válida. Intente del 1 al 16.");
                }

                if (opcion != 0) {
                    System.out.println("Presione ENTER para continuar...");
                    scanner.nextLine(); // Pausa
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un número válido.");
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- LISTA DE TEMAS ---");
        System.out.println("1. Sintaxis Básica");
        System.out.println("2. Tipos de Datos");
        System.out.println("3. Variables y Constantes");
        System.out.println("4. Operadores");
        System.out.println("5. Entrada y Salida");
        System.out.println("6. Librería Math");
        System.out.println("7. Control de Flujo (If/Switch)");
        System.out.println("8. Bucles (For/While)");
        System.out.println("9. Strings (Cadenas)");
        System.out.println("10. Arrays (Arreglos)");
        System.out.println("11. Métodos Estáticos (Funciones)");
        System.out.println("12. Parámetros y Retorno");
        System.out.println("13. Scope (Ámbito)");
        System.out.println("14. Recursividad");
        System.out.println("15. Manejo de Excepciones");
        System.out.println("16. Archivos (Lectura/Escritura)");
        System.out.println("0. SALIR");
    }
}