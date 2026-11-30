# TP9 - Agenda con Patrones

En esta práctica la `Agenda` deja de ser una colección simple de contactos y pasa a ser un sistema extensible. La
resolución debe **obligar el uso de patrones de diseño** y **reutilizar todo lo posible del TP8**: motor de
secuencias, interfaces, excepciónes, contratos y tests de regresión cuando correspondan. La base conceptual de esta
consigna es `TP8-patrones.md`.

## Forma de entrega

- No olviden completar la plantilla con sus datos y agregar la descripción de cada función.
- Siempre que sea posible, los mensajes de commit deben ser descriptivos.
- Implementen un `main` que permita usar la solución desarrollada.
- La entrada y salida debe estar separada de la lógica del dominio, salvo que la consigna pida otra cosa.
- No olviden la utilización de auto-formato.
- Puede ser necesario completar, cambiar y ajustar la documentación de las funciónes pedidas.
- Si cambian firmas o decisiónes importantes del diseño, documenten la razón explícitamente.
- No olviden crear Tests.

Para que el trabajo práctico sea considerado aprobado, deben implementarse obligatoriamente:

- El núcleo de `Contacto` y `Agenda`.
- **1 patrón del Nivel A**.
- **1 patrón del Nivel B**.
- **1 implementación opciónal** resuelta también con patrones o reutilizando uno de los ya incorporados.

La solución debe mostrar colaboraciónes entre objetos. No se acepta resolver todo con una única clase `Agenda`
sobrecargada de condicionales y estructuras concretas.

## Requisitos técnicos estrictos

- Utilicen el paquete base `ar.unrn.agenda`.
- No está permitido el uso de métodos `getter` / `setter`.
- Recuerden no utilizar programación funciónal (`->`, `::`).
- Reutilicen, siempre que sea posible, las abstracciónes y estructuras del TP8. En particular:
  - `ArregloDinamico<T>` o el motor equivalente que ya hayan validado.
  - Interfaces de comportamiento ya definidas en la práctica anterior.
  - Jerarquía de excepciónes propias, evitando `Exception` y `RuntimeException`.
  - Contratos documentados con `@contract.pre` y `@contract.post`.
- Si traen código del TP8, deben conservar sus invariantes y demostrarlo con tests.
- La `Agenda` no debe depender directamente de una estructura concreta si esto impide reutilizar o intercambiar la
  implementación.

## Organización sugerida

Cada parte puede vivir en su propio paquete dentro de `src/main/java/ar/unrn/agenda`.

Ejemplos:

- `ar.unrn.agenda.modelo`
- `ar.unrn.agenda.patrones`
- `ar.unrn.agenda.grupos`
- `ar.unrn.agenda.persistencia`
- `ar.unrn.agenda.excepciónes`

## [1] Núcleo obligatorio

### `Contacto`

Representa un contacto inmutable e individual en la agenda, con nombre, apellido, dirección de email, fecha de
nacimiento y fecha de último contacto.

Comportamiento mínimo:

- Constructor parametrizado o método(s) de fábrica si la construcción se vuelve compleja.
- Igualdad y `hashCode`.
- Override de `toString` y una sobrecarga o variante con opciónes de formato.
- `Comparable` con un criterio base de ordenamiento.
- Un `Comparator` por cada atributo relevante.
- Un método estático para crear un `Contacto` aleatorio o de prueba.

### `Agenda`

Gestiona la colección de `Contacto` y su propietario.

Comportamiento mínimo:

- `public Agenda()`
- `public void agregarContacto(Contacto contacto)`
- `public boolean eliminarContacto(String email)`
- `public Indexable<Contacto> buscarContactoPorNombre(String nombre)`
- `public Contacto buscarContactoPorEmail(String email)`
- Sin alterar el orden interno:
  - `public Indexable<Contacto> listarContactosOrdenadosPorNombreApellido()`
  - `public Indexable<Contacto> listarContactosOrdenadosPorApellidoNombre()`
  - `public Indexable<Contacto> listarContactosOrdenadosPorFechaDeNacimiento()`
- `public int cantidadTotalDeContactos()`
- `public boolean verificarExistenciaDeContacto(String email)`
- `public void limpiarAgenda()`

Restricciónes del núcleo:

- No duplicar contactos.
- No exponer el estado interno de la agenda.
- La colección interna debe poder apoyarse en una implementación reutilizada del TP8 o en un adaptador sobre ella.

## [2] Patrones obligatorios

Deben implementar **un patrón de cada nivel (A y B)**, tomando la clasificación de `TP8-patrones.md`.

### Nivel A - Arquitectura y estructura

Debe aparecer en el núcleo obligatorio de la agenda.

Aplicaciónes posibles:

- `Adapter` para reutilizar el motor del TP8 como almacenamiento de contactos implementado con Java Collections.
- `Factory Method` o `Abstract Factory` para construir variantes de `Contacto`, `Agenda` o repositorios.
- `Decorator` para agregar vistas derivadas, filtros o validaciónes sin romper la implementación base.

### Nivel B - Extensión y comportamiento

Debe permitir agregar comportamiento sin degradar el núcleo.

Aplicaciónes posibles:

- `Observer` para notificar altas, bajas o modificaciónes relevantes.
- `Visitor` para exportaciónes, reportes o recorridos especializados.
- `Strategy` para criterios de búsqueda, ordenamiento, persistencia o formateo.
- `Command` para encapsular operaciónes de la agenda.

Requisitos sobre los patrones:

- Deben verse en el diseño, no solo en el nombre de las clases.
- Deben intervenir en casos de uso reales del dominio `Agenda`.
- Si reutilizan una implementación del TP8, deben adaptarla al nuevo dominio, no copiarla sin integración.

## [3] Implementaciónes opciónales

Implementen **al menos una** de las siguientes extensiónes. No reemplazan los patrones obligatorios: deben integrarse
con ellos o incorporar uno nuevo de manera coherente.

### Clasificación de contactos

Representa categorías como "Personal", "Trabajo" o "Familia". La `Agenda` debe poder agrupar contactos por
clasificación sin duplicarlos.

Patrones sugeridos: `Strategy`, `Decorator`, `Composite`.

### `GrupoContactos`

Representa una colección nombrada de contactos dentro de la agenda, por ejemplo "Amigos de la infancia" o
"Equipo de proyecto".

Implementar `agregar` / `quitar` / `contiene`.

Patrones sugeridos: `Composite`, `Command`, `Iterator`.

### Almacenamiento persistente

Guarden la `Agenda` en disco para que la información pueda recuperarse al reiniciar el programa, sin usar getters,
setters ni persistencia automática de Java.

Patrones sugeridos: `Memento`, `Strategy`, `Adapter`, `Visitor`.

## Validación y documentación técnica

- Si reutilizan estructuras del TP8, ejecuten nuevamente sus tests de regresión o adapten esos tests al nuevo contexto.
- Agreguen tests específicos para los patrones elegidos y para la implementación opciónal.
- Documenten precondiciónes, postcondiciónes y excepciónes lanzadas.
- Cada situación excepciónal debe tener su excepción específica.

## Regla de cierre

Una entrega que resuelva la agenda _solamente_ con `ArrayList`, comparadores sueltos y lógica centralizada en un único
objeto **no cumple la consigna**, aunque funcióne. El objetivo del TP9 es demostrar reutilización y diseño con
patrones sobre un dominio concreto.
