# TP8 - Secuencias y Comportamientos

En esta práctica evoluciónaremos el concepto de "Arreglo Mágico" hacia una jerarquía de **Secuencias** que implementan
diversos comportamientos a través de interfaces especializadas. El objetivo es desacoplar la estructura de datos interna
del comportamiento externo, aplicando patrones de diseño (Observer, Visitor) y un manejo riguroso de excepciónes.

## Entrega

Para que el trabajo práctico sea considerado aprobado, deben implementarse obligatoriamente:

- **1 opción** del Nivel A (Arquitectura y Estructura)
- **1 opción** del Nivel B (Extensión y Comportamiento)

Consulte `./documentación/PATRONES.md` para la clasificación de los niveles.

### Requisitos Técnicos estrictos

- **Motor de Ejecución:** Es **MANDATORIO** utilizar la clase `ArregloDinamico<T>` desarrollada en el TP7. Antes de iniciar,
  el alumno debe validar su implementación mediante los tests de regresión ("Sanity Check") provistos. No se aceptarán
  entregas sobre motores que no cumplan con los contratos de `Indexable` y `Expandable`.
- **Excepciónes:** Es **MANDATORIO** utilizar la jerarquía de excepciónes de `ar.unrn.secuencias.excepciónes`. El uso de
  excepciónes genéricas o capturas silenciosas (`try-catch` vacío) anula el ejercicio.
- **Interfaces:** Cada clase debe implementar estrictamente las interfaces de `ar.unrn.secuencias.interfaces`. Se
  prohíbe la modificación de las firmas de los métodos definidos.
- **Invariantes y Documentación:** Documentar con Javadoc incluyendo Precondiciónes (`@contract.pre`) y
  Postcondiciónes (`@contract.post`). La secuencia debe mantener su integridad estructural ante cualquier excepción.

### Organización de los archivos

Cada ejercicio debe ubicarse en su propio paquete dentro de `src/main/java/ar/unrn.secuencias`.  
*Ejemplo:* `ar.unrn.secuencias.colecciónes`, `ar.unrn.secuencias.patrones`.

---

## [1] Secuencia Básica (Indexable y Expandible)

En `ar.unrn.secuencias.base`

Traigan la clase `ArregloDinamico<T>` del TP7 para que funcióne como el motor principal de la práctica, a esta
hay que introducirle algunos cambios y refinamientos.

* Constructores que reciban un `ArregloDinamico`, un `Indexable<T>` y `Expandable<T>`
* Debe implementar `Indexable<T>` y `Expandable<T>`
* **Manejo de Excepciónes:**
    * `modificar` y `obtener` deben lanzar `IndiceFueraDeRangoException` si el índice es inválido.
    * `agregar` debe lanzar `ElementoNuloException` si se intenta insertar un `null`.

## [2] Patrones de Diseño

Ver [Patrones](./documentación/patrones.md) e implementar un patrón de cada nivel (A y B).

## Validación y Documentación Técnica

Para asegurar el cumplimiento de los contratos, consulte la documentación detallada:

* **[Glosario de Excepciónes](./documentación/excepciónes.md):** Jerarquía y casos de uso de errores.
* **[Contratos de Interfaces](documentación/interfaces.md):** Definiciónes asertivas de comportamiento.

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

* **Regla 0x3006:** Asegúrese de que situaciónes diferentes lancen excepciónes diferentes. No use `RuntimeException`
  genérico.
* **Tip IA:** "¿Cómo puedo implementar el patrón Observer en Java para una lista genérica asegurando que los
  observadores no reciban nulos?"
