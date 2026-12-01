# TP7 - Arreglos Mágicos

En esta práctica profundizaremos en el uso de arreglos genéricos y dinámicos, aplicando conceptos de polimorfismo,
interfaces (`Comparable`, `Comparator`) e introduciendo patrones de filtrado. El objetivo es construir una estructura
de datos flexible y utilizarla para gestionar colecciones de objetos complejos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn.arreglos {
  interface Filtrator<T> {
    + cumple(T) : boolean
  }
}
```

## Entrega

Para que el trabajo práctico sea considerado completo, deben implementarse:

- **Los puntos 1 al 3** completos de la sección de Arreglos.
- **1 opción** de la sección [[5] Filtrado y Comparación](#5-filtrado-y-comparación).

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
*Ejemplo:* `ar.unrn.arreglos.basico`, `ar.unrn.arreglos.dinamico`, `ar.unrn.catalogo`.

---

## [1] Arreglo Genérico

En el paquete `ar.unrn.arreglo.basico`, creen la clase `ArregloGenérico` con el mismo comportamiento base que un arreglo
común, pero que pueda almacenar cualquier tipo de referencia `T`.

* Constructor que recibe un arreglo de `T`
* Constructor con tamaño
* Constructor de copia
* `obtener`, equivalente a `[]` del lado derecho.
* `modificar`, equivalente a `[]` del lado izquierdo.
* `comoArreglo` que devuelve un `T[]` con la copia del arreglo interno.
* `largo`, equivalente a `length`
* `toString`, entre llaves y separados por comas. (x ej. `{1, 2, 3}`)
* `filtrar`, que recibe un objeto de tipo `Filtrator<T>` y retorna un nuevo arreglo con los elementos que cumplen.

Recuerden que los arreglos de `Object` pueden contener elementos como `null`, pero el largo del
arreglo no depende de los elementos que estén o no presentes en el arreglo.

Debe implementar la interfaz `Iterable` y la implementación del `Iterator` como clase interna anónima,
sin el método `remove`.

- [`Iterator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Iterator.html)
- [`Iterable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Iterable.html)

* Implementen una sobrecarga sobre la funcionalidad de `Iterable`, de forma que reciba un `Rango` como argumento para
  recorrer la estructura siguiendo los números generados por esta clase, aplicando el criterio **Fail-Fast** si el
  `Rango` no es compatible con el `Arreglo`.

## [2] Arreglo Dinámico

Crear una clase, llamada `ArregloDinamico` que extienda el arreglo del punto anterior para que el
mismo funcione como el explicado en clase.

Operaciones para agregar:

* `insertar`, este método modifica el arreglo interno agregando un nuevo lugar.
* `borrar`, este método modifica el arreglo interno eliminando el lugar del elemento indicado.
* `redimensionar`, este método protegido centraliza las manipulaciones del arreglo interno.

## [3] Arreglo Ordenable

Crear una clase de `ArregloDinamico` llamada `ArregloOrdenable` que acepte elementos `Comparable`
[`Comparable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Comparable.html)

Agreguen también, un método que reciba un [
`Comparator`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Comparator.html)
para ordenar con un criterio arbitrario.

### Operaciones para agregar:

* `ordenar`, este método utiliza el método `compareTo` definido en `Comparable` para ordenar de menor a mayor
  lo que sea que contenga.

## [4] Incisos de arreglos avanzados (y completamente opcionales)

### [4.1]: Arreglo Centrado

Crear una clase, llamada `ArregloCentrado` que extienda `ArregloDinamico`, para que funcione como
el arreglo descrito en clases.

* `balancear`, esta operación protegida copia los elementos para que los márgenes sean iguales o
  con una diferencia de 1 entre sí.
* `empujar`, agrega un elemento del lado izquierdo
* `tomar`, extrae un elemento del lado derecho.

### [4.1] Arreglo Fragmentado

Extiendan la clase de `ArregloDinamico` para implementar el `ArregloFragmentado` que fue
comentado en clases.

---

## [5] Filtrado y Comparación

El objetivo de esta sección es aplicar las estructuras desarrolladas anteriormente para gestionar colecciones de
objetos, permitiendo realizar búsquedas filtradas y ordenamientos por múltiples criterios.

Elegir **una** de las siguientes opciones para implementar y crear un `main`.

### Opción A: Catálogo de Películas

Gestionar una colección de películas. Cada película tiene: título, año de estreno, género y puntaje (1-10).

- **Filtrado:** Por género, por año (exacto o rango), o por puntaje mínimo.
- **Ordenamiento:** Por título (alfabético), por año (cronológico), o por puntaje (descendente).

### Opción B: Sistema de Gestión de Empleados

Gestionar los empleados de una empresa. Cada empleado tiene: nombre, legajo, departamento y salario.

- **Filtrado:** Por departamento, por salario mayor a X, o por nombre que comience con una letra.
- **Ordenamiento:** Por nombre, por legajo, o por salario (menor a mayor).

### Opción C: Inventario de Biblioteca

Gestionar libros de una biblioteca. Cada libro tiene: título, autor, ISBN y cantidad de páginas.

- **Filtrado:** Por autor, por libros con más de X páginas, o por títulos que contengan una palabra clave.
- **Ordenamiento:** Por autor, por título, o por cantidad de páginas.

---

## Ejemplo de Documentación Requerida

Es fundamental seguir este estilo de Javadoc para los métodos:

```java
/**
 * Inserta un elemento en una posición específica, desplazando los elementos existentes.
 * @param elemento El elemento a insertar.
 * @param posicion La posición donde se desea insertar.
 * @contract.pre posicion >= 0 && posicion <= largo()
 * @contract.post largo() incrementa en 1 y el elemento en posicion es igual al parámetro.
 */
public void insertar(T elemento, int posicion) { ...}
```

## Tips IA

- **Interfaces Genéricas:** Pedir a la IA ejemplos de cómo implementar una interfaz de filtrado genérica: "¿Cómo puedo
  implementar un patrón Strategy para filtrar elementos en un arreglo genérico en Java?".
- **Comparadores:** "Generame ejemplos de `Comparator` en Java para una clase `Pelicula` que permitan ordenar por
  múltiples atributos".
- **Casos de Borde:** "Sugerime tests unitarios para un arreglo dinámico cuando se intenta borrar un elemento de un
  arreglo vacío".

## Reglas

Recuerden consultar las [reglas](../proyecto-gradle/config/reglas.md) generales del proyecto. En este TP prestaremos
especial atención a:

- `0x2xxx`: Diseño de clases y POO (herencia, polimorfismo, interfaces).
- `0x1xxx`: Documentación exhaustiva y contratos.
- `0x4xxx`: Uso correcto de Generics.
