# TP4 - Arreglos y Archivos

Para considerar esta práctica como completa, es necesario implementar las funciones de la sección 1, al menos 
dos programas de la sección 2, y al menos dos funciones (y programas) de la sección 3.
El resto son opcionales.

## Forma de entrega

No es necesario cargar el informe de `dredd` al repositorio, ya que este se crea al momento de revisar la entrega.

- No olviden completar la plantilla con sus datos y agregar la descripción de cada función. Aunque `main` puede no tener
  este comentario, no está de más registrar que es lo que él `Scanner` recibe.
- Siempre que sea posible, los mensajes de commit deben ser descriptivos, **tratando** de evitar un único mensaje "TP
  resuelto"
- Implementen un `main` que haga un uso de las funciones implementadas, pueden utilizar un `Scanner`.
- La entrada y salida debe estar separada de la función que cumple la consigna, salvo que la consigna lo pida.
- No olviden la utilización de auto-formato, las herramientas de corrección le prestan atención
  a este tema.
- Puede ser necesario cambiar y ajustar la documentación de las funciones pedidas.
- Es posible hacer cambios en la forma de las funciones a implementar, pero para esto, indiquenló explicitamente
  en el comentario de documentación.
- No olviden crear Tests.

## Organización de los archivos

Vamos a aplicar un pequeño cambio en la forma de estructurar la práctica, ahora el grueso de lo que desarrollen,
estará en archivos que no contienen un `main`, por lo que su nombre cambia para reflejarlo.

1. En la clase `ar.unrn.Archivos`, enviar todas las funciones que interactuen con archivos, aquí se alojará lo más
   importante que deben de desarrollar.
2. En la clase `ar.unrn.Arreglos`, traigan las funciones de `ArregloApp` del TP3.
3. Y en la clase `ar.unrn.Ingreso`, las funciones para pedirle datos al usuario.

El objetivo de esta separación es mantener los respectivos `main` lo más simples posible.

### La estructura del archivo

La idea es trabajar con archivos de texto que contengan números enteros (`int` o `long`).

El archivo debe estar crea estructurado de la siguiente forma, un número por línea e indicando al principio cuantos
números contiene, ya que se utilizaran tests 'internos' que les haré llegar el dia de la fecha de entrega.

```
4
1
3
5
6
```

Esto sería el arreglo `{1, 3, 5, 6}`

### Extensión del archivo

Pueden utilizar `.txt`, pero también `.arreglo` que es más _bonito_.

### Rutas de archivos

Para evitar problemas y accidentes, usen solo rutas relativas a la ubicación del proyecto.
Para ello, **todas las llamadas** que involucren rutas deben comenzar con `"."`.

## [1] Funciones a desarrollar (`Archivos`)

Resuelvan estas funciones usando New Style IO (lo que vimos en clases.)

Es fundamental que el prototipo de las funciones no cambie, y que la implementación siga la especificación, ya que parte
de la evaluación consistirá en la ejecución de tests propios.

### [1.1] Cargar arreglo desde archivo 

```java
/**
 * Carga un arreglo de enteros desde un archivo.
 *
 * <p><b>Precondiciones:</b></p>
 * <ul>
 *   <li>{@code archivo} no debe ser {@code null}.</li>
 *   <li>El archivo debe existir y ser legible.</li>
 *   <li>El archivo debe tener el formato esperado: primera línea con la cantidad
 *       de elementos, seguida de un entero por línea.</li>
 *   <li>La cantidad de elementos del archivo debe coincidir con lo indicado en la primera línea</li>
 * </ul>
 *
 * <p><b>Postcondiciones:</b></p>
 * <ul>
 *   <li>Retorna un arreglo con exactamente la cantidad de elementos indicada en el archivo.</li>
 *   <li>Los valores del arreglo corresponden a los leídos del archivo, en el mismo orden.</li>
 *   <li>El archivo permanece sin modificaciones.</li>
 * </ul>
 *
 * @param archivo La ruta al archivo que contiene el arreglo.
 * @return Un arreglo de enteros con los datos leídos del archivo.
 * @throws IOException Sí ocurre un error durante la lectura del archivo.
 */
public static int[] cargar(Path archivo) throws IOException  
```

### [1.2] Escribir arreglo en archivo 

```java
/**
 * Guarda un arreglo de enteros en un archivo. Si el archivo ya existe, se sobrescribe.
 *
 * <p><b>Precondiciones:</b></p>
 * <ul>
 *   <li>{@code arreglo} no debe ser {@code null}.</li>
 *   <li>{@code archivo} no debe ser {@code null}.</li>
 *   <li>El directorio padre del archivo debe existir y tener permisos de escritura.</li>
 * </ul>
 *
 * <p><b>Postcondiciones:</b></p>
 * <ul>
 *   <li>El archivo contiene en la primera línea la cantidad de elementos del arreglo.</li>
 *   <li>Las líneas siguientes contienen un elemento por línea, en el mismo orden del arreglo.</li>
 *   <li>Si el archivo existía previamente, su contenido anterior es reemplazado.</li>
 *   <li>El arreglo original permanece sin modificaciones.</li>
 * </ul>
 *
 * @param arreglo El arreglo de enteros que se desea guardar.
 * @param archivo La ruta del archivo donde se guardarán los datos.
 * @throws IOException Si ocurre un error durante la escritura en el archivo.
 */
public static void escribir(int[] arreglo, Path archivo) throws IOException  
```

### [1.3] Actualizar posición en archivo _{Opcional}_

Esta función actualiza un valor específico dentro de un arreglo en archivo.

```java
/**
 * Actualiza un valor específico en una posición dada dentro de un arreglo almacenado en un archivo.
 *
 * <p><b>Precondiciones:</b></p>
 * <ul>
 *   <li>{@code archivo} no debe ser {@code null}.</li>
 *   <li>El archivo debe existir, ser legible y tener permisos de escritura.</li>
 *   <li>El archivo debe tener el formato esperado de arreglo.</li>
 *   <li>{@code posicion} debe ser mayor o igual a 0.</li>
 *   <li>{@code posicion} debe ser menor que la cantidad de elementos en el archivo.</li>
 * </ul>
 *
 * <p><b>Postcondiciones:</b></p>
 * <ul>
 *   <li>El elemento en la posición indicada es reemplazado por {@code valor}.</li>
 *   <li>La cantidad de elementos del arreglo permanece igual.</li>
 *   <li>Los demás elementos permanecen sin modificaciones.</li>
 * </ul>
 *
 * @param posicion El índice (basado en cero) del elemento a actualizar.
 * @param valor El nuevo valor que se asignará al elemento.
 * @param archivo La ruta del archivo que contiene el arreglo.
 * @throws IOException Si ocurre un error al leer o escribir el archivo.
 * @throws IndexOutOfBoundsException Si la posición está fuera de los límites válidos del arreglo.
 */
public static void actualizar(int posicion, int valor, Path archivo) throws IOException;
```

## [2] Programas a desarrollar

A diferencia de los prácticos anteriores, en este, los `main` van en archivos separados de las funciones
a implementar.

Importante, mantengan tan separado como sea posible lo que sea referido al arreglo en sí, de la parte de archivos.

Las entradas y salidas de los programas a desarrollar deben ser simples, los tests son más importantes.

### [2.1] `MuestraApp`: Mostrar el arreglo

Desarrollar un programa que muestre el arreglo contenido en un archivo, indicando:
- Si el archivo tiene la estructura correcta y si es posible cargarlo.
- Sí está ordenado y en qué dirección (reutilizar lógica de TP3)

Pueden usar `Files.probeContentType` para saber de qué tipo de archivo se trata y evitar aquellos que no
sean de texto.

**Salida de ejemplo**
```
{1, 3, 5, 6} -> ascendente
```

### [2.2] `MezclaApp`: Randomizador

Desarrollar un programa que mezcle un arreglo contenido en un archivo (reutilizar `Random` del TP3).

### [2.3] `LinealApp`: Generación lineal

Desarrollar un programa que permita crear un archivo con un determinado rango de números, indicando el nombre del
archivo, el valor inicial, el incremento y la cantidad.

### [2.4] `RandomApp`: Generación aleatoria

Desarrollar un programa que permita crear un archivo con una cantidad arbitraria de números, incluyendo opción
para fijar el rango de valores mínimo y máximo.

### [2.5] `OrdenaApp`: Ordenamiento de archivo

El programa debe pedir el nombre de un archivo 'origen', la dirección en la que se ordenará y guardar su contenido
en uno que sea llamado de la misma forma pero agregando `_ordenado`.

### [2.6] `EstadisticasApp`: Estadísticas del arreglo

Desarrollar un programa que muestre estadísticas completas de un arreglo en archivo
(reutilizar `sumar`, `promediar`, `maximo`, `minimo`, `valorMedio` del TP3):
- Cantidad de elementos
- Suma total
- Promedio
- Valor mínimo y máximo
- Valor medio (el más cercano al promedio de min y max)

**Salida de ejemplo**
```
Archivo: datos.arreglo
Elementos: 10
Suma: 55
Promedio: 5.5
Mínimo: 1
Máximo: 10
Valor medio: 5
```

### [2.7] `BuscaApp`: Búsqueda en archivo

Desarrollar un programa que permita buscar un valor en un archivo de arreglo (reutilizar `encontrar` del TP3).
El programa debe indicar:
- Si el valor fue encontrado.
- En qué posición(es) se encuentra.
- Si el archivo está ordenado, utilizar búsqueda binaria para mayor eficiencia.

**Salida de ejemplo**
```
Valor 5 encontrado en posición(es): 2, 7
```

### [2.8] `FiltroApp`: Filtrar arreglo

Desarrollar un programa que filtre un arreglo según un criterio y guarde el resultado en un nuevo archivo
(reutilizar `filtrarPares` del TP3 como base).
Criterios a soportar:
- Pares / Impares
- Mayores / Menores que un valor
- Rango de valores (entre mínimo y máximo)

El programa debe pedir el archivo origen, el criterio de filtro y el nombre del archivo destino.

### [2.9] `ConcatenaApp`: Concatenar archivos

Desarrollar un programa que tome dos archivos de arreglos y los concatene en un tercero.
El programa debe manejar correctamente el conteo total de elementos (reutilizar `redimension` del TP3).

**Ejemplo**
```
archivo1.arreglo: {1, 2, 3}
archivo2.arreglo: {4, 5, 6}
resultado.arreglo: {1, 2, 3, 4, 5, 6}
```

### [2.10] `InterseccionApp`: Intersección de archivos

Desarrollar un programa que calcule la intersección de dos archivos de arreglos
(reutilizar `interseccion` del TP3).
El resultado debe contener solo los elementos que aparecen en ambos archivos.

**Ejemplo**
```
archivo1.arreglo: {1, 2, 3, 4, 5}
archivo2.arreglo: {3, 4, 5, 6, 7}
resultado.arreglo: {3, 4, 5}
```

## [3] Funciones adicionales sobre arreglos (`Arreglos`)

Funciones nuevas que complementan las del TP3 y serán útiles para los programas anteriores.

Cada uno de estos, debe tener un `App` que le dé uso como los enunciados del ejercicio anterior.

### [3.1] Contar ocurrencias

Implementar una función que cuente cuántas veces aparece un valor en el arreglo.

```java
public static int contar(int[] arreglo, int valor)
```

### [3.2] Moda

Implementar una función que devuelva el valor que más veces aparece en el arreglo.
Si hay empate, devolver cualquiera de los valores con mayor frecuencia.

```java
public static int moda(int[] arreglo)
```

### [3.3] Mediana

Implementar una función que calcule la mediana del arreglo (el valor central cuando está ordenado).
Si el arreglo tiene cantidad par de elementos, devolver el promedio de los dos centrales.

```java
public static double mediana(int[] arreglo)
```

### [3.4] Desviación estándar

Implementar una función que calcule la desviación estándar de los valores del arreglo.

```java
public static double desviacionEstandar(int[] arreglo)
```

Fórmula: `√(Σ(xi - promedio)² / n)`

### [3.5] Diferencia simétrica

Implementar una función que devuelva los elementos que están en uno u otro arreglo, pero no en ambos.

```java
public static int[] diferenciaSimetrica(int[] arreglo1, int[] arreglo2)
```

**Ejemplo**
```
arreglo1: {1, 2, 3, 4}
arreglo2: {3, 4, 5, 6}
resultado: {1, 2, 5, 6}
```

### [3.6] Partir

Implementar una función que divida un arreglo en dos según un valor pivote.
El primer arreglo contendrá los valores menores al pivote, el segundo los mayores o iguales.

```java
public static int[][] partir(int[] arreglo, int pivote)
```

### [3.7] Intercalar

Implementar una función que intercale los elementos de dos arreglos.

```java
public static int[] intercalar(int[] arreglo1, int[] arreglo2)
```

**Ejemplo**
```
arreglo1: {1, 3, 5}
arreglo2: {2, 4, 6}
resultado: {1, 2, 3, 4, 5, 6}
```

### [3.8] Comprimir

Implementar una función que comprima un arreglo eliminando valores consecutivos repetidos.

```java
public static int[] comprimir(int[] arreglo)
```

**Ejemplo**
```
arreglo: {1, 1, 2, 2, 2, 3, 1, 1}
resultado: {1, 2, 3, 1}
```

### [3.9] Subarreglo

Implementar una función que extraiga una porción del arreglo entre dos índices.

```java
public static int[] subarreglo(int[] arreglo, int desde, int hasta)
```

### [3.10] Es palíndromo

Implementar una función que determine si un arreglo es palíndromo (se lee igual de izquierda a derecha
que de derecha a izquierda).

```java
public static boolean esPalindromo(int[] arreglo)
```

## Tips IA

¿Qué podemos hacer en este TP con la ayuda de los modelos LLM para aprender más?

- **Explicación de Errores:** Si `gradlew check` falla, pegá el error y pedí a la IA que te explique qué significa en
  términos de Java, en lugar de pedirle que lo arregle.
- **Puente C -> Java:** Consultá las diferencias conceptuales. Por ejemplo: "¿Cómo manejo archivos en Java comparado
  con C?" o "¿Qué diferencia hay entre `File` y `Path` en Java?".
- **Generación de Casos de Prueba:** Antes de programar, pedí a la IA que te sugiera casos de borde (edge cases) para un
  problema. Ejemplo: "¿Qué casos debería probar para una función que lee un arreglo desde archivo?".
- **Revisión de Estilo y Reglas:** Una vez que tu código funcione, pegalo y preguntá: "¿Cómo puedo mejorar este código
  para que cumpla mejor con las reglas de Checkstyle o PMD?" o "¿Es esta la forma más idomática de escribir esto en
  Java?".
- **Pseudocódigo y Lógica:** Si te trabás en la lógica, pedí que te explique el algoritmo en pasos
  lógicos o pseudocódigo, sin mostrarte el código final en Java.
- **Interpretación de Reportes:** Usá la IA para entender los reportes de herramientas como SpotBugs o JaCoCo. "¿Qué me
  está queriendo decir este reporte de cobertura de JaCoCo?".
- **Documentación:** Pedí ayuda para redactar Javadoc que sea claro y profesional siguiendo los estándares del lenguaje.

## Reglas

Las [reglas](config/reglas.md) están en revisión continua y las podemos conversar
en [Discussions](https://github.com/orgs/INGCOM-UNRN-PII/discussions), estas revisan una gran cantidad de detalles.

📖 **Ver todas las reglas en**: [`config/reglas.md`](config/reglas.md)

Las reglas están categorizadas con numeración hexadecimal:

- `0x0xxx`: Nomenclatura y formato general
- `0x1xxx`: Documentación y comentarios
- `0x2xxx`: Diseño de clases y POO
- `0x3xxx`: Manejo de excepciones
- `0x4xxx`: Testing
- `0x5xxx`: Estructuras de control
- `0x6xxx`: Restricciones de programación funcional
- `0xExxx`: Errores comunes (Error-Prone)

## Comando de verificación completo

Ejecuta todas las verificaciones y genera reporte consolidado:

```bash
./gradlew check analyzeAll
```

Este comando ejecuta en orden:

1. Limpieza del proyecto
2. **Compilación** (Error Prone + NullAway automático)
3. **Tests unitarios** (incluyendo ArchUnit para arquitectura)
4. **Cobertura de código** (JaCoCo)
5. **Análisis estático** (Checkstyle, PMD, SpotBugs)
6. **Verificación calidad de tests** (sin lógica condicional)
7. **Reporte consolidado** (Informe Dredd)
