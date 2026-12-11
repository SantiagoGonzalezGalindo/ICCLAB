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

## Pseudocodigos

### Area de un circulo

Es el mismo procedimiento del diagrama del Ejercicio 1.1, paso por paso.

```
Algoritmo: Area de un circulo
Entrada: El diametro d
Salida: El area del circulo area

INICIO
    MOSTRAR "Ingresa el diametro"
    LEER d
    SI d > 0 ENTONCES
        radio ← d / 2
        area ← 3.1416 * radio * radio
        MOSTRAR "El area es", area
    DE LO CONTRARIO
        MOSTRAR "El diametro debe ser mayor a 0"
    FIN DE LO CONTRARIO
FIN
```

### Factorial de n

Tambien sale del diagrama del Ejercicio 1.2. El ciclo del diagrama, que regresa a la pregunta `i <= n?`, aqui es un `MIENTRAS`.

```
Algoritmo: Factorial de n
Entrada: Un numero entero n
Salida: El factorial de n

INICIO
    MOSTRAR "Ingresa un numero entero"
    LEER n
    SI n < 0 ENTONCES
        MOSTRAR "No existe el factorial de un numero negativo"
    DE LO CONTRARIO
        factorial ← 1
        i ← 1
        MIENTRAS i <= n HACER
            factorial ← factorial * i
            i ← i + 1
        FIN MIENTRAS
        MOSTRAR "El factorial es", factorial
    FIN DE LO CONTRARIO
FIN
```

Por ejemplo, con n = 4 el ciclo hace 1 * 1 = 1, 1 * 2 = 2, 2 * 3 = 6 y 6 * 4 = 24, y muestra 24.

## Analisis de pseudocodigos

### Algoritmo 7

Es un algoritmo secuencial: no tiene condiciones ni ciclos, solo le va haciendo operaciones a `x` una tras otra. Fui siguiendo el valor de `x` en cada linea:

| Linea | Instruccion | Valor de x |
|---|---|---|
| 1 | x ← 10 | 10 |
| 2 | x ← x + 5 | 15 |
| 3 | x ← x * 2 | 30 |
| 4 | x ← x - 8 | 22 |
| 5 | x ← x / 2 | 11 |
| 6 | x ← x + 3 | 14 |
| 7 | x ← x - 4 | 10 |

El valor final de `x` es **10**, el mismo con el que empezo.

### Algoritmo 8 (Misterioso)

Recorre los numeros del 1 al 6. Si el numero es par lo suma a `resultado` y si es impar lo resta, o sea que calcula -1 + 2 - 3 + 4 - 5 + 6. Lo fui siguiendo vuelta por vuelta:

| i | Par o impar | Operacion | resultado |
|---|---|---|---|
| 1 | impar | 0 - 1 | -1 |
| 2 | par | -1 + 2 | 1 |
| 3 | impar | 1 - 3 | -2 |
| 4 | par | -2 + 4 | 2 |
| 5 | impar | 2 - 5 | -3 |
| 6 | par | -3 + 6 | 3 |

Cuando `i` llega a 7 ya no se cumple `i <= 6` y el ciclo termina. El valor final de `resultado` es **3**. Tiene sentido, porque cada pareja (impar, par) suma 1: (-1 + 2), (-3 + 4) y (-5 + 6), y son tres parejas.
