# TP10 - Estructuras Lineales y Patrones

En esta práctica deberán construir un catálogo de **estructuras de datos lineales** desacoplando el contrato público de
la representación interna. El foco ya no está en una única estructura sino en una familia coherente de implementaciones:
pilas, colas, listas enlazadas, listas doblemente enlazadas, variantes circulares, estructuras sparse y unrolled, tanto
apoyadas en arreglos como en nodos.

La idea central del TP es que todas compartan, **tanto como sea posible**, una misma base de interfaces. Sobre esa base
deberán aplicar patrones de diseño para extender comportamiento, cambiar políticas internas o encapsular decisiones de
construcción.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn.excepciones {
  abstract class UNRNException
  abstract class UNRNRuntimeException
}
package ar.unrn.lineales.excepciones {
  class CapacidadExcedidaException <<exception>>
  class ConfiguracionInvalidaException <<exception>>
  class ElementoInvalidoException <<exception>>
  class ElementoNuloException <<exception>>
  class EstructuraLinealException <<exception>>
  class EstructuraNoModificableException <<exception>>
  class EstructuraVaciaException <<exception>>
  class IndiceFueraDeRangoException <<exception>>
  class OperacionNoSoportadaException <<exception>>
}
class Exception #f4f4f4
class RuntimeException #f4f4f4
ElementoInvalidoException <|-- ElementoNuloException
EstructuraLinealException <|-- CapacidadExcedidaException
EstructuraLinealException <|-- ConfiguracionInvalidaException
EstructuraLinealException <|-- ElementoInvalidoException
EstructuraLinealException <|-- EstructuraNoModificableException
EstructuraLinealException <|-- EstructuraVaciaException
EstructuraLinealException <|-- IndiceFueraDeRangoException
EstructuraLinealException <|-- OperacionNoSoportadaException
Exception <|-- UNRNException
RuntimeException <|-- UNRNRuntimeException
UNRNRuntimeException <|-- EstructuraLinealException
```

## Entrega

Para que el trabajo práctico sea considerado aprobado, deben implementarse obligatoriamente:

- **El núcleo común** definido en [`docs/interfaces.md`](docs/interfaces.md) y [`docs/excepciones.md`](docs/excepciones.md).
- **1 opción** del [Catálogo de Estructuras](docs/catalogo.md).
- **1 opción** del [Catálogo de Patrones](docs/patrones.md), aplicada sobre la estructura elegida.

La estructura elegida puede ser de la familia **sobre arreglos** o **sobre nodos**. Si resuelven más de una, todas deben
mantener el mismo contrato público común.

## Requisitos Técnicos Stricto Sensu

- **Interfaces comunes:** Todas las estructuras deben implementar `Lineal<T>`. Las de acceso posicional implementan
  además `Posicional<T>`. Las pilas y colas implementan `Dispensable<T>`. Las que expongan consulta de extremos deben
  implementar `Extremos<T>`.
- **Representación encapsulada:** Se prohíbe filtrar detalles físicos (`Object[]`, nodos, punteros, bloques) en la API
  pública.
- **Excepciones:** Es mandatorio utilizar la jerarquía de `docs/excepciones.md`. El uso de `RuntimeException` genérico,
  capturas silenciosas o retornos centinela en lugar de excepciones anula el ejercicio.
- **Nulos:** Salvo que una ficha del catálogo indique otra cosa, las estructuras no aceptan `null`.
- **Iteración:** Todas las implementaciones deben ser `Iterable<T>` y mantener orden lógico consistente. Si la estructura
  cambia estructuralmente, el iterador debe invalidarse mediante criterio *fail-fast* o política equivalente
  explícitamente documentada.
- **Contratos:** Toda clase y todo método público deben documentarse con Javadoc, incluyendo `@contract.pre`,
  `@contract.post` y, cuando corresponda, `@contract.invar`.
- **Patrones:** El patrón elegido no puede romper el contrato público de la estructura ni degradar sin justificación la
  complejidad esperada de las operaciones principales.

## Organización de archivos

Cada ejercicio debe ubicarse en su propio paquete dentro de `src/main/java/ar/unrn/lineales`.

Ejemplo de organización:

```text
ar.unrn.lineales
├── interfaces
├── excepciones
├── arreglos
├── nodos
├── patrones
└── aplicaciones
```

## [1] Núcleo común de interfaces

Antes de elegir una ficha concreta del catálogo, deben construir el contrato común de la práctica.

- `Lineal<T>`: contrato base para cualquier estructura lineal mutable e iterable.
- `Posicional<T>`: operaciones por índice lógico.
- `Dispensable<T>`: políticas de extracción por extremo, como FIFO o LIFO.
- `Extremos<T>`: consulta explícita de primero y último.
- Interfaces auxiliares de patrones, si corresponde, según [`docs/patrones.md`](docs/patrones.md).

Consulte la especificación formal en [`docs/interfaces.md`](docs/interfaces.md).

## [2] Catálogo de estructuras

El detalle completo de las fichas está en [`docs/catalogo.md`](docs/catalogo.md).

Allí encontrarán consignas para implementar:

- pilas y colas sobre arreglos;
- pilas y colas sobre nodos;
- listas enlazadas simples y dobles;
- variantes circulares;
- variantes sparse;
- variantes unrolled.

Cada ficha del catálogo indica:

- contrato mínimo a cumplir;
- restricciones de representación;
- operaciones críticas y casos de borde;
- patrones de diseño especialmente adecuados para esa estructura.

## [3] Catálogo de patrones

El catálogo de patrones está separado en [`docs/patrones.md`](docs/patrones.md) para que puedan combinarlo libremente con
la estructura elegida.

El objetivo no es “decorar” el ejercicio al final, sino resolver un problema real de diseño:

- aislar una política cambiante;
- agregar observación o auditoría;
- encapsular construcción compleja;
- soportar snapshots, undo/redo o cambios de estado;
- desacoplar contrato e implementación física.

## Validación y documentación técnica

Para asegurar el cumplimiento de contratos, consulte:

- [`docs/interfaces.md`](docs/interfaces.md): contratos públicos y jerarquía de interfaces.
- [`docs/excepciones.md`](docs/excepciones.md): errores del dominio y cuándo lanzar cada uno.
- [`docs/catalogo.md`](docs/catalogo.md): fichas estructurales concretas.
- [`docs/patrones.md`](docs/patrones.md): patrones combinables con las fichas.

### Tests de contrato

Cada implementación concreta debe validarse con una batería de tests de contrato. Como mínimo:

- una suite abstracta para `Lineal<T>`;
- una suite abstracta para `Posicional<T>`, si corresponde;
- una suite abstracta para `Dispensable<T>`, si corresponde;
- tests específicos para los invariantes de la ficha elegida.

La idea es que dos implementaciones distintas de la misma interfaz puedan correr exactamente la misma suite de tests.

---

## Ejemplo de documentación de contratos

```java
/**
 * Inserta un elemento en la posición indicada.
 *
 * @param indice posicion lógica base cero.
 * @param elemento valor a insertar.
 * @contract.pre indice >= 0 && indice <= largo() && elemento != null
 * @contract.post largo() == old.largo() + 1
 * @contract.post obtener(indice).equals(elemento)
 */
public void insertar(int indice, T elemento) { ... }
```

## Reglas y tips

- **Regla 0x3006:** situaciones diferentes deben lanzar excepciones diferentes.
- **Regla 0x200D:** la estructura no debe mezclar representación, validación, logging, persistencia y estrategia en una
  sola clase.
- **Tip IA:** “Dame una batería de tests de contrato para dos implementaciones de `Posicional<T>` que compartan la misma
  interfaz pero usen arreglo y nodos”.
- **Tip IA:** “Mostrame cómo aplicar Strategy para separar la política de crecimiento de una lista sobre arreglo”.
- **Tip IA:** “Sugerime invariantes y casos de borde para una lista unrolled genérica en Java”.
