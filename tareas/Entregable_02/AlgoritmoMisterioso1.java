/**
 * Nombre:      AlgoritmoMisterioso1.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Muestra los primeros N numeros de la sucesion de Fibonacci.
 * Fecha:       11/12/2026
 */

public class AlgoritmoMisterioso1 {
    public static void main(String[] args) {
        int n = 6;      // cuantos numeros se van a mostrar
        int a = 0;
        int b = 1;
        int c;

        System.out.println("Los primeros " + n + " numeros de Fibonacci son:");
        for (int i = 1; i <= n; i++) {
            System.out.println(a);
            // El siguiente numero es la suma de los dos anteriores
            c = a + b;
            a = b;
            b = c;
        }
    }
}
