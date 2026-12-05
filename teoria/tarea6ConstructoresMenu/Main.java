/**
 * Nombre:      Main.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Prueba los cuatro constructores de Cuenta.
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
    }
}
