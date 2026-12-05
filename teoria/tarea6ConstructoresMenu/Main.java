import java.util.Scanner;

/**
 * Nombre:      Main.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Prueba los cuatro constructores de Cuenta e inicia el menu del sistema bancario.
 * Fecha:       05/12/2026
 */

class Main {
    public static void main(String[] args) {
        // Pruebas: una cuenta con cada constructor
        Cuenta cuenta1 = new Cuenta();
        Cuenta cuenta2 = new Cuenta("Ana Lopez");
        Cuenta cuenta3 = new Cuenta("Luis Hernandez", 1500.0, "15/03/2020", 'C', 1003);
        Cuenta cuenta4 = new Cuenta("Maria Perez", 1004);

        System.out.println("Cuenta 1 (sin datos)");
        cuenta1.imprimirInfo();
        System.out.println();

        System.out.println("Cuenta 2 (solo con el titular)");
        cuenta2.imprimirInfo();
        System.out.println();

        System.out.println("Cuenta 3 (con todos los atributos)");
        cuenta3.imprimirInfo();
        System.out.println();

        System.out.println("Cuenta 4 (con el titular y el numero de cuenta)");
        cuenta4.imprimirInfo();

        // Menu del sistema bancario
        Scanner entrada = new Scanner(System.in);
        Cuenta cuenta = null;   // la cuenta que se maneja desde el menu
        int opcion;

        do {
            Menu.mostrar();
            opcion = Menu.leerOpcion(entrada);

            switch (opcion) {
                case 1:
                    cuenta = Menu.opcionCrear(entrada);
                    break;
                case 2:
                    Menu.opcionConsultar(cuenta);
                    break;
                case 3:
                    Menu.opcionDepositar(entrada, cuenta);
                    break;
                case 4:
                    Menu.opcionRetirar(entrada, cuenta);
                    break;
                case 5:
                    System.out.println("Gracias por usar el sistema bancario, hasta luego");
                    break;
                default:
                    System.out.println("La opcion " + opcion + " no existe, elige una del 1 al 5");
            }
        } while (opcion != 5);
    }
}
