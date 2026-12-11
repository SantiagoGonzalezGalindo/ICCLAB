/**
 * Nombre:      AlgoritmoMisterioso2.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Convierte una calificacion del 0 al 10 en una letra.
 * Fecha:       11/12/2026
 */

public class AlgoritmoMisterioso2 {
    public static void main(String[] args) {
        int n = 8;      // calificacion del 0 al 10
        String l;

        switch (n) {
            case 10:
                l = "A";
                break;
            case 9:
                l = "B";
                break;
            case 8:
                l = "C";
                break;
            case 7:
                l = "D";
                break;
            case 6:
                l = "E";
                break;
            default:
                l = "F";
                break;
        }

        System.out.println("Con la calificacion " + n + " la letra es " + l);
    }
}
