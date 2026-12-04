package app;

import java.util.Scanner;
import app.view.Menu;
import util.Function;

/**
 * Nombre:      Main.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Inicia la app y ejecuta la funcion que elige el usuario.
 * Fecha:       04/12/2026
 **/
public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int opcion;
        // Objeto para usar las funciones de la practica 2
        Function funciones = new Function();
        int numero;
        int primero;
        int segundo;

        do {
            Menu.mostrar();
            opcion = Menu.leerOpcion(entrada);

            switch (opcion) {

                case 1:
                    // Se pide un numero y se dice si es primo
                    System.out.print("Escribe un numero: ");
                    numero = entrada.nextInt();
                    if (funciones.isPrime(numero)) {
                        System.out.println("El " + numero + " es primo");
                    } else {
                        System.out.println("El " + numero + " no es primo");
                    }
                    break;

                case 2:
                    // Se pide un numero y se muestra su factorial
                    System.out.print("Escribe un numero: ");
                    numero = entrada.nextInt();
                    // Los negativos no tienen factorial y despues del 20
                    // el resultado ya no cabe en un long
                    if (numero < 0) {
                        System.out.println("No existe el factorial de un numero negativo");
                    } else {
                        if (numero > 20) {
                            System.out.println("El factorial de " + numero + " es demasiado grande");
                        } else {
                            System.out.println("El factorial de " + numero + " es "
                                    + funciones.factorial(numero));
                        }
                    }
                    break;

                case 3:
                    // Se piden dos numeros y se muestra su maximo comun divisor
                    System.out.print("Escribe el primer numero: ");
                    primero = entrada.nextInt();
                    System.out.print("Escribe el segundo numero: ");
                    segundo = entrada.nextInt();
                    // Si los dos son 0 no hay maximo comun divisor
                    if (primero == 0 && segundo == 0) {
                        System.out.println("El maximo comun divisor de 0 y 0 no existe");
                    } else {
                        System.out.println("El maximo comun divisor de " + primero + " y " + segundo
                                + " es " + funciones.gcd(primero, segundo));
                    }
                    break;

                case 0:
                    System.out.println("Gracias por usar el menu de funciones, hasta luego");
                    break;

                default:
                    System.out.println("La opcion " + opcion + " no existe, elige una del menu");
            }

            if (opcion != 0) {
                Menu.pausar(entrada);
            }

        } while (opcion != 0);

        entrada.close(); //Se cierra el scanner.
    }
}
