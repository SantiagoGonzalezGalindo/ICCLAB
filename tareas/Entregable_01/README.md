# Entregable 1. Segunda parte de pseudocodigo

Santiago Gonzalez Galindo

## Algoritmo Misterioso 1

**Que hace el algoritmo?**
Muestra los primeros N numeros de la sucesion de Fibonacci. Empieza con `a = 0` y `b = 1`, y en cada vuelta muestra `a`, saca el siguiente numero sumando `a + b` y recorre los valores: `a` toma el de `b` y `b` toma el nuevo. Asi cada numero es la suma de los dos anteriores.

**Si N = 6, que valores se muestran?**
Se muestran **0, 1, 1, 2, 3, 5**. Lo fui siguiendo vuelta por vuelta:

| i | Se muestra a | c ← a + b | a ← b | b ← c |
|---|---|---|---|---|
| 1 | 0 | 1 | 1 | 1 |
| 2 | 1 | 2 | 1 | 2 |
| 3 | 1 | 3 | 2 | 3 |
| 4 | 2 | 5 | 3 | 5 |
| 5 | 3 | 8 | 5 | 8 |
| 6 | 5 | 13 | 8 | 13 |

**Que pasaria si N = 0? El algoritmo muestra algun valor?**
No muestra nada. El ciclo va de `i = 1` hasta `N = 0`, y como 1 ya es mayor que 0, nunca entra al ciclo. Solo se asignan `a` y `b` y el algoritmo termina.

**Con toda la informacion, conoces el algoritmo?**
Si, es la sucesion de Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13, ..., donde cada numero es la suma de los dos que van antes.

## Algoritmo Misterioso 2

**Que hace el algoritmo?**
Convierte una calificacion del 0 al 10 en una letra: 10 es "A", 9 es "B", 8 es "C", 7 es "D", 6 es "E", y cualquier otro valor cae en el `si no` y es "F". O sea, del 5 para abajo es "F", que seria como reprobado.

**Que valor regresa si n = 8? Y si n = 5? Y si n = 10?**
- Con n = 8 regresa **"C"**, porque entra en el `caso 8`.
- Con n = 5 regresa **"F"**, porque no hay `caso 5` y se va al `si no`.
- Con n = 10 regresa **"A"**, porque entra en el `caso 10`.

**Que ocurre si n = 11? Y si n = -1?**
Los dos regresan **"F"**. El algoritmo no revisa que el numero este entre 0 y 10, asi que cualquier valor que no sea 6, 7, 8, 9 o 10 se va al `si no`. Con -1 tiene sentido que salga "F", pero con 11 sale "F" aunque seria una calificacion mas alta que 10, y eso esta mal. Para arreglarlo habria que revisar antes que `n` este entre 0 y 10 y, si no, avisar que la calificacion no es valida.

**Que ventaja tiene usar Switch en lugar de SI-ENTONCES para este problema?**
Con Switch se revisa `n` una sola vez y se salta directo al caso que le toca. Con SI-ENTONCES habria que ir preguntando una por una (`n = 10?`, `n = 9?`, `n = 8?`...) hasta encontrar la buena. Ademas, como cada calificacion es un valor exacto, con Switch se lee mas claro cual letra le toca a cada una.

## Suma de los primeros N multiplos de 3

Como el i-esimo multiplo de 3 es `3 * i`, recorro `i` desde 1 hasta `N` y en cada vuelta le sumo `3 * i` a `suma`, que empieza en 0. Al final muestro la suma.

```
Algoritmo: Suma de los primeros N multiplos de 3
Entrada: Un numero entero N
Salida: La suma de los primeros N multiplos de 3

INICIO
    suma ← 0
    PARA i ← 1 HASTA N HACER
        suma ← suma + 3 * i
    FIN PARA
    MOSTRAR "La suma es", suma
FIN
```

Lo probe con el ejemplo del entregable: con N = 4 la suma va 3, 9, 18 y 30, y muestra 30. Si N es 0 o negativo, el ciclo no se hace y muestra 0.

## Nombre de la estacion

Uso un Switch sobre el numero. Cada `CASO` le pone a `nombre` la estacion que le corresponde, y si el numero no es 1, 2, 3 ni 4, cae en `DE OTRO MODO` y queda "Estacion invalida". Al final muestro `nombre`.

```
Algoritmo: Nombre de la estacion
Entrada: Un numero entero estacion (1 a 4)
Salida: El nombre de la estacion

INICIO
    Switch estacion HACER
        CASO 1:
            nombre ← "Primavera"
        CASO 2:
            nombre ← "Verano"
        CASO 3:
            nombre ← "Otono"
        CASO 4:
            nombre ← "Invierno"
        DE OTRO MODO:
            nombre ← "Estacion invalida"
    FIN Switch
    MOSTRAR nombre
FIN
```

Por ejemplo, con 2 muestra "Verano" y con 7 muestra "Estacion invalida".
