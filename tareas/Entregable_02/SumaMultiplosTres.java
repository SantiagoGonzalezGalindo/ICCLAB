/**
 * Nombre:      SumaMultiplosTres.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Calcula la suma de los primeros N multiplos de 3.
 * Fecha:       11/12/2026
 */

public class SumaMultiplosTres {
    public static void main(String[] args) {
        int n = 4;      // cuantos multiplos se van a sumar
        int suma = 0;

        // El i-esimo multiplo de 3 es 3 * i
        for (int i = 1; i <= n; i++) {
            suma = suma + 3 * i;
        }

        System.out.println("La suma de los primeros " + n + " multiplos de 3 es " + suma);
    }
}
