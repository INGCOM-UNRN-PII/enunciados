# TP8 - Secuencias y Comportamientos

En esta práctica evolucionaremos el concepto de "Arreglo Mágico" hacia una jerarquía de **Secuencias** que implementan
diversos comportamientos a través de interfaces especializadas. El objetivo es desacoplar la estructura de datos interna
del comportamiento externo, aplicando patrones de diseño (Observer, Visitor) y un manejo riguroso de excepciones.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class EjemploUsoApp
  class MockExpandable<T>
}
package ar.unrn.secuencias.excepciones {
  class CapacidadExcedidaException <<exception>>
  class ComparadorNuloException <<exception>>
  class ConfiguracionInvalidaException <<exception>>
  class ElementoInvalidoException <<exception>>
  class ElementoNuloException <<exception>>
  class EstructuraVaciaException <<exception>>
  class IndiceFueraDeRangoException <<exception>>
  class SecuenciaException <<exception>>
  class SecuenciaNoModificableException <<exception>>
}
package ar.unrn.secuencias.interfaces {
  interface Almacenamiento<T>
  interface Buscable<T>
  interface Comando
  interface Dispensable<T>
  interface EstadoSecuencia<T>
  interface Expandable<T> {
    + agregar(T) : void
    + remover(int) : T
  }
  interface Indexable<T> {
    + modificar(int, T) : void
    + obtener(int) : T
    + largo() : int
  }
  interface Invertible<T>
  interface Memento
  interface Observable<T>
  interface Observador<T>
  interface Ordenable<T extends Comparable<T>>
  interface Ordenador<T extends Comparable<T>>
  interface SecuenciaFactory<T>
  interface Subdivisible<T>
  interface Validador<T>
  interface Visitable<T>
  interface Visitor<T,  R> {
    + visita(T) : void
    + resultado() : R
  }
}
class RuntimeException #f4f4f4
ElementoInvalidoException <|-- ElementoNuloException
Expandable <|.. MockExpandable
Indexable <|-- Buscable
Indexable <|-- Expandable
Indexable <|-- Invertible
Indexable <|-- Observable
Indexable <|-- Ordenable
Indexable <|-- Subdivisible
RuntimeException <|-- EstructuraVaciaException
RuntimeException <|-- SecuenciaException
SecuenciaException <|-- CapacidadExcedidaException
SecuenciaException <|-- ComparadorNuloException
SecuenciaException <|-- ConfiguracionInvalidaException
SecuenciaException <|-- ElementoInvalidoException
SecuenciaException <|-- IndiceFueraDeRangoException
SecuenciaException <|-- SecuenciaNoModificableException
EstadoSecuencia ..> Indexable
Observable ..> Observador
Observador ..> Observable
Ordenador ..> Indexable
SecuenciaFactory ..> Indexable
Visitable ..> Visitor
```

## Entrega

Para que el trabajo práctico sea considerado aprobado, deben implementarse obligatoriamente:

- **1 opción** del Nivel A (Arquitectura y Estructura)
- **1 opción** del Nivel B (Extensión y Comportamiento)

Consulte `./documentacion/PATRONES.md` para la clasificación de los niveles.

### Requisitos Técnicos Stricto Sensu

- **Motor de Ejecución:** Es MANDATORIO utilizar la clase `ArregloDinamico<T>` desarrollada en el TP7. Antes de iniciar,
  el alumno debe validar su implementación mediante los tests de regresión ("Sanity Check") provistos. No se aceptarán
  entregas sobre motores que no cumplan con los contratos de `Indexable` y `Expandable`.
- **Excepciones:** Es MANDATORIO utilizar la jerarquía de excepciones de `ar.unrn.secuencias.excepciones`. El uso de
  excepciones genéricas o capturas silenciosas (`try-catch` vacío) anula el ejercicio.
- **Interfaces:** Cada clase debe implementar estrictamente las interfaces de `ar.unrn.secuencias.interfaces`. Se
  prohíbe la modificación de las firmas de los métodos definidos.
- **Invariantes y Documentación:** Documentar con Javadoc incluyendo Precondiciones (@contract.pre) y Postcondiciones (
  @contract.post). La secuencia debe mantener su integridad estructural ante cualquier excepción.

### Organización de los archivos

Cada ejercicio debe ubicarse en su propio paquete dentro de `src/main/java/ar/unrn.secuencias`.  
*Ejemplo:* `ar.unrn.secuencias.colecciones`, `ar.unrn.secuencias.patrones`.

---

## [1] Secuencia Básica (Indexable y Expandible)

En `ar.unrn.secuencias.base`

Traigan la clase `ArregloDinamico<T>` del TP7 para que funcione como el motor principal de la práctica, a esta
hay que introducirle algunos cambios y refinamientos.

* Constructores que reciban un `ArregloDinamico`, un `Indexable<T>` y `Expandable<T>`
* Debe implementar `Indexable<T>` y `Expandable<T>`
* **Manejo de Excepciones:**
    * `modificar` y `obtener` deben lanzar `IndiceFueraDeRangoException` si el índice es inválido.
    * `agregar` debe lanzar `ElementoNuloException` si se intenta insertar un `null`.



## [2] Patrones de Diseño

Ver [Patrones](./documentacion/patrones.md) e implementar un patrón de cada nivel (A y B).

## Validación y Documentación Técnica

Para asegurar el cumplimiento de los contratos, consulte la documentación detallada:

* **[Glosario de Excepciones](./documentacion/excepciones.md):** Jerarquía y casos de uso de errores.
* **[Contratos de Interfaces](documentacion/interfaces.md):** Definiciones asertivas de comportamiento.

### Tests de Regresión

El proyecto incluye una suite de pruebas abstractas en `src/test/java/ar/unrn/secuencias/ContratoExpandableTest.java`.
El estudiante DEBE extender esta clase para validar su motor base (`ArregloDinamico`) antes de proceder con los
patrones. Consulta `MockExpandableTest.java` para ver un ejemplo de implementación de los tests.

---

## Ejemplo de Documentación de Contratos

```java
/**
 * Extrae el elemento superior de la pila.
 * @return El elemento removido.
 * @throws EstructuraVaciaException Si la pila no tiene elementos.
 * @contract.pre !estaVacia()
 * @contract.post largo() == old.largo() - 1
 */
public T remover() { ...}
```

## Reglas y Tips

* **Regla 0x3006:** Asegúrese de que situaciones diferentes lancen excepciones diferentes. No use `RuntimeException`
  genérico.
* **Tip IA:** "¿Cómo puedo implementar el patrón Observer en Java para una lista genérica asegurando que los
  observadores no reciban nulos?"
