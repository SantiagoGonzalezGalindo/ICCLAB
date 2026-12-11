/**
 * Nombre:      ContarDigitos.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Cuenta cuantos digitos tiene un numero entero positivo.
 * Fecha:       11/12/2026
 */

public class ContarDigitos {
    public static void main(String[] args) {
        int numero = 12345;
        int n = numero;     // se usa una copia para no perder el numero original
        int contador = 0;

        // Cada vez que se divide entre 10 se le quita el ultimo digito
        while (n > 0) {
            n = n / 10;
            contador = contador + 1;
        }

        System.out.println("El numero " + numero + " tiene " + contador + " digitos");
    }
}
