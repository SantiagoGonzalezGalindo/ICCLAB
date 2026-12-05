import java.util.Scanner;

/**
 * Nombre:      Main.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Prueba los constructores del proyecto e inicia el menu del hotel.
 * Fecha:       05/12/2026
 */

class Main {
    public static void main(String[] args) {
        // Pruebas: una habitacion con cada constructor
        Habitacion habitacion1 = new Habitacion();
        Habitacion habitacion2 = new Habitacion(201);
        Habitacion habitacion3 = new Habitacion(202, 'D', 950.0);
        Habitacion habitacion4 = new Habitacion(203, 'U');

        System.out.println("Habitacion 1 (sin datos)");
        habitacion1.imprimirInfo();
        System.out.println();

        System.out.println("Habitacion 2 (solo con el numero)");
        habitacion2.imprimirInfo();
        System.out.println();

        System.out.println("Habitacion 3 (con numero, tipo y precio)");
        habitacion3.imprimirInfo();
        System.out.println();

        System.out.println("Habitacion 4 (con numero y tipo, el precio sale del tipo)");
        habitacion4.imprimirInfo();
        System.out.println();

        // Pruebas: un huesped con cada constructor
        Huesped huesped1 = new Huesped();
        Huesped huesped2 = new Huesped("Ana Lopez");
        Huesped huesped3 = new Huesped("Luis Hernandez", "5512345678");

        System.out.println("Huesped 1 (sin datos)");
        huesped1.imprimirInfo();
        System.out.println();

        System.out.println("Huesped 2 (solo con el nombre)");
        huesped2.imprimirInfo();
        System.out.println();

        System.out.println("Huesped 3 (con todos los datos)");
        huesped3.imprimirInfo();

        // Menu del hotel
        Scanner entrada = new Scanner(System.in);
        Hotel hotel = new Hotel("HOTEL CENTRAL");
        int opcion;

        do {
            Menu.mostrar(hotel);
            opcion = Menu.leerOpcion(entrada);

            switch (opcion) {
                case 1:
                    hotel.mostrarHabitaciones();
                    break;
                case 2:
                    System.out.println("Hay " + hotel.contarLibres() + " habitaciones libres");
                    break;
                case 3:
                    Menu.opcionConsultar(entrada, hotel);
                    break;
                case 4:
                    Menu.opcionLlegada(entrada, hotel);
                    break;
                case 5:
                    Menu.opcionSalida(entrada, hotel);
                    break;
                case 6:
                    System.out.println("Gracias por usar el sistema del hotel, hasta luego");
                    break;
                default:
                    System.out.println("La opcion " + opcion + " no existe, elige una del 1 al 6");
            }
        } while (opcion != 6);
    }
}
