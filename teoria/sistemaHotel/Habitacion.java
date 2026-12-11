/**
 * Nombre:      Habitacion.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Clase que representa una habitacion del hotel y a su huesped.
 * Fecha:       05/12/2026
 */

class Habitacion {
    private int numero;
    private char tipo;              // S = Sencilla, D = Doble, U = Suite
    private double precioNoche;
    private boolean ocupada;
    private Huesped huesped;        // es null cuando la habitacion esta libre
    private int noches;

    // constructor 1: sin datos, queda como una sencilla libre
    public Habitacion() {
        numero = 0;
        tipo = 'S';
        precioNoche = 500;
        ocupada = false;
        huesped = null;
        noches = 0;
    }

    // constructor 2: solo con el numero, queda como sencilla
    public Habitacion(int n) {
        numero = n;
        tipo = 'S';
        precioNoche = 500;
        ocupada = false;
        huesped = null;
        noches = 0;
    }

    // constructor 3: con el numero, el tipo y el precio por noche
    public Habitacion(int n, char t, double p) {
        numero = n;
        tipo = t;
        ocupada = false;
        huesped = null;
        noches = 0;
        // El precio no puede ser negativo
        if (p < 0) {
            precioNoche = 0;
        } else {
            precioNoche = p;
        }
    }

    // constructor 4: con el numero y el tipo, el precio se pone solo segun el tipo
    public Habitacion(int n, char t) {
        numero = n;
        tipo = t;
        ocupada = false;
        huesped = null;
        noches = 0;
        switch (t) {
            case 'D':
                precioNoche = 800;
                break;
            case 'U':
                precioNoche = 1500;
                break;
            default:
                precioNoche = 500;
        }
    }

    // Regresa el nombre completo del tipo de habitacion
    public String nombreTipo() {
        switch (tipo) {
            case 'S':
                return "Sencilla";
            case 'D':
                return "Doble";
            case 'U':
                return "Suite";
            default:
                return "Sin tipo";
        }
    }

    public void imprimirInfo() {
        System.out.println("Habitacion: " + numero);
        System.out.println("Tipo: " + nombreTipo());
        System.out.println("Precio por noche: " + precioNoche);
        if (ocupada) {
            System.out.println("Estado: Ocupada por " + noches + " noches");
            huesped.imprimirInfo();
        } else {
            System.out.println("Estado: Libre");
        }
    }

    // Lo que cuesta quedarse cierta cantidad de noches
    public double calcularTotal(int n) {
        return precioNoche * n;
    }

    // Igual que el otro calcularTotal, pero con un descuento en porcentaje (de 0 a 100)
    public double calcularTotal(int n, double descuento) {
        double total = calcularTotal(n);
        // Si el descuento no tiene sentido se cobra completo
        if (descuento < 0 || descuento > 100) {
            return total;
        } else {
            return total - total * descuento / 100;
        }
    }

    // Solo se ocupa si esta libre y las noches son al menos 1
    public String ocupar(Huesped h, int n) {
        if (ocupada) {
            return "La habitacion " + numero + " ya esta ocupada";
        } else {
            if (n < 1) {
                return "Las noches deben ser al menos 1";
            } else {
                ocupada = true;
                huesped = h;
                noches = n;
                return "Habitacion " + numero + " asignada a " + h.getNombre()
                        + " por " + n + " noches, total a pagar: " + calcularTotal(n);
            }
        }
    }

    // Solo se libera si estaba ocupada, y se regresa lo que se cobra
    public String liberar() {
        if (!ocupada) {
            return "La habitacion " + numero + " ya estaba libre";
        } else {
            double total = calcularTotal(noches);
            String nombre = huesped.getNombre();
            ocupada = false;
            huesped = null;
            noches = 0;
            return "Salida de " + nombre + " de la habitacion " + numero + ", se cobran " + total;
        }
    }

    // getters
    public int getNumero() {
        return numero;
    }

    public char getTipo() {
        return tipo;
    }

    public double getPrecioNoche() {
        return precioNoche;
    }

    public boolean estaOcupada() {
        return ocupada;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public int getNoches() {
        return noches;
    }

    // setters
    public void setNumero(int n) {
        numero = n;
    }

    public void setTipo(char t) {
        tipo = t;
    }

    // El precio solo cambia si no es negativo
    public void setPrecioNoche(double p) {
        if (p >= 0) {
            precioNoche = p;
        }
    }
}
