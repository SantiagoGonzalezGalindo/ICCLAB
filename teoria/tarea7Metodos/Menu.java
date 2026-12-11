import java.util.Scanner;

/**
 * Nombre:      Menu.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Menu del sistema bancario que usa los metodos de la clase Cuenta.
 * Fecha:       10/12/2026
 */

class Menu {
    private Scanner entrada;
    private Cuenta cuenta;      // es null hasta que se crea una cuenta con la opcion 1

    public Menu() {
        entrada = new Scanner(System.in);
        cuenta = null;
    }

    // Muestra las opciones del menu
    private void mostrarMenu() {
        System.out.println();
        System.out.println("====== SISTEMA BANCARIO ======");
        System.out.println("1. Crear cuenta");
        System.out.println("2. Consultar cuenta");
        System.out.println("3. Depositar dinero");
        System.out.println("4. Retirar dinero");
        System.out.println("5. Salir");
        System.out.println("==============================");
    }

    // Pide la opcion y la regresa
    private int capturarOpcion() {
        System.out.print("Selecciona una opcion: ");
        return entrada.nextInt();
    }

    // Regresa true si ya hay una cuenta, si no avisa al usuario
    private boolean hayCuenta() {
        if (cuenta == null) {
            System.out.println("Todavia no hay una cuenta, primero crea una con la opcion 1");
            return false;
        } else {
            return true;
        }
    }

    // Pide los datos y crea la cuenta con el constructor que recibe todos los atributos
    private void crearCuenta() {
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

        cuenta = new Cuenta(titular, saldo, fecha, tipo, noCuenta);
        System.out.println("Cuenta creada");
    }

    // Muestra los datos de la cuenta con imprimirInfo
    private void consultarCuenta() {
        if (hayCuenta()) {
            cuenta.imprimirInfo();
        }
    }

    // Pide la cantidad y deposita con o sin concepto
    private void realizarDeposito() {
        if (hayCuenta()) {
            System.out.print("Cantidad a depositar: ");
            double cantidad = entrada.nextDouble();
            System.out.print("Quieres agregar un concepto? (1 = Si, 2 = No): ");
            int conConcepto = entrada.nextInt();

            boolean exito;
            if (conConcepto == 1) {
                entrada.nextLine();
                System.out.print("Concepto: ");
                String concepto = entrada.nextLine();
                exito = cuenta.depositar(cantidad, concepto);
            } else {
                exito = cuenta.depositar(cantidad);
            }

            if (exito) {
                System.out.println("Deposito exitoso, tu saldo es " + cuenta.getSaldo());
            } else {
                System.out.println("No se pudo depositar, la cantidad debe ser mayor a 0");
            }
        }
    }

    // Pide la cantidad y la retira de la cuenta
    private void realizarRetiro() {
        if (hayCuenta()) {
            System.out.print("Cantidad a retirar: ");
            double cantidad = entrada.nextDouble();

            if (cuenta.retirar(cantidad)) {
                System.out.println("Retiro exitoso, tu saldo es " + cuenta.getSaldo());
            } else {
                if (cantidad <= 0) {
                    System.out.println("No se pudo retirar, la cantidad debe ser mayor a 0");
                } else {
                    System.out.println("No se pudo retirar, saldo insuficiente, solo tienes " + cuenta.getSaldo());
                }
            }
        }
    }

    // Repite el menu hasta que se elige la opcion 5
    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = capturarOpcion();

            switch (opcion) {
                case 1:
                    crearCuenta();
                    break;
                case 2:
                    consultarCuenta();
                    break;
                case 3:
                    realizarDeposito();
                    break;
                case 4:
                    realizarRetiro();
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
