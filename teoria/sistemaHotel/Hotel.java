/**
 * Nombre:      Hotel.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Clase que representa al hotel con sus habitaciones.
 * Fecha:       05/12/2026
 */

class Hotel {
    private String nombre;
    private Habitacion[] habitaciones;

    // constructor: el hotel siempre tiene 6 habitaciones, 2 de cada tipo
    public Hotel(String n) {
        nombre = n;
        habitaciones = new Habitacion[6];
        for (int i = 0; i < habitaciones.length; i++) {
            char tipo;
            if (i < 2) {
                tipo = 'S';
            } else {
                if (i < 4) {
                    tipo = 'D';
                } else {
                    tipo = 'U';
                }
            }
            // Los numeros van del 101 al 106
            habitaciones[i] = new Habitacion(101 + i, tipo);
        }
    }

    public String getNombre() {
        return nombre;
    }

    // Muestra una tabla con todas las habitaciones
    public void mostrarHabitaciones() {
        System.out.printf("%-8s %-10s %-10s %-10s%n", "Numero", "Tipo", "Precio", "Estado");
        for (int i = 0; i < habitaciones.length; i++) {
            String estado;
            if (habitaciones[i].estaOcupada()) {
                estado = "Ocupada";
            } else {
                estado = "Libre";
            }
            System.out.printf("%-8d %-10s %-10.2f %-10s%n", habitaciones[i].getNumero(),
                    habitaciones[i].nombreTipo(), habitaciones[i].getPrecioNoche(), estado);
        }
    }

    // Cuenta cuantas habitaciones no estan ocupadas
    public int contarLibres() {
        int libres = 0;
        for (int i = 0; i < habitaciones.length; i++) {
            if (!habitaciones[i].estaOcupada()) {
                libres++;
            }
        }
        return libres;
    }

    // Regresa la habitacion con ese numero, o null si no existe
    public Habitacion buscarHabitacion(int numero) {
        for (int i = 0; i < habitaciones.length; i++) {
            if (habitaciones[i].getNumero() == numero) {
                return habitaciones[i];
            }
        }
        return null;
    }

    // Regresa true si la habitacion existe y se pudo ocupar
    public boolean registrarLlegada(int numero, Huesped h, int noches) {
        Habitacion habitacion = buscarHabitacion(numero);
        if (habitacion == null) {
            return false;
        } else {
            return habitacion.ocupar(h, noches);
        }
    }

    // Regresa true si la habitacion existe y se pudo liberar
    public boolean registrarSalida(int numero) {
        Habitacion habitacion = buscarHabitacion(numero);
        if (habitacion == null) {
            return false;
        } else {
            return habitacion.liberar();
        }
    }
}
