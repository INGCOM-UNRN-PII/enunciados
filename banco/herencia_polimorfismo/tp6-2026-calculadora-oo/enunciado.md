# TP6 - Orientación a Objetos II

En esta práctica profundizaremos en el paradigma de Orientación a Objetos, trabajando con jerarquías de clases,
herencia, clases abstractas y encapsulamiento avanzado. El objetivo es aprender a diseñar sistemas complejos aplicando
principios de diseño orientado a objetos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ErrorAritmeticoException <<exception>>
}
package ar.unrn.calculadora {
  class CalculadoraException <<exception>>
}
class RuntimeException #f4f4f4
CalculadoraException <|-- ErrorAritmeticoException
RuntimeException <|-- CalculadoraException
```

## Entrega

Para que el trabajo práctico sea considerado completo, deben implementarse:

- **El ejercicio completo** de la sección [[1] Calculadora Orientada a Objetos](#1-calculadora-orientada-a-objetos).
- **1 ejercicio** de la sección [[2] Ejercicios Opcionales](#2-ejercicios-opcionales).

### Requisitos Técnicos y de Estilo

- **Encapsulamiento:** Todas las clases deben respetar el principio de encapsulamiento (atributos `private` y acceso
  mediante métodos).
- **Documentación:** Es obligatorio documentar **todas** las clases y métodos utilizando Javadoc, especificando
  claramente precondiciones y postcondiciones.
- **Verificación:** Cada ejercicio debe incluir:
  - **Tests unitarios exhaustivos** que validen el comportamiento y los casos de borde.
  - Tests que verifiquen casos complejos con múltiples operaciones combinadas.
- **Calidad de Código:** Utilizar auto-formato (`Ctrl+Alt+L` en IntelliJ) y seguir las convenciones de nombres de Java.
- **Commits Descriptivos:** Los mensajes de commit deben ser descriptivos.

### Organización de los archivos

Cada ejercicio debe ubicarse en su propio paquete dentro de `src/main/java/ar/unrn`.  
*Ejemplo:* `ar.unrn.calculadora`, `ar.unrn.hora`, `ar.unrn.arreglos`.

## [1] Calculadora Orientada a Objetos

Siguiendo lo visto en clases, el objetivo es completar una calculadora orientada a objetos que implemente múltiples
tipos de operaciones utilizando jerarquías de clases y polimorfismo.

**Atención especial al código duplicado:** Identificar oportunidades para mover código común hacia arriba en la
jerarquía de clases.

### Generalidades

- **No es necesario crear un `main`**, pero sí tests lo más exhaustivos posible.
- Crear **al menos un test** que involucre una operación compleja con múltiples operaciones combinadas.
- Las operaciones deben utilizar tipos `long`.

### Diagrama de Clases

Implementar las clases siguiendo el siguiente diagrama:

![diagrama UML](./calculadora.png)
[Diagrama UML modificable](https://www.plantuml.com/plantuml/uml/hPDFRy8m3CNl-HIPk0nDI3jNQ18REo3jduRWdWOBhALnvwG8mVZkIzVIKI2mmqvL_Nj-Bx7RAx-03AHctvipW1Nk0sskM6LI6-NSm7l6jF0mqcJ7k0PvAuHAdMUbVIMHhpc4DoIx4RBZC4l9K38EVNOkv6OdtieRgPNHXL5ytKqC7L9FLK-0TVCs7ZMnYb6LWLIMx8oIXhLjVpF5ViOvytjit77zMI1msxup0mQz-C_8vy9up0tityWbJ-Xylz7S1RSbuKogiAfvi6-8fBpxvoDKoIz51amXxfpqDw3_rUlLFQ9wLALfEQZKGAluGDPvPNsxEZ2WF37IaU_XuCLXePADYoo6tY44HbWzMjJLfawBXhX45yUbFqNOuoed2rPZvH-ztEJWRfCzZv5T0dlaqtIg3F4WTMIA_LEq3JI77zd6-10Q7ZtWxXiKHvLwa6WneoXLgpEqtDqb_vybNXAzCMKmmsXG-FQyucy0)

 - Números
   - Variable
   - Constante
   - Aleatorio
 - Operaciones unarias
   - Invertir
   - Valor absoluto
   - Incremento (`++`)
   - Decremento (`--`)
 - Operaciones binarias
   - Suma
   - Resta
   - Multiplicacion
   - Division
   - Resto
   - Exponenciación
 - Operaciones multiples
   - Mínimo
   - Maximo
   - Sumatoria
   - Restatoria
   - Multiplicatoria
   - Promedio
   - Contar

Si se les ocurren más operaciones, ¡bienvenidas sean!

Nota: Todas las operaciones a implementar son para números enteros, aunque es posible cambiar a `double`, gestionar
los números decimales no forma parte de este ejercicio.

### [Opcional 1] - Operaciones lentas

Pueden tomar las operaciones lentas implementadas en el TP2 y usarlas en lugar de los operadores tradicionales.

### [Opcional 2] - Operaciones múltiples

No es estrictamente necesario, pero pueden implementar las operaciones múltiples como `Suma` con la operación
binária de Suma, sin usar una `List`. Pero cuidado como integran esto con las otras operaciones.

### Sobre la estructura de paquetes

Crear un paquete para la `calculadora`, en el cual estarán las clases `Operación`, `Numero` y la excepción raíz.

La estructura resultante debiera quedar, siendo la raíz: `ar.unrn`

1. El paquete `calculadora` aloja las clases `Operación`, `Numero` y la `CalculadoraException`
2. Dentro de `ar.unrn.calculadora`, paquetes para las familias principales de operaciones:
1. `unarias`
2. `binarias`
3. `multiples`

### Sobre el `Número` de tipo `Aleatorio`

Este debe recibir en su construcción los parámetros que limiten el rango de valores.

Para que las cuentas no den continuamente cualquier valor, agregar un método para "refrescar" el valor aleatorio.

### Sobre `toString` y el tipo de cálculos que se pueden construir

El objetivo de este método es obtener la representación de la fórmula que se representa.

**No hacer el cálculo**, esto porque hay operaciones que pueden fallar (la división, por ejemplo) y porque al final, no
tenemos ningún control sobre lo que hay adentro.

Otro detalle es que probablemente sea necesario meter paréntesis a todo ¯\\\_(ツ)\_/¯.

Por ejemplo, con una operación de `Suma`:

```java
Operacion operandoA = new Numero(10L);
Operacion operandoB = new Numero(20L);
Operacion operandoC = new Suma(operandoA, operandoB);

System.out.println(operandoC);
```

Mostraría `(10+20)`

Y una operación más compleja:

```java
Operacion operando = new Suma(
        new Producto(
                new Numero(3L),
                new Numero(2L)),
        new Numero(40L);

System.out.println(operando);
```

Mostraría `((3*2)+40)`

Y en un caso todavía más complejo:

```java
Operacion op = new Suma(
        new Suma(
                new Multiplicacion(
                        new Numero(4),
                        new Numero(5)),
                new Numero(2)),
        new Invertir(
                new Numero(20))); 
```

Esto daría como resultado algo como:

```
(((4x5)+2)+(-(20)))
```

La implementación de este método, consiste en una que aplica a todas las clases de nivel "medio":

- `OperacionUnaria`
- `OperacionBinaria`
- `OperacionMultiple`
- `Numero`

Tener presente qué cambia y qué no entre las operaciones de cada tipo en particular.

### Sobre los tests

Solo es necesario construir tests para las clases donde se implementan los métodos abstractos.

Esto es: si `toString` es implementado en cada una de las `Operacion` individuales, es necesario un test para cada una.
Pero si la implementación "está más arriba", en las clases del medio, solo son necesario crear tests para esas tres
implementaciones.

### Detalles sobre los diagramas de clase

En el diagrama hay un par de cuestiones de notación para tener en cuenta:

* \+ es público (`public`)
* \# es protegido (`protected`)
* \- es privado (`private`)

Las letras en la fila del nombre de la clase también tienen su significado:

* (A) Abstracto (`abstract class`)
* (C) Clase (`class`)

Finalmente, los métodos abstractos se ven en '_itálica_' en el diagrama.

### Sobre las excepciones

Todas las excepciones de la calculadora deben ser `CalculadoraException` o sus derivadas exclusivamente, como 
`ErrorAritmeticoException`. Vean de crear nuevas excepciones para clasificar los potenciales problemas que puedan
surgir en el uso de la calculadora.


## [2] Ejercicios Opcionales

### [2.2] Tiempo Sexagesimal

Diseñar e implementar una clase llamada `Hora` que represente y manipule unidades de tiempo en formato sexagesimal (
horas, minutos, segundos).

#### Representación Interna

- Utilizar tres atributos privados de tipo `short` para almacenar los minutos y los segundos, con las horas como tipo
  `int`.
- Asegurar que los valores de minutos y segundos se mantengan dentro del rango válido (0-59).
- Cuando se reciban segundos exclusivamente, utilizar tipo `long`.
- **La clase debe ser inmutable.**

#### Excepciones

Crear como mínimo una excepción (`HoraExcepcion`) para agrupar los potenciales problemas de los métodos de esta clase.

#### Constructores

- Un constructor default que inicialice la hora a `00:00:00`.
- Un constructor que reciba las horas, los minutos y los segundos como argumentos enteros. Realizar la validación
  necesaria para asegurar que los minutos y segundos estén dentro del rango correcto. Si se proporcionan valores
  inválidos, lanzar una excepción.
- Un constructor que reciba la hora total en segundos como argumento.

#### Método `toString()`

Implementar el método `toString()` para que devuelva una representación legible de la hora en formato "HH:MM:SS" (por
ejemplo, `"09:30:45"`).

#### Método de Comparación (`compareTo()`)

Implementar un método `compareTo(Hora otraHora)` que compare la instancia actual de `Hora` con otra instancia (
`otraHora`). El método debe retornar:

- Un valor negativo si la hora actual es menor que `otraHora`.
- Cero si las dos horas son iguales.
- Un valor positivo si la hora actual es mayor que `otraHora`.

#### Métodos de Operaciones Aritméticas

- `sumar(Hora otraHora)`: Retorna una nueva instancia de `Hora` que representa la suma de la hora actual y `otraHora`.
  Manejar correctamente el acarreo de segundos a minutos y de minutos a horas.
- `restar(Hora otraHora)`: Retorna una nueva instancia de `Hora` que representa la resta de `otraHora` a la hora actual.
  Considerar cómo manejar el caso en que la hora actual es menor que `otraHora` (retornar una nueva hora con valores
  negativos o lanzar una excepción, documentando claramente la elección).

#### Métodos de Conversión

- `aSegundos()`: Retorna un valor entero que representa la hora actual convertida a la cantidad total de segundos.
- `desdeSegundos(int totalSegundos)`: Un método estático que recibe una cantidad total de segundos como argumento y
  retorna una nueva instancia de `Hora` correspondiente. Manejar correctamente la conversión a horas, minutos y
  segundos.

#### Métodos `equals()` y `hashCode()`

Implementar correctamente los métodos `equals(Object otroObjeto)` y `hashCode()` para permitir la comparación
significativa de objetos de esta clase.

Dos objetos `Hora` se consideran iguales si tienen los mismos valores de horas, minutos y segundos.

#### Opcionales adicionales

- Considerar la implementación de métodos para sumar o restar una cantidad específica de segundos, minutos u horas
  directamente a un objeto `Hora`.
- Implementar una sobrecarga del método `toString()` para ofrecer formatos alternativos (por ejemplo, incluyendo solo
  horas y minutos).

### [2.3] Rango

El objetivo de este ejercicio es implementar una clase llamada `Rango` similar a `range()` de Python. Esta clase
permitirá generar secuencias de números enteros dentro de un intervalo definido, con la posibilidad de especificar un
paso (incremento).

La clase `Rango` debe proporcionar la siguiente funcionalidad, similar a la de `range()` en Python, aceptando valores
negativos donde sea apropiado.

#### Representación Interna

Utilizar tres atributos privados de tipo entero:

- `inicio`: El valor inicial de la secuencia (inclusivo).
- `fin`: El valor final de la secuencia (exclusivo).
- `paso`: El incremento entre los números de la secuencia.

#### Constructores

- **Constructor con un Argumento (`fin`):**
   - Un constructor público que reciba un entero `fin`.
   - Debe inicializar la secuencia comenzando en `inicio = 0`, terminando en `fin` (exclusivo) y con un `paso = 1`.
   - Ejemplo de uso: `new Rango(5)` debería generar la secuencia 0, 1, 2, 3, 4.

- **Constructor con dos Argumentos (`inicio`, `fin`):**
   - Un constructor público que reciba dos enteros: `inicio` y `fin`.
   - Debe inicializar la secuencia comenzando en `inicio`, terminando en `fin` (exclusivo) y con un `paso = 1`.
   - Ejemplo de uso: `new Rango(2, 7)` debería generar la secuencia 2, 3, 4, 5, 6.

- **Constructor con tres Argumentos (`inicio`, `fin`, `paso`):**
   - Un constructor público que reciba tres enteros: `inicio`, `fin` y `paso`.
   - Debe inicializar la secuencia con los valores proporcionados.
   - Realizar las siguientes validaciones:
      - Si el `paso` es cero, debe lanzar una excepción, ya que esto resultaría en una secuencia infinita.

#### Métodos

**No está permitido convertir a arreglo para implementar las operaciones individuales.**

- `contiene`: Retorna un valor lógico indicando si un número pertenece o no al rango.
- `comoArreglo`: Debe retornar un arreglo con la secuencia construida.
- `longitud`: Devuelve cuántos elementos contiene la secuencia.
- `obtiene`: Retorna el i-ésimo valor de la secuencia.
- `toString`: Genera una representación de la secuencia contenida.

#### Métodos `equals()` y `hashCode()`

Implementar correctamente los métodos `equals(Object otroObjeto)` y `hashCode()` para permitir la comparación
significativa de objetos de esta clase.

## Ejemplo de Documentación Requerida

Es fundamental seguir este estilo de Javadoc para los métodos:

```java
/**
 * Representa una operación binaria que aplica una operación sobre dos operandos.
 * @contract.invar Los operandos nunca son null {@code operandoA != null && operandoB != null}
 */
abstract class OperacionBinaria extends Operacion {
    /**
     * Calcula el resultado de aplicar la operación sobre los dos operandos.
     * @return El resultado de la operación.
     * @contract.pre Los operandos deben tener valores válidos
     * @throws CalculadoraException Si ocurre un error durante el cálculo.
     * @contract.post El resultado es determinístico para los mismos operandos
     */
    public abstract long calcular();
}
```

La sección `{@code ...}` indica que los `...` sean tratados como código y no como etiquetas HTML. Usar notación "estilo"
código para los contratos es opcional.

## Tips IA

- **Visualización:** Pedir a la IA que genere un diagrama de clases en formato PlantUML para visualizar la jerarquía. Por
  ejemplo: "Genera el código PlantUML de un diagrama de clases para la jerarquía de Operaciones de la calculadora".
- **Identificación de Responsabilidades:** Si no estás seguro de dónde poner un método, preguntar: "¿En la jerarquía de
  Operaciones, dónde debería implementarse el método toString, en cada clase concreta o en las clases intermedias?".
- **Casos de Borde:** "Sugerime casos de prueba para una clase División que debe manejar la división por cero".
- **Refactorización:** Una vez que el código funcione, pegarlo y preguntar: "¿Cómo puedo reducir la duplicación de
  código en esta jerarquía de clases?".

## Reglas

Recuerden consultar las [reglas](../proyecto-gradle/config/reglas.md) generales del proyecto. En este TP prestaremos
especial atención a:

- `0x2xxx`: Diseño de clases y POO (herencia, clases abstractas, encapsulamiento).
- `0x1xxx`: Documentación exhaustiva de cada clase y método.
- `0x3xxx`: Manejo correcto de excepciones.
