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
