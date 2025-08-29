/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;
import java.util.Scanner;
/**
 *
 * @author eduli
 */
public class Mavenproject1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    exclusionMutua();
                    break;
                case 2:
                    interbloqueo();
                    break;
                case 3:
                    inanicion();
                    break;
                case 4:
                    System.out.println("Gracias por usar el programa. Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion no valida. Por favor, intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n--- Bienvenido al Programa de Sistemas Operativos ---");
        System.out.println("1. Exclusion Mutua");
        System.out.println("2. Interbloqueo");
        System.out.println("3. Inanicion");
        System.out.println("4. Salir");
        System.out.print("Por favor, seleccione una opcion: ");
    }

    public static void exclusionMutua() {
        // Función vacía para implementar más tarde
        System.out.println("Has seleccionado Exclusión Mutua.");
    }

    public static void interbloqueo() {
        // Función vacía para implementar más tarde
        System.out.println("Has seleccionado Interbloqueo.");
    }

    public static void inanicion() {
        // Función vacía para implementar más tarde
        System.out.println("Has seleccionado Inanición.");
    }
}