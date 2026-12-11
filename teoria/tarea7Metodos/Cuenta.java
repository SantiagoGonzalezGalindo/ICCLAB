/**
 * Nombre:      Cuenta.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Cuenta bancaria con getters, setters, metodos de control y sobrecarga de depositar.
 * Fecha:       10/12/2026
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

    // setters (no hay setter para el saldo, solo cambia con depositar y retirar)
    public void setTitular(String t) {
        titular = t;
    }

    public void setFechaCreacion(String f) {
        fechaCreacion = f;
    }

    // Solo se cambia si es uno de los tipos que existen
    public void setTipo(char tp) {
        if (tp == 'A' || tp == 'C' || tp == 'N') {
            tipo = tp;
        }
    }

    // Regresa true si el saldo alcanza para la cantidad, no cambia nada
    public boolean tieneSaldoSuficiente(double cantidad) {
        return saldo >= cantidad;
    }

    // Solo deposita si la cantidad es mayor a 0
    public boolean depositar(double cantidad) {
        if (cantidad > 0) {
            saldo = saldo + cantidad;
            return true;
        } else {
            return false;
        }
    }

    // Igual que el otro depositar, pero tambien muestra el concepto del deposito
    public boolean depositar(double cantidad, String concepto) {
        if (depositar(cantidad)) {
            System.out.println("Deposito por: " + concepto);
            return true;
        } else {
            return false;
        }
    }

    // Solo retira si la cantidad es mayor a 0 y hay saldo suficiente
    public boolean retirar(double cantidad) {
        if (cantidad > 0 && tieneSaldoSuficiente(cantidad)) {
            saldo = saldo - cantidad;
            return true;
        } else {
            return false;
        }
    }

    // Regresa el nombre completo del tipo de cuenta
    private String nombreTipo() {
        switch (tipo) {
            case 'A':
                return "Ahorro";
            case 'C':
                return "Cheques";
            case 'N':
                return "Nomina";
            default:
                return "Sin tipo";
        }
    }

    public void imprimirInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("No. de cuenta: " + noCuenta);
        System.out.println("Fecha de creacion: " + fechaCreacion);
        System.out.println("Tipo: " + nombreTipo());
        System.out.println("Saldo: " + saldo);
    }
}
