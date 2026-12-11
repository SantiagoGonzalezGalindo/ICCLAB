# Tarea 2. Diagramas de flujo y pseudocodigo

Santiago Gonzalez Galindo

En los diagramas use los mismos simbolos de la Tarea 1: ovalo para Inicio y Fin, rectangulo para declarar variables y hacer calculos, paralelogramo para Mostrar y Leer, y rombo para las decisiones, con sus salidas True y False. Los hice en computadora y los subi como imagenes.

## Diagramas de flujo

### Ejercicio 1.1. Area de un circulo

![Diagrama de flujo del area de un circulo](ejercicio_1_1.png)

Primero declaro las tres variables como `float`, porque el diametro y el area pueden tener decimales. Le pido al usuario el diametro y reviso que sea mayor a 0, porque un circulo no puede tener un diametro negativo ni de 0. Si no lo es, le aviso y termino. Si es mayor a 0, saco el radio dividiendo el diametro entre 2, calculo el area con pi por el radio al cuadrado (use 3.1416 para pi) y al final la muestro.

### Ejercicio 1.2. Factorial de n

![Diagrama de flujo del factorial de n](ejercicio_1_2.png)

Aqui las variables son `int` porque todo son numeros enteros. Pido el numero y primero reviso que no sea negativo, porque el factorial de un numero negativo no existe. Si es negativo aviso y termino. Si no, empiezo `factorial` en 1 y `i` en 1, y mientras `i` sea menor o igual a `n` voy multiplicando `factorial` por `i` y le sumo 1 a `i`. Cuando `i` ya es mas grande que `n`, el ciclo termina y muestro el resultado. Si `n` es 0, el ciclo no se hace ni una vez y se muestra 1, que es justo el factorial de 0.
