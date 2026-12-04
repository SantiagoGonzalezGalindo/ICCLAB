package app.view;

import java.util.Scanner;

/**
 * Nombre:      Menu.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Muestra el menu de la app y lee la opcion del usuario.
 * Fecha:       04/12/2026
 */
public class Menu {

    /**
     * Primera vista en nuestra aplicación, mostrando un menú con las diferentes
     * funciones que tienen soporte.
     */ 
    public static void mostrar() {

        System.out.println("\n==================================");
        System.out.println("\tMENU DE FUNCIONES");
        System.out.println("==================================");
        System.out.println("1. Saber si un numero es primo");
        System.out.println("2. Factorial de un numero");
        System.out.println("3. Maximo comun divisor");
        System.out.println("0. Salir");
        System.out.println("==================================");
    }

    /**
     * Lectura de la opción ingresada por el usuario.
     *
     */
    public static int leerOpcion(Scanner entrada) {

        System.out.print("Selecciona una opción: ");
        return entrada.nextInt();
    }

    /**
     * Espera una cadena lo que provoca una pausa hasta presionar la tecla ENTER.
     * @param entrada un escaner de lectura previamente creado al iniciar la app.
     */
    public static void pausar(Scanner entrada) {

        System.out.println("\nPresiona ENTER para continuar...");
        entrada.nextLine();
        entrada.nextLine();
    }
}
