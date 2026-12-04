package app;

import java.util.Scanner;
import app.view.Menu;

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

        do {
            Menu.mostrar();
            opcion = Menu.leerOpcion(entrada);

            switch (opcion) {

                case 1:
                    //Ejecutar opción 1.
                    break;

                case 2:
                    //Ejecutar opción 2.
                    break;

                case 3:
                    //Ejecutar opción 3.
                    break;

                case 0:
                    //Mensaje de salida.
                    break;

                default:
                    //Mensaje de opción no soportada o no válida.
            }

            if (opcion != 0) {
                Menu.pausar(entrada);
            }

        } while (opcion != 0);

        entrada.close(); //Se cierra el scanner.
    }
}
