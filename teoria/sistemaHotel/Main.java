/**
 * Nombre:      Main.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Prueba los constructores y metodos del proyecto e inicia el menu del hotel.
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
        System.out.println();

        // Pruebas de los metodos de Habitacion
        Habitacion habitacion = new Habitacion(301, 'D');
        System.out.println("getNumero(): " + habitacion.getNumero());
        System.out.println("getPrecioNoche(): " + habitacion.getPrecioNoche());

        habitacion.setPrecioNoche(900.0);
        System.out.println("Precio despues de setPrecioNoche(900.0): " + habitacion.getPrecioNoche());
        habitacion.setPrecioNoche(-50.0);
        System.out.println("Precio despues de setPrecioNoche(-50.0): " + habitacion.getPrecioNoche());
        System.out.println();

        System.out.println("ocupar(huesped3, 2) regresa: " + habitacion.ocupar(huesped3, 2));
        System.out.println("ocupar(huesped2, 1) regresa: " + habitacion.ocupar(huesped2, 1));
        System.out.println("calcularTotal(2) regresa: " + habitacion.calcularTotal(2));
        System.out.println("calcularTotal(2, 10) regresa: " + habitacion.calcularTotal(2, 10));
        habitacion.imprimirInfo();
        System.out.println();

        System.out.println("liberar() regresa: " + habitacion.liberar());
        System.out.println("liberar() otra vez regresa: " + habitacion.liberar());
        System.out.println("ocupar(huesped2, 0) regresa: " + habitacion.ocupar(huesped2, 0));
        habitacion.imprimirInfo();

        // Menu del hotel
        Hotel hotel = new Hotel("HOTEL CENTRAL");
        Menu menu = new Menu(hotel);
        menu.ejecutar();
    }
}
