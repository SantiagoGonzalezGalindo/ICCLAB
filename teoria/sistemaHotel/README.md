# Sistema de Hotel

Proyecto personal de la clase de teoria de ICC. Es un sistema sencillo para manejar las habitaciones de un hotel desde la terminal: ver todas las habitaciones, saber cuantas estan libres, consultar una habitacion, registrar la llegada de un huesped y registrar su salida con lo que se le cobra. El proyecto va creciendo con cada entrega del curso.

## Como se compila y se ejecuta

Desde la carpeta `teoria/sistemaHotel`:

```
javac *.java
```

```
java Main
```

Primero se muestran las pruebas de los constructores y de los metodos de `Habitacion`, y despues aparece el menu.

## Clases

- `Huesped`: guarda el nombre y el telefono de un huesped.
- `Habitacion`: guarda el numero, el tipo (S = Sencilla, D = Doble, U = Suite), el precio por noche, si esta ocupada, su huesped y las noches. Sabe ocuparse y liberarse (los dos regresan `boolean` para saber si se pudo) y calcular lo que se cobra, con o sin descuento.
- `Hotel`: tiene el nombre y un arreglo con sus 6 habitaciones (de la 101 a la 106, dos de cada tipo). Busca habitaciones, cuenta las libres y registra llegadas y salidas.
- `Menu`: guarda el hotel y el `Scanner`, muestra las opciones y pide los datos de cada una. Se inicia con `ejecutar()`.
- `Main`: prueba los constructores y los metodos, e inicia el menu.

## Lo que incluye el proyecto

Por cada entrega de teoria, esto es lo que se agrego o se usa en el proyecto:

| Entrega | Tema | Donde esta en el proyecto |
|---|---|---|
| 1 y 2 | Clases con atributos y el operador punto | `Huesped`, `Habitacion` y `Hotel` tienen atributos de distintos tipos (`int`, `char`, `double`, `boolean`, `String`, un objeto `Huesped` y un arreglo de `Habitacion`). Desde la entrega 4 los atributos son `private` y se llega a ellos con getters. |
| 3 | Metodos y el operador punto | `imprimirInfo`, `ocupar`, `liberar`, `calcularTotal` y los metodos de `Hotel` se llaman con el operador punto, por ejemplo `habitacion.imprimirInfo()`. |
| 4 | Encapsulacion | Todos los atributos son `private` y tienen sus getters y setters. Los setters de precio no aceptan numeros negativos. |
| 5 | Metodo constructor | Cada clase tiene su constructor, y el de `Hotel` crea sus 6 habitaciones con un `for`. |
| 6 | Varios constructores y menu | `Habitacion` tiene 4 constructores y `Huesped` 3, y en `Main` se crea un objeto con cada uno. El menu usa `do-while` y `switch`, y sigue activo hasta elegir Salir. |
| 7 | Metodos: firma, retorno y sobrecarga | `ocupar`, `liberar`, `registrarLlegada` y `registrarSalida` regresan `boolean` y el menu usa ese valor para avisar si se pudo. `calcularTotal` esta sobrecargado: `calcularTotal(int)` y `calcularTotal(int, double)` con un descuento en porcentaje. `Menu` ya no es `static`: sus metodos no reciben parametros, usan los atributos del menu, y solo `ejecutar()` es `public`. `pedirHabitacion()` es un metodo auxiliar `private` del menu. En `Main` se prueban los getters, setters y metodos de `Habitacion`. |

Ademas usa `if` anidados, `for`, `switch`, `printf` para la tabla de habitaciones y `Scanner` para leer los datos.

## Validaciones

- No se puede ocupar una habitacion que ya esta ocupada ni liberar una que ya esta libre.
- Las noches deben ser al menos 1.
- El descuento debe estar entre 0 y 100; si no, se cobra completo.
- Si se pide una habitacion que no existe, el programa lo avisa.
- Si se elige una opcion que no esta en el menu, el programa lo avisa y vuelve a mostrarlo.
