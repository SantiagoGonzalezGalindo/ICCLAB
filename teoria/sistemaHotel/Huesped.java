/**
 * Nombre:      Huesped.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Clase que representa a un huesped del hotel.
 * Fecha:       05/12/2026
 */

class Huesped {
    private String nombre;
    private String telefono;

    // constructor 1: sin datos
    public Huesped() {
        nombre = "Sin nombre";
        telefono = "Sin telefono";
    }

    // constructor 2: solo con el nombre
    public Huesped(String n) {
        nombre = n;
        telefono = "Sin telefono";
    }

    // constructor 3: con todos los atributos
    public Huesped(String n, String t) {
        nombre = n;
        telefono = t;
    }

    public void imprimirInfo() {
        System.out.println("Huesped: " + nombre);
        System.out.println("Telefono: " + telefono);
    }

    // getters
    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    // setters
    public void setNombre(String n) {
        nombre = n;
    }

    public void setTelefono(String t) {
        telefono = t;
    }
}
