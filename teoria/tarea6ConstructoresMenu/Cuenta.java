/**
 * Nombre:      Cuenta.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Clase que representa una cuenta bancaria con cuatro constructores.
 * Fecha:       05/12/2026
 */

class Cuenta {
    private String titular;
    private double saldo;
    private String fechaCreacion;   // dd/mm/aaaa
    private char tipo;              // A = Ahorro, C = Cheques, N = Nomina
    private int noCuenta;

    // constructor 1: sin datos, todo queda con un valor por omision
    public Cuenta() {
        titular = "Sin titular";
        saldo = 0;
        fechaCreacion = "Sin fecha";
        tipo = 'A';
        noCuenta = 0;
    }

    // constructor 2: solo con el titular
    public Cuenta(String t) {
        titular = t;
        saldo = 0;
        fechaCreacion = "Sin fecha";
        tipo = 'A';
        noCuenta = 0;
    }

    // constructor 3: con todos los atributos
    public Cuenta(String t, double s, String f, char tp, int n) {
        titular = t;
        fechaCreacion = f;
        tipo = tp;
        noCuenta = n;
        // Una cuenta no puede empezar con saldo negativo
        if (s < 0) {
            saldo = 0;
        } else {
            saldo = s;
        }
    }

    // constructor 4: con el titular y el numero de cuenta, el saldo empieza en 100
    public Cuenta(String t, int n) {
        titular = t;
        noCuenta = n;
        saldo = 100.0;
        fechaCreacion = "Sin fecha";
        tipo = 'A';
    }
}
