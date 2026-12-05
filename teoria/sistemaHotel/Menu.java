import java.util.Scanner;

/**
 * Nombre:      Menu.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Muestra el menu del hotel y hace lo que pide cada opcion.
 * Fecha:       05/12/2026
 */

class Menu {

    // Muestra las opciones del menu con el nombre del hotel
    public static void mostrar(Hotel hotel) {
        System.out.println();
        System.out.println("====== " + hotel.getNombre() + " ======");
        System.out.println("1. Ver todas las habitaciones");
        System.out.println("2. Ver cuantas habitaciones hay libres");
        System.out.println("3. Consultar una habitacion");
        System.out.println("4. Registrar la llegada de un huesped");
        System.out.println("5. Registrar una salida y cobrar");
        System.out.println("6. Salir");
        System.out.println("==============================");
    }

    // Lee la opcion que escribe el usuario
    public static int leerOpcion(Scanner entrada) {
        System.out.print("Selecciona una opcion: ");
        return entrada.nextInt();
    }

    // Pide un numero de habitacion y muestra su informacion
    public static void opcionConsultar(Scanner entrada, Hotel hotel) {
        System.out.print("Numero de habitacion: ");
        int numero = entrada.nextInt();
        Habitacion habitacion = hotel.buscarHabitacion(numero);
        if (habitacion == null) {
            System.out.println("La habitacion " + numero + " no existe");
        } else {
            habitacion.imprimirInfo();
        }
    }

    // Pide la habitacion y los datos del huesped, y registra su llegada
    public static void opcionLlegada(Scanner entrada, Hotel hotel) {
        System.out.print("Numero de habitacion: ");
        int numero = entrada.nextInt();
        Habitacion habitacion = hotel.buscarHabitacion(numero);

        // Antes de pedir los datos se revisa que la habitacion exista y este libre
        if (habitacion == null) {
            System.out.println("La habitacion " + numero + " no existe");
        } else {
            if (habitacion.estaOcupada()) {
                System.out.println("La habitacion " + numero + " ya esta ocupada");
            } else {
                // Se limpia el enter que quedo al leer el numero
                entrada.nextLine();
                System.out.print("Nombre del huesped: ");
                String nombre = entrada.nextLine();
                System.out.print("Telefono: ");
                String telefono = entrada.nextLine();
                System.out.print("Noches: ");
                int noches = entrada.nextInt();

                Huesped huesped = new Huesped(nombre, telefono);
                System.out.println(hotel.registrarLlegada(numero, huesped, noches));
            }
        }
    }

    // Pide la habitacion, registra la salida y muestra lo que se cobra
    public static void opcionSalida(Scanner entrada, Hotel hotel) {
        System.out.print("Numero de habitacion: ");
        int numero = entrada.nextInt();
        System.out.println(hotel.registrarSalida(numero));
    }
}
