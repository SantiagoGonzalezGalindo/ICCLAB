/**
 * Nombre:      Main.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Prueba los metodos de Cuenta e inicia el menu del sistema bancario.
 * Fecha:       10/12/2026
 */

class Main {
    public static void main(String[] args) {
        // 1. Se crea la cuenta con el constructor que recibe todos los atributos
        Cuenta cuenta = new Cuenta("Luis Hernandez", 1500.0, "15/03/2020", 'C', 1003);

        // 2. Datos iniciales
        System.out.println("Datos iniciales de la cuenta");
        cuenta.imprimirInfo();
        System.out.println();

        // 3. Getters
        System.out.println("getTitular(): " + cuenta.getTitular());
        System.out.println("getSaldo(): " + cuenta.getSaldo());

        // 4. Setter del titular
        cuenta.setTitular("Luis Hernandez Ruiz");
        System.out.println("Titular despues de setTitular(): " + cuenta.getTitular());
        System.out.println();

        // 5. Deposito con la primera version de depositar
        System.out.println("depositar(500.0) regresa: " + cuenta.depositar(500.0));
        System.out.println("Saldo: " + cuenta.getSaldo());

        // 6. Deposito con la segunda version de depositar
        System.out.println("depositar(250.0, \"Ahorro\") regresa: " + cuenta.depositar(250.0, "Ahorro"));
        System.out.println("Saldo: " + cuenta.getSaldo());
        System.out.println();

        // 7. Retiro valido
        System.out.println("retirar(300.0) regresa: " + cuenta.retirar(300.0));
        System.out.println("Saldo: " + cuenta.getSaldo());

        // 8. Retiro mayor al saldo, el saldo no debe cambiar
        System.out.println("retirar(10000.0) regresa: " + cuenta.retirar(10000.0));
        System.out.println("Saldo: " + cuenta.getSaldo());
        System.out.println();

        // 9. Depositos con cantidad negativa y con 0, el saldo no debe cambiar
        System.out.println("depositar(-100.0) regresa: " + cuenta.depositar(-100.0));
        System.out.println("depositar(0.0) regresa: " + cuenta.depositar(0.0));
        System.out.println("Saldo: " + cuenta.getSaldo());
        System.out.println();

        // 10. tieneSaldoSuficiente con una cantidad que alcanza y otra que no
        System.out.println("tieneSaldoSuficiente(1000.0) regresa: " + cuenta.tieneSaldoSuficiente(1000.0));
        System.out.println("tieneSaldoSuficiente(5000.0) regresa: " + cuenta.tieneSaldoSuficiente(5000.0));
        System.out.println();

        // 11. Datos finales para ver los cambios
        System.out.println("Datos finales de la cuenta");
        cuenta.imprimirInfo();

        // Menu del sistema bancario
        Menu menu = new Menu();
        menu.ejecutar();
    }
}
