/**
 * Nombre:      EstacionDelAnio.java
 * Autor:       Santiago Gonzalez Galindo
 * Descripcion: Muestra el nombre de la estacion segun un numero del 1 al 4.
 * Fecha:       11/12/2026
 */

public class EstacionDelAnio {
    public static void main(String[] args) {
        int estacion = 2;   // 1 = primavera, 2 = verano, 3 = otono, 4 = invierno
        String nombre;

        switch (estacion) {
            case 1:
                nombre = "Primavera";
                break;
            case 2:
                nombre = "Verano";
                break;
            case 3:
                nombre = "Otono";
                break;
            case 4:
                nombre = "Invierno";
                break;
            default:
                nombre = "Estacion invalida";
                break;
        }

        System.out.println("La estacion " + estacion + " es: " + nombre);
    }
}
