# Tarea 7. Metodos de la clase Cuenta

Aqui sigo con el sistema bancario de la tarea 6, con una sola cuenta y las mismas tres clases: `Cuenta`, `Menu` y `Main`. Antes de programar cada metodo primero escribi aqui su firma y su pseudocodigo, y ya despues lo pase a Java.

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
