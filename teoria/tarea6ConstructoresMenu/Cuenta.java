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

    public void imprimirInfo() {
        System.out.println("No. de cuenta: " + noCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Tipo: " + tipo);
        System.out.println("Fecha de creacion: " + fechaCreacion);
    }

    // Solo deposita si la cantidad es positiva
    public String depositar(double cantidad) {
        if (cantidad <= 0) {
            return "La cantidad a depositar debe ser mayor a 0";
        } else {
            saldo = saldo + cantidad;
            return "Deposito exitoso, tu saldo es " + saldo;
        }
    }

    // Solo retira si la cantidad es positiva y hay saldo suficiente
    public String retirar(double cantidad) {
        if (cantidad <= 0) {
            return "La cantidad a retirar debe ser mayor a 0";
        } else {
            if (cantidad > saldo) {
                return "Saldo insuficiente, solo tienes " + saldo;
            } else {
                saldo = saldo - cantidad;
                return "Retiro exitoso, tu saldo es " + saldo;
            }
        }
    }

    // getters
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public char getTipo() {
        return tipo;
    }

    public int getNoCuenta() {
        return noCuenta;
    }

    // setters
    public void setTitular(String t) {
        titular = t;
    }

    // El saldo solo cambia si no es negativo
    public void setSaldo(double s) {
        if (s >= 0) {
            saldo = s;
        }
    }

    public void setFechaCreacion(String f) {
        fechaCreacion = f;
    }

    public void setTipo(char tp) {
        tipo = tp;
    }

    public void setNoCuenta(int n) {
        noCuenta = n;
    }
}
