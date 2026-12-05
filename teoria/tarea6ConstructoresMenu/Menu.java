import java.util.Scanner;

/**
 * Nombre:      Menu.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Muestra el menu del sistema bancario y hace lo que pide cada opcion.
 * Fecha:       05/12/2026
 */

class Menu {

    // Muestra las opciones del menu
    public static void mostrar() {
        System.out.println();
        System.out.println("====== SISTEMA BANCARIO ======");
        System.out.println("1. Crear cuenta");
        System.out.println("2. Consultar cuenta");
        System.out.println("3. Depositar dinero");
        System.out.println("4. Retirar dinero");
        System.out.println("5. Salir");
        System.out.println("==============================");
    }

    // Lee la opcion que escribe el usuario
    public static int leerOpcion(Scanner entrada) {
        System.out.print("Selecciona una opcion: ");
        return entrada.nextInt();
    }

    // Pide los datos y crea la cuenta con el constructor que recibe todos los atributos
    public static Cuenta opcionCrear(Scanner entrada) {
        // Se limpia el enter que quedo al leer la opcion
        entrada.nextLine();
        System.out.print("Nombre del titular: ");
        String titular = entrada.nextLine();
        System.out.print("Numero de cuenta: ");
        int noCuenta = entrada.nextInt();
        System.out.print("Saldo inicial: ");
        double saldo = entrada.nextDouble();
        entrada.nextLine();
        System.out.print("Fecha de creacion (dd/mm/aaaa): ");
        String fecha = entrada.nextLine();
        System.out.print("Tipo de cuenta (1 = Ahorro, 2 = Cheques, 3 = Nomina): ");
        int opcionTipo = entrada.nextInt();

        char tipo;
        switch (opcionTipo) {
            case 2:
                tipo = 'C';
                break;
            case 3:
                tipo = 'N';
                break;
            default:
                tipo = 'A';
        }
        if (opcionTipo < 1 || opcionTipo > 3) {
            System.out.println("Ese tipo no existe, la cuenta queda como Ahorro");
        }
        if (saldo < 0) {
            System.out.println("El saldo no puede ser negativo, la cuenta empieza en 0");
        }

        Cuenta nueva = new Cuenta(titular, saldo, fecha, tipo, noCuenta);
        System.out.println("Cuenta creada");
        return nueva;
    }

    // Muestra el titular, el saldo y el numero de cuenta
    public static void opcionConsultar(Cuenta cuenta) {
        if (cuenta == null) {
            System.out.println("Todavia no hay una cuenta, primero crea una con la opcion 1");
        } else {
            System.out.println("Titular: " + cuenta.getTitular());
            System.out.println("Saldo: " + cuenta.getSaldo());
            System.out.println("No. de cuenta: " + cuenta.getNoCuenta());
        }
    }

    // Pide la cantidad y la deposita en la cuenta
    public static void opcionDepositar(Scanner entrada, Cuenta cuenta) {
        if (cuenta == null) {
            System.out.println("Todavia no hay una cuenta, primero crea una con la opcion 1");
        } else {
            System.out.print("Cantidad a depositar: ");
            double cantidad = entrada.nextDouble();
            System.out.println(cuenta.depositar(cantidad));
        }
    }

    // Pide la cantidad y la retira de la cuenta
    public static void opcionRetirar(Scanner entrada, Cuenta cuenta) {
        if (cuenta == null) {
            System.out.println("Todavia no hay una cuenta, primero crea una con la opcion 1");
        } else {
            System.out.print("Cantidad a retirar: ");
            double cantidad = entrada.nextDouble();
            System.out.println(cuenta.retirar(cantidad));
        }
    }
}
