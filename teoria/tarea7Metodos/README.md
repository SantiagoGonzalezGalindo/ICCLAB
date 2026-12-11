# Tarea 7. Metodos de la clase Cuenta

Aqui sigo con el sistema bancario de la tarea 6, con una sola cuenta y las mismas tres clases: `Cuenta`, `Menu` y `Main`. Antes de programar cada metodo primero escribi aqui su firma y su pseudocodigo, y ya despues lo pase a Java.

## Como compilarlo y correrlo

Dentro de la carpeta `teoria/tarea7Metodos`:

```
javac *.java
```

```
java Main
```

Primero salen las pruebas de los metodos y luego el menu.

## Sobre la firma

En las notas de clase vimos que la firma de un metodo es solo su nombre y sus parametros (cuantos son, de que tipo y en que orden), por ejemplo `depositar(double)`. No cuenta si es `public` o `private`, lo que regresa ni como se llaman los parametros. Por eso en las tablas puse la firma y aparte como queda escrito el metodo en Java.

## Clase Cuenta: firmas y pseudocodigos

### Atributos

Los cinco son `private` para que ninguna otra clase los pueda cambiar asi nada mas: `titular` (`String`), `saldo` (`double`), `fechaCreacion` (`String`), `tipo` (`char`) y `noCuenta` (`int`). Tambien deje los cuatro constructores de la tarea 6.

### Getters

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `getTitular` | ninguno | `String` | `public` | `getTitular()` | `public String getTitular()` |
| `getSaldo` | ninguno | `double` | `public` | `getSaldo()` | `public double getSaldo()` |
| `getFechaCreacion` | ninguno | `String` | `public` | `getFechaCreacion()` | `public String getFechaCreacion()` |
| `getTipo` | ninguno | `char` | `public` | `getTipo()` | `public char getTipo()` |
| `getNoCuenta` | ninguno | `int` | `public` | `getNoCuenta()` | `public int getNoCuenta()` |

Cada getter solo regresa lo que tiene su atributo y no cambia nada.

### Setters

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `setTitular` | `t` de tipo `String` | `void` | `public` | `setTitular(String)` | `public void setTitular(String t)` |
| `setFechaCreacion` | `f` de tipo `String` | `void` | `public` | `setFechaCreacion(String)` | `public void setFechaCreacion(String f)` |
| `setTipo` | `tp` de tipo `char` | `void` | `public` | `setTipo(char)` | `public void setTipo(char tp)` |

Cada setter guarda en su atributo lo que recibe. En `setTipo` solo se cambia si es `A`, `C` o `N`, porque son los unicos tipos que hay. No le puse setter al saldo porque el saldo solo deberia cambiar cuando se deposita o se retira. Tampoco al numero de cuenta, porque no lo pedian y no tiene mucho sentido que una cuenta cambie de numero.

### Metodo tieneSaldoSuficiente

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `tieneSaldoSuficiente` | `cantidad` de tipo `double` | `boolean` | `public` | `tieneSaldoSuficiente(double)` | `public boolean tieneSaldoSuficiente(double cantidad)` |

Lo unico que revisa es si el saldo es mayor o igual a la cantidad. No mueve el saldo.

```
INICIO tieneSaldoSuficiente(cantidad)
    SI saldo >= cantidad ENTONCES
        REGRESAR verdadero
    SINO
        REGRESAR falso
    FIN SI
FIN
```

### Metodo depositar

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `depositar` | `cantidad` de tipo `double` | `boolean` | `public` | `depositar(double)` | `public boolean depositar(double cantidad)` |

```
INICIO depositar(cantidad)
    SI cantidad > 0 ENTONCES
        saldo <- saldo + cantidad
        REGRESAR verdadero
    SINO
        // el saldo se queda igual
        REGRESAR falso
    FIN SI
FIN
```

### Metodo retirar

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `retirar` | `cantidad` de tipo `double` | `boolean` | `public` | `retirar(double)` | `public boolean retirar(double cantidad)` |

Antes de tocar el saldo revisa dos cosas: que la cantidad sea mayor a 0 y que alcance el saldo (para eso usa `tieneSaldoSuficiente`).

```
INICIO retirar(cantidad)
    SI cantidad > 0 Y tieneSaldoSuficiente(cantidad) ENTONCES
        saldo <- saldo - cantidad
        REGRESAR verdadero
    SINO
        // el saldo se queda igual
        REGRESAR falso
    FIN SI
FIN
```

### Sobrecarga de depositar

| Version | Parametros | Firma | Como queda en Java |
|---|---|---|---|
| 1 | `cantidad` de tipo `double` | `depositar(double)` | `public boolean depositar(double cantidad)` |
| 2 | `cantidad` de tipo `double` y `concepto` de tipo `String` | `depositar(double, String)` | `public boolean depositar(double cantidad, String concepto)` |

Lo que cambia son los parametros: la primera solo recibe la cantidad y la segunda recibe la cantidad y un concepto. Las dos regresan `boolean` y son `public`.

Pseudocodigo de la segunda version:

```
INICIO depositar(cantidad, concepto)
    SI depositar(cantidad) ENTONCES
        MOSTRAR "Deposito por: " + concepto
        REGRESAR verdadero
    SINO
        REGRESAR falso
    FIN SI
FIN
```

La segunda version usa a la primera para hacer el deposito, asi la revision de que la cantidad sea mayor a 0 solo esta escrita en un lugar. Si se pudo depositar, ademas muestra el concepto. No guardo ningun historial, el concepto solo es para el mensaje.

**Por que los dos metodos se llaman igual?** Porque los dos hacen lo mismo, depositar. Se entiende mejor asi que con dos nombres distintos como `depositar` y `depositarConConcepto`.

**Que diferencia hay entre sus firmas?** Una es `depositar(double)` y la otra `depositar(double, String)`. La segunda tiene un parametro mas, que es de tipo `String`.

**Como sabe Java cual usar?** Por lo que le mandas cuando lo llamas. Si pones `cuenta.depositar(500.0)` solo va un `double` y usa la primera. Si pones `cuenta.depositar(500.0, "Ahorro")` van un `double` y un `String`, y usa la segunda.

**Puede haber dos metodos con el mismo nombre y los mismos parametros?** No, porque tendrian la misma firma y Java no sabria cual usar, asi que da error al compilar. Tampoco se arregla cambiando solo lo que regresa o el nombre de los parametros, porque eso no es parte de la firma.

### Metodo imprimirInfo

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `imprimirInfo` | ninguno | `void` | `public` | `imprimirInfo()` | `public void imprimirInfo()` |

No necesita parametros porque saca todo de los atributos de la misma cuenta, y es `void` porque nada mas los muestra, no regresa nada. Para que el tipo salga completo (por ejemplo "Cheques" y no "C") hice otro metodo que le ayuda:

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java |
|---|---|---|---|---|---|
| `nombreTipo` | ninguno | `String` | `private` | `nombreTipo()` | `private String nombreTipo()` |

Es `private` porque solo lo usa `imprimirInfo` dentro de la clase.

```
INICIO imprimirInfo()
    MOSTRAR "Titular: " + titular
    MOSTRAR "No. de cuenta: " + noCuenta
    MOSTRAR "Fecha de creacion: " + fechaCreacion
    MOSTRAR "Tipo: " + nombreTipo()
    MOSTRAR "Saldo: " + saldo
FIN

INICIO nombreTipo()
    SEGUN tipo
        'A': REGRESAR "Ahorro"
        'C': REGRESAR "Cheques"
        'N': REGRESAR "Nomina"
        otro: REGRESAR "Sin tipo"
    FIN SEGUN
FIN
```

## Clase Menu: firmas y pseudocodigos

`Menu` tiene dos atributos `private`: el `Scanner` para leer lo que escribe el usuario y la cuenta con la que se trabaja (que es `null` hasta que se crea con la opcion 1). Como ya los tiene guardados, sus metodos no necesitan parametros. Su constructor `public Menu()` crea el `Scanner` y deja la cuenta en `null`.

Solo `ejecutar` es `public`, porque es el unico que se llama desde `Main`. Los demas los deje `private` porque solo los usa el mismo menu.

| Identificador | Parametros | Retorno | Acceso | Firma | Como queda en Java | Que hace |
|---|---|---|---|---|---|---|
| `mostrarMenu` | ninguno | `void` | `private` | `mostrarMenu()` | `private void mostrarMenu()` | Muestra las 5 opciones. |
| `capturarOpcion` | ninguno | `int` | `private` | `capturarOpcion()` | `private int capturarOpcion()` | Pide la opcion y la regresa. |
| `hayCuenta` | ninguno | `boolean` | `private` | `hayCuenta()` | `private boolean hayCuenta()` | Revisa si ya hay cuenta y si no, avisa. |
| `crearCuenta` | ninguno | `void` | `private` | `crearCuenta()` | `private void crearCuenta()` | Pide los datos y crea la cuenta. |
| `consultarCuenta` | ninguno | `void` | `private` | `consultarCuenta()` | `private void consultarCuenta()` | Muestra la cuenta con `imprimirInfo()`. |
| `realizarDeposito` | ninguno | `void` | `private` | `realizarDeposito()` | `private void realizarDeposito()` | Pide la cantidad y deposita. |
| `realizarRetiro` | ninguno | `void` | `private` | `realizarRetiro()` | `private void realizarRetiro()` | Pide la cantidad y retira. |
| `ejecutar` | ninguno | `void` | `public` | `ejecutar()` | `public void ejecutar()` | Hace que funcione todo el menu. |

`mostrarMenu` solo imprime las opciones del 1 al 5. `capturarOpcion` imprime "Selecciona una opcion: ", lee un numero con el `Scanner` y lo regresa.

`hayCuenta` lo agregue yo porque consultar, depositar y retirar tienen que revisar primero que ya exista la cuenta, y asi no repito el mismo `if` tres veces.

### Pseudocodigo de ejecutar

```
INICIO ejecutar()
    HACER
        mostrarMenu()
        opcion <- capturarOpcion()
        SEGUN opcion
            1: crearCuenta()
            2: consultarCuenta()
            3: realizarDeposito()
            4: realizarRetiro()
            5: MOSTRAR "Gracias por usar el sistema bancario, hasta luego"
            otro: MOSTRAR "La opcion no existe, elige una del 1 al 5"
        FIN SEGUN
    MIENTRAS opcion != 5
FIN
```

### Pseudocodigo de crearCuenta

Uso el constructor que recibe todos los atributos, porque el menu pide todos los datos.

```
INICIO crearCuenta()
    PEDIR titular
    PEDIR noCuenta
    PEDIR saldo
    PEDIR fecha
    PEDIR opcionTipo (1 = Ahorro, 2 = Cheques, 3 = Nomina)
    SEGUN opcionTipo
        2: tipo <- 'C'
        3: tipo <- 'N'
        otro: tipo <- 'A'
    FIN SEGUN
    SI opcionTipo no es 1, 2 ni 3 ENTONCES
        MOSTRAR "Ese tipo no existe, la cuenta queda como Ahorro"
    FIN SI
    SI saldo < 0 ENTONCES
        MOSTRAR "El saldo no puede ser negativo, la cuenta empieza en 0"
    FIN SI
    cuenta <- nueva Cuenta(titular, saldo, fecha, tipo, noCuenta)
    MOSTRAR "Cuenta creada"
FIN
```

### Pseudocodigo de realizarDeposito

El usuario decide si le pone concepto o no, y dependiendo de eso se usa una version de `depositar` o la otra.

```
INICIO realizarDeposito()
    SI hayCuenta() ENTONCES
        PEDIR cantidad
        PEDIR conConcepto (1 = Si, 2 = No)
        SI conConcepto = 1 ENTONCES
            PEDIR concepto
            exito <- cuenta.depositar(cantidad, concepto)
        SINO
            exito <- cuenta.depositar(cantidad)
        FIN SI
        SI exito ENTONCES
            MOSTRAR "Deposito exitoso, tu saldo es " + cuenta.getSaldo()
        SINO
            MOSTRAR "No se pudo depositar, la cantidad debe ser mayor a 0"
        FIN SI
    FIN SI
FIN
```

### Pseudocodigo de realizarRetiro

```
INICIO realizarRetiro()
    SI hayCuenta() ENTONCES
        PEDIR cantidad
        SI cuenta.retirar(cantidad) ENTONCES
            MOSTRAR "Retiro exitoso, tu saldo es " + cuenta.getSaldo()
        SINO
            SI cantidad <= 0 ENTONCES
                MOSTRAR "No se pudo retirar, la cantidad debe ser mayor a 0"
            SINO
                MOSTRAR "No se pudo retirar, saldo insuficiente"
            FIN SI
        FIN SI
    FIN SI
FIN
```

El menu nunca le cambia nada a la cuenta directamente: todo lo hace con los metodos de `Cuenta`, y con el `boolean` que regresan sabe si avisar que se pudo o que no.

## Pruebas en Main

En `Main` creo una cuenta con el constructor de todos los atributos y voy probando, en orden: `imprimirInfo()`, `getTitular()` y `getSaldo()`, `setTitular()`, las dos versiones de `depositar()`, un retiro que si se puede, uno mayor al saldo, depositos de -100 y de 0, `tieneSaldoSuficiente()` con una cantidad que alcanza y otra que no, y al final otra vez `imprimirInfo()`. En cada una imprimo lo que regresa el metodo y el saldo, para ver que cuando algo no se puede hacer el saldo no cambia. Despues de las pruebas empieza el menu.

## Analisis de metodos

**1. Que es un metodo y para que sirve?**
Es un pedazo de codigo dentro de una clase que hace una tarea en especifico, como depositar o mostrar los datos. Sirve para tener el programa ordenado por partes y poder usar esa tarea las veces que haga falta sin volver a escribirla.

**2. Que forma la firma de un metodo?**
Su nombre y sus parametros: cuantos son, de que tipo y en que orden van. Si es `public` o `private`, lo que regresa y el nombre de los parametros no son parte de la firma.

**3. Que diferencia hay entre parametros y argumentos?**
Los parametros son las variables que pones en el metodo para recibir los datos, como `cantidad` en `depositar(double cantidad)`. Los argumentos son los valores que le mandas cuando lo llamas, como el `500.0` en `cuenta.depositar(500.0)`.

**4. Que diferencia hay entre un metodo void y uno que regresa algo?**
Uno `void` hace algo pero no regresa nada, como `imprimirInfo()`, que solo muestra los datos. Uno que regresa algo termina con `return` y ese valor lo puedes guardar o usar, como `getSaldo()`, que regresa un `double`, o `retirar()`, que te dice si se pudo hacer el retiro.

**5. Que es la sobrecarga de metodos?**
Es tener en una clase varios metodos que se llaman igual pero con parametros distintos (en cuantos son, su tipo o su orden). Aqui es `depositar(double)` y `depositar(double, String)`.

**6. Que ventajas tiene encapsular los atributos?**
Que desde otra clase no se puede poner cualquier valor, como un saldo negativo, porque todo cambio pasa por un metodo que lo revisa. Ademas tu decides que se puede ver y que se puede cambiar.

**7. Por que no conviene cambiar el saldo directamente?**
Porque te saltarias las revisiones, por ejemplo podrias retirar mas de lo que hay o depositar algo negativo. Si el saldo solo cambia con `depositar` y `retirar`, siempre se revisa que la operacion tenga sentido.

**8. Por que las operaciones van en Cuenta y no en Menu?**
Porque depositar y retirar son cosas que hace la cuenta con sus propios datos, y el menu solo pide datos y muestra mensajes. Asi, si otra clase usa la cuenta, las revisiones siguen ahi, y si cambio el menu no tengo que tocar la cuenta.

**9. Que diferencia hay entre un getter y un setter?**
El getter te deja ver lo que tiene un atributo sin cambiarlo. El setter recibe un valor y lo guarda en el atributo, y casi siempre es `void`.

**10. Que ventajas tiene hacer el pseudocodigo antes de programar?**
Te deja pensar primero que recibe el metodo, que pasos hace y que regresa, sin preocuparte todavia por como se escribe en Java. Asi te das cuenta antes de los casos que tienes que revisar y despues es mas facil programarlo.
