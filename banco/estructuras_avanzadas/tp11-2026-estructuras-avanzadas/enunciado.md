# TP11 - Estructuras Avanzadas y Patrones

En esta práctica deberán construir un catálogo de **estructuras de datos avanzadas** desacoplando el contrato público de
la representación interna. El foco ya no está en una única familia lineal sino en un conjunto más amplio de
implementaciones: árboles, estructuras lineales soportadas por árboles, diccionarios, grafos y otras estructuras
especializadas.

La idea central del TP sigue siendo la misma que en el trabajo anterior: ofrecer **muchas opciones de implementación**
pero obligando a que compartan, **tanto como sea posible**, contratos comunes. Sobre esa base deberán aplicar patrones de
diseño para resolver problemas reales de configuración, recorrido, persistencia, balanceo, observación o almacenamiento.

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
class Exception #f4f4f4
class RuntimeException #f4f4f4
Exception <|-- UNRNException
RuntimeException <|-- UNRNRuntimeException
```

## Entrega

Para que el trabajo práctico sea considerado aprobado, deben implementarse obligatoriamente:

- **El núcleo común** definido en [`docs/interfaces.md`](docs/interfaces.md) y [`docs/excepciones.md`](docs/excepciones.md).
- **1 opción** del [Catálogo de Estructuras Avanzadas](docs/catalogo.md).
- **1 opción** del [Catálogo de Patrones](docs/patrones.md), aplicada sobre la estructura elegida.

La estructura elegida puede pertenecer a cualquiera de las familias del catálogo. Si implementan más de una, todas deben
respetar los contratos comunes correspondientes a su categoría.

Además, el TP incorpora un **nivel adicional de aplicación**: construir una **biblioteca reutilizable** apoyada en una o
más estructuras del catálogo. Este nivel no reemplaza la entrega mínima; la extiende. El detalle de opciones está en
[`docs/aplicaciones.md`](docs/aplicaciones.md).

## Requisitos Técnicos Stricto Sensu

- **Contratos comunes:** Toda estructura no lineal debe implementar `EstructuraAvanzada`. Si la estructura avanzada es
  lineal, debe reutilizar directamente las interfaces del TP10: `Lineal<T>`, `Posicional<T>`, `Dispensable<T>`,
  `Extremos<T>` y `Rotable<T>`, según corresponda. Además, cuando aplique, deberá implementar `ColeccionAvanzada<T>`,
  `Jerarquica<T>`, `ArbolOrdenado<T>`, `Asociativa<K, V>`, `Priorizable<T>`, `Grafo<V>` o `GrafoPesado<V>`.
- **Representación encapsulada:** Se prohíbe filtrar nodos internos, buckets, bloques, tablas, aristas físicas,
  matrices de adyacencia o punteros en la API pública.
- **Orden y comparación:** Las estructuras ordenadas deben recibir explícitamente su criterio de orden mediante
  `Comparator<T>` o documentar uso de orden natural. No se acepta lógica “hardcodeada”.
- **Hashing:** Las estructuras hash deben documentar su política de dispersión, colisión y redimensionamiento.
- **Recorridos:** Árboles y grafos deben definir de manera explícita qué recorridos soportan y en qué orden lógico
  entregan sus elementos o vértices.
- **Excepciones:** Es mandatorio utilizar la jerarquía de `docs/excepciones.md`. El uso de `RuntimeException` genérico,
  capturas silenciosas o retornos centinela en lugar de excepciones anula el ejercicio.
- **Nulos:** Salvo indicación expresa de una ficha, las estructuras no aceptan `null`.
- **Contratos:** Toda clase y todo método público deben documentarse con Javadoc, incluyendo `@contract.pre`,
  `@contract.post` y, cuando corresponda, `@contract.invar`.
- **Patrones:** El patrón elegido no puede romper el contrato público ni degradar sin justificación la complejidad
  esperada de las operaciones principales.
- **Aplicación de biblioteca:** Si resuelven el nivel adicional, debe tratarse de una biblioteca genérica y reusable. No
  se acepta modelado de dominio, UI, CLI, persistencia obligatoria ni lógica de negocio específica del mundo real.

## Organización de archivos

Cada ejercicio debe ubicarse en su propio paquete dentro de `src/main/java/ar/unrn/avanzadas`.

Ejemplo de organización:

```text
ar.unrn.avanzadas
├── interfaces
├── excepciones
├── arboles
├── secuencias
├── diccionarios
├── grafos
├── avanzadas
├── aplicaciones
└── patrones
```

## [1] Núcleo común de interfaces

Antes de elegir una ficha concreta del catálogo, deben construir el contrato base de la práctica.

- `Lineal<T>`, `Posicional<T>`, `Dispensable<T>`, `Extremos<T>`, `Rotable<T>`: contratos reutilizados sin redefinición
  desde TP10 para cualquier estructura avanzada cuyo comportamiento público siga siendo lineal.
- `EstructuraAvanzada`: contrato mínimo para estructuras avanzadas no lineales o sin equivalente directo en TP10.
- `ColeccionAvanzada<T>`: colección iterable con consulta de pertenencia.
- `Jerarquica<T>`: árbol o estructura con raíz, altura y recorridos.
- `ArbolOrdenado<T>`: especialización para árboles de búsqueda y variantes balanceadas.
- `Asociativa<K, V>`: diccionario o mapa clave-valor.
- `Priorizable<T>`: heap o cola de prioridad.
- `Grafo<V>`: contrato de vértices, aristas y recorridos.
- `GrafoPesado<V>`: especialización para grafos con pesos.
- Interfaces auxiliares para patrones, si corresponde, según [`docs/patrones.md`](docs/patrones.md).

Consulte la especificación formal en [`docs/interfaces.md`](docs/interfaces.md).

## [2] Catálogo de estructuras avanzadas

El detalle completo de las fichas está en [`docs/catalogo.md`](docs/catalogo.md).

Allí encontrarán consignas para implementar:

- árboles binarios y árboles balanceados;
- tries, heaps y árboles multiway;
- estructuras lineales montadas sobre árboles;
- diccionarios hash y ordenados;
- grafos dirigidos y no dirigidos;
- otras estructuras avanzadas de soporte, consulta o conectividad.

Cada ficha del catálogo indica:

- contrato mínimo a cumplir;
- restricciones de representación;
- operaciones críticas y casos de borde;
- patrones de diseño especialmente adecuados para esa estructura.

## [3] Catálogo de patrones

El catálogo de patrones está separado en [`docs/patrones.md`](docs/patrones.md) para que puedan combinarlo libremente con
la estructura elegida.

El objetivo no es “sumar diseño” al final, sino resolver un problema real:

- separar políticas de balanceo, hashing o recorrido;
- desacoplar almacenamiento físico y abstracción;
- encapsular construcción compleja;
- soportar snapshots, undo/redo o control de acceso;
- agregar observación, exportación o análisis sin romper el contrato principal.

## [4] Catálogo de aplicaciones de biblioteca

El catálogo de aplicaciones está en [`docs/aplicaciones.md`](docs/aplicaciones.md).

Este nivel pide construir una **biblioteca técnica**, no un sistema de dominio. La idea es usar las estructuras
implementadas para ofrecer un servicio reusable, testeable y desacoplado de cualquier caso de negocio particular.

Ejemplos válidos:

- un motor de autocompletado;
- un buffer de texto;
- un scheduler por prioridad;
- una biblioteca de caminos mínimos;
- un índice invertido genérico;
- un motor de consultas por rango.

Reglas del nivel:

- la biblioteca debe depender de contratos públicos, no de clases concretas ni de nodos internos;
- debe exponer una API propia, pequeña y coherente;
- debe documentar complejidades y pre/postcondiciones;
- debe incluir tests de integración sobre la API de biblioteca.

## Validación y documentación técnica

Para asegurar el cumplimiento de contratos, consulte:

- [`docs/interfaces.md`](docs/interfaces.md): contratos públicos y jerarquía de interfaces.
- [`docs/excepciones.md`](docs/excepciones.md): errores del dominio y cuándo lanzar cada uno.
- [`docs/catalogo.md`](docs/catalogo.md): fichas estructurales concretas.
- [`docs/patrones.md`](docs/patrones.md): patrones combinables con las fichas.
- [`docs/aplicaciones.md`](docs/aplicaciones.md): catálogo del nivel adicional de biblioteca.
- [`docs/medicion.md`](docs/medicion.md): apunte para medir tiempos y comparar una solución lineal contra una
  implementación con mejor estructura.

### Tests de contrato

Cada implementación concreta debe validarse con una batería de tests de contrato. Como mínimo:

- una suite abstracta para `EstructuraAvanzada`;
- una suite abstracta reutilizada de `Lineal<T>` / `Posicional<T>`, si la ficha elegida es lineal;
- una suite abstracta para `ColeccionAvanzada<T>`, si corresponde;
- una suite abstracta para `Jerarquica<T>` o `Asociativa<K, V>`, si corresponde;
- una suite abstracta para `Grafo<V>` o `Priorizable<T>`, si corresponde;
- tests específicos para los invariantes de la ficha elegida.
- si resuelven el nivel adicional, tests de integración sobre la API de la biblioteca.

La idea es que dos implementaciones distintas de una misma categoría puedan correr exactamente la misma suite de tests.

---

## Ejemplo de documentación de contratos

```java
/**
 * Inserta una clave en el árbol respetando su criterio de orden.
 *
 * @param clave valor a insertar.
 * @contract.pre clave != null
 * @contract.post contiene(clave)
 * @contract.post cardinalidad() == old.cardinalidad() + 1
 */
public void insertar(T clave) { ... }
```

## Reglas y tips

- **Regla 0x3006:** situaciones diferentes deben lanzar excepciones diferentes.
- **Regla 0x200D:** una estructura no debe mezclar representación, balanceo, persistencia, validación, recorridos,
  logging y caching en una sola clase.
- **Tip IA:** “Dame una batería de tests de contrato para dos implementaciones de `Asociativa<K, V>`: una hash y una
  ordenada”.
- **Tip IA:** “Mostrame cómo aplicar Strategy para desacoplar el balanceo de un árbol de búsqueda”.
- **Tip IA:** “Sugerime invariantes y casos de borde para un grafo dirigido con lista de adyacencia”.
