/**
 * Nombre:      DescuentoCompra.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Calcula el total a pagar de una compra, con descuento si pasa de 1000.
 * Fecha:       11/12/2026
 */

public class DescuentoCompra {
    public static void main(String[] args) {
        double precio = 250.0;
        int cantidad = 5;
        double subtotal = precio * cantidad;
        double total;

        // Si el subtotal pasa de 1000 se cobra el 85%, o sea, un 15% de descuento
        if (subtotal > 1000) {
            total = subtotal * 0.85;
        } else {
            total = subtotal;
        }

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Total a pagar: " + total);
    }
}
