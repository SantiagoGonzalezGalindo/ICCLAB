import java.util.Scanner;

/**
 * Nombre:      Menu.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Muestra el menu del hotel y hace lo que pide cada opcion.
 * Fecha:       05/12/2026
 */

class Menu {
    private Scanner entrada;
    private Hotel hotel;

    public Menu(Hotel h) {
        entrada = new Scanner(System.in);
        hotel = h;
    }

    // Muestra las opciones del menu con el nombre del hotel
    private void mostrarMenu() {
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

    // Pide la opcion y la regresa
    private int capturarOpcion() {
        System.out.print("Selecciona una opcion: ");
        return entrada.nextInt();
    }

    // Pide un numero de habitacion y la regresa, o regresa null si no existe
    private Habitacion pedirHabitacion() {
        System.out.print("Numero de habitacion: ");
        int numero = entrada.nextInt();
        Habitacion habitacion = hotel.buscarHabitacion(numero);
        if (habitacion == null) {
            System.out.println("La habitacion " + numero + " no existe");
        }
        return habitacion;
    }

    // Muestra la informacion de una habitacion
    private void consultarHabitacion() {
        Habitacion habitacion = pedirHabitacion();
        if (habitacion != null) {
            habitacion.imprimirInfo();
        }
    }

    // Pide los datos del huesped y registra su llegada
    private void registrarLlegada() {
        Habitacion habitacion = pedirHabitacion();

        // Antes de pedir los datos se revisa que la habitacion exista y este libre
        if (habitacion != null) {
            if (habitacion.estaOcupada()) {
                System.out.println("La habitacion " + habitacion.getNumero() + " ya esta ocupada");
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
                if (hotel.registrarLlegada(habitacion.getNumero(), huesped, noches)) {
                    System.out.println("Habitacion " + habitacion.getNumero() + " asignada a " + nombre
                            + " por " + noches + " noches, total a pagar: " + habitacion.calcularTotal(noches));
                } else {
                    System.out.println("No se pudo registrar, las noches deben ser al menos 1");
                }
            }
        }
    }

    // Calcula lo que se cobra (con o sin descuento) y registra la salida
    private void registrarSalida() {
        Habitacion habitacion = pedirHabitacion();

        if (habitacion != null) {
            if (!habitacion.estaOcupada()) {
                System.out.println("La habitacion " + habitacion.getNumero() + " ya estaba libre");
            } else {
                System.out.print("Tiene descuento? (1 = Si, 2 = No): ");
                int conDescuento = entrada.nextInt();

                // El total se calcula antes de liberar, porque al liberar las noches regresan a 0
                double total;
                if (conDescuento == 1) {
                    System.out.print("Porcentaje de descuento: ");
                    double descuento = entrada.nextDouble();
                    if (descuento < 0 || descuento > 100) {
                        System.out.println("Ese descuento no es valido, se cobra completo");
                    }
                    total = habitacion.calcularTotal(habitacion.getNoches(), descuento);
                } else {
                    total = habitacion.calcularTotal(habitacion.getNoches());
                }
                String nombre = habitacion.getHuesped().getNombre();

                if (hotel.registrarSalida(habitacion.getNumero())) {
                    System.out.println("Salida de " + nombre + " de la habitacion " + habitacion.getNumero()
                            + ", se cobran " + total);
                }
            }
        }
    }

    // Repite el menu hasta que se elige la opcion 6
    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = capturarOpcion();

            switch (opcion) {
                case 1:
                    hotel.mostrarHabitaciones();
                    break;
                case 2:
                    System.out.println("Hay " + hotel.contarLibres() + " habitaciones libres");
                    break;
                case 3:
                    consultarHabitacion();
                    break;
                case 4:
                    registrarLlegada();
                    break;
                case 5:
                    registrarSalida();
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
