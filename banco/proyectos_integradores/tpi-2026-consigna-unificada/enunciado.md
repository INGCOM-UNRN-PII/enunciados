# TPI 2026 - Consigna Unificada de Cierre

Este TPI toma como base los conceptos de gestión de colecciones y patrones de `TP8-Patrones.md` y `TP9-2026-AGENDA.md`
(opcional).

El objetivo es cerrar la materia con un sistema más complejo, con historial de eventos,
reglas cruzadas y persistencia intercambiable.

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

## Forma de entrega

Para que el TPI sea considerado para evaluación, el proyecto debe cumplir con los estándares de calidad, estructura y entregables definidos en la [Rúbrica de Evaluación](./rubrica.md).

Los pilares fundamentales de la entrega son:
- **Entregables**: Inclusión de la plantilla de diseño (`DISEÑO.md`) y un punto de entrada (`Main`) funcional.
- **Calidad**: Cumplimiento de estándares de código (Checkstyle/PMD), arquitectura limpia y cobertura de tests.
- **Proceso**: Uso correcto de Git con mensajes descriptivos y atómicos.

### Trabajo en equipo

Este trabajo puede realizarse en equipos de hasta dos integrantes (aunque también es válida la entrega individual). En el caso de optar por el trabajo en equipo, se evaluará la participación equitativa de los miembros a través del historial de Git y se deberá justificar la división de responsabilidades en la documentación de diseño.

### Defensa

La defensa del trabajo consiste en una demostración funcional de los requerimientos y una explicación técnica detallada sobre los patrones de diseño aplicados y las decisiones arquitectónicas tomadas. La evaluación se regirá por los criterios definidos en la [Rúbrica de Evaluación](./rubrica.md), donde se detallan los niveles de desempeño esperados para cada área.

### Entrega

La entrega del trabajo debe ser:

- Para quienes defienden en el cuatrimestre, el 15/6 al mediodía 
- aquellos que por alguna razón no lleguen a defender, el día 18/6 al mediodía.

¿Como sé si puedo defender en el cuatrimestre?

1. ¿Están las correlativas en orden?
2. ¿Están las condiciones de la cátedra en orden?

## Condición de inicio obligatoria

Antes del TPI, deben existir implementados y reutilizables:

- TP8: motor secuencial (`ArregloDinamico<T>` o equivalente validado), interfaces y jerarquía de excepciónes.
- TP9 (si está hecho): núcleo `Agenda`/`Contacto` y patrones integrados.

No se acepta copiar código sin integración. Debe verse reutilización real (adaptadores, fachadas, composición,
estrategia compartida).

## Requisitos técnicos estrictos

- Paquete base: `ar.unrn.tpi`.
- Prohibido usar `getter` / `setter`.
- Prohibido usar programación funciónal (`->`, `::`).
- Reutilizar, cuando aplique:
    - `ArregloDinamico<T>`, `Indexable<T>`, `Expandable<T>`.
    - Excepciónes específicas del ecosistema TP8 (o TP9 si aplica).
    - Contratos con `@contract.pre` y `@contract.post`.
- El dominio no debe depender de una estructura concreta si eso impide intercambio de implementación.
- No se aceptan capturas genéricas o silenciosas (`catch (Exception)` / `catch` vacío).

## Núcleo obligatorio del TPI

El sistema debe resolver los siguientes niveles de agregación, garantizando que la lógica de dominio esté desacoplada de
la persistencia y la interfaz de usuario:

1. `MultiGestor`: Punto de entrada global. Administra el ciclo de vida de múltiples unidades de negocio. Debe permitir
   operaciones globales (métricas acumuladas, persistencia de todo el sistema).
2. `Unidad`: Contexto operativo principal. Cada unidad funciona de forma independiente (ej: una sucursal de logística,
   una aerolínea específica). Contiene su propia colección de ítems y actores.
3. `ItemOperativo`: Entidad central del dominio que sufre cambios de estado (ej: un `Vuelo`, un `Envio`, una `Tarea`).
   Posee un identificador único y un historial de eventos asociado.
4. `Actor`: Entidades que interactúan con los ítems (ej: `Pasajero`, `Cliente`, `Empleado`). Deben estar gestionados
   para evitar duplicidad dentro de la unidad.
5. `Historial`: Registro inmutable de sucesos. Cada vez que un `ItemOperativo` cambia o recibe una acción, se debe
   generar un evento que se almacene cronológicamente.

### API mínima esperada (adaptada al dominio)

El sistema debe exponer una interfaz clara que permita:

- **Gestión de Unidades**: Alta, baja y búsqueda de unidades por nombre o código.
- **Operaciones de Dominio**: Crear, cancelar o completar ítems operativos validando reglas de negocio (ej: no se puede
  cancelar un vuelo ya despegado).
- **Asociaciones Dinámicas**: Vincular actores a ítems (ej: asignar un chofer a un viaje) verificando precondiciones.
- **Consultas Complejas**: Listados filtrados y ordenados por al menos 2 criterios (ej: vuelos por fecha y por estado).
- **Métricas**: Cálculos en tiempo real (ej: porcentaje de ocupación, recaudación total por unidad).
- **Limpieza (Maintenance)**: Eliminación lógica o física de ítems antiguos o finalizados según políticas de la unidad.

## Reutilización de componentes previos (dos vías)

### Opción A - Con Agenda (si se realizó TP9)

Cada `Unidad` debe incorporar una agenda de actores reutilizando la lógica del TP9:

- Reutilización directa (`Agenda` + `Contacto`) o
- Adaptación de actores de dominio a contacto (`Adapter`/`Facade`).

Debe conservar invariantes de diseño (no duplicados, encapsulamiento, búsquedas consistentes).

### Opción B - Sin Agenda (o si no se realizó TP9)

Para anexos marcados como "sin agenda" o si el equipo no optó por el TP9:

- No usa la `Agenda` o el `Contacto` como modelo central.
- Reutilizar como mínimo 2 componentes de TP8 (`ArregloDinamico`, `Indexable`, `Expandable`, excepciónes, contratos).
- Reutilizar como mínimo 1 componente transversal o patrón de diseño similar a los propuestos en TP9 (infraestructura de
  persistencia, adaptadores, o estrategias de validación).
- Documentar explícitamente qué partes se reutilizan y por qué.

## Catálogo de Patrones

Para la implementación de los patrones, se dispone de un catálogo graduado por dificultad y propósito con ejemplos prácticos:

- **[Nivel A: Arquitectura y Estructura](./docs/patrones_nivel_a.md)**: Enfoque en la creación y composición (Adapter, Factory, Decorator, Facade).
- **[Nivel B: Comportamiento](./docs/patrones_nivel_b.md)**: Gestión de algoritmos y responsabilidades (Strategy, State, Observer, Command, Visitor).
- **[Nivel C: Optimización y Control](./docs/patrones_nivel_c.md)**: Estructuras complejas y eficiencia (Iterator, Composite, Flyweight).
- **[Nivel D: Sistemas Complejos](./docs/patrones_nivel_d.md)**: Infraestructura y desacoplamiento (Proxy, Mediator, Memento).

## Patrones obligatorios

Este TPI exige mayor profundidad en el diseño que los trabajos anteriores. Los requisitos mínimos son:

- **1 patrón de Nivel A** aplicado al núcleo.
- **2 patrones de Nivel B** aplicados a casos reales del dominio.

Al menos uno de los patrones elegidos debe estar integrado en el sistema de **Historial/Eventos** (ej: `Observer` para disparar registros, `State` para transiciones de ítems, o `Command` para auditar acciones). 

*Nota: El uso de patrones de niveles superiores (C o D) será valorado positivamente para alcanzar el nivel **Excelente** en la [Rúbrica de Evaluación](./rubrica.md).*

## Funcionalidades de cierre obligatorias

1. **Persistencia en disco** desacoplada (Memento/Strategy/Adapter).
2. **Auditoría** de operaciónes críticas (alta, baja, modificación de estado).
3. **Reportes** exportables o recorridos especializados sobre unidades e ítems.

## Dominios disponibles

Elegir uno de los siguientes anexos para aplicar la lógica del TPI. Cada archivo contiene las entidades y reglas
específicas de ese negocio:

### Dominios con gestión de Agenda de actores

*Uso intensivo de la lógica del TP9 para gestionar los participantes.*

- [Clínica Médica](consignas/con_agenda/TPI-clinica.md)
- [Logística de Envíos](consignas/con_agenda/TPI-logistica.md)
- [Gestión de Proyectos](consignas/con_agenda/TPI-proyectos.md)
- [Sistema de Vuelos](consignas/con_agenda/TPI-vuelos.md)
- [Biblioteca](consignas/con_agenda/TPI-biblioteca.md)
- [E-commerce](consignas/con_agenda/TPI-ecommerce.md)
- [Gestión de Energía](consignas/con_agenda/TPI-energia.md)
- [Juego: Mazmorras](consignas/con_agenda/TPI-juego-mazmorras.md)
- [Juego: Cartas](consignas/con_agenda/TPI-juego-cartas.md)
- [Hotelería](consignas/con_agenda/TPI-hoteleria.md)
- [Inmobiliaria](consignas/con_agenda/TPI-inmobiliaria.md)
- [Recursos Humanos](consignas/con_agenda/TPI-recursos-humanos.md)
- [Gestión de Eventos](consignas/con_agenda/TPI-eventos.md)
- [Seguros](consignas/con_agenda/TPI-seguros.md)

### Dominios sin gestión de Agenda (Transversales)

*Enfoque en métricas, sensores y flujo de datos sin necesidad de una agenda centralizada.*

- [Tránsito Inteligente](consignas/sin_agenda/TPI-transito-inteligente.md)
- [Manufactura Industrial](consignas/sin_agenda/TPI-manufactura.md)
- [Ciberseguridad (SOC)](consignas/sin_agenda/TPI-ciberseguridad-soc.md)
- [Educación Virtual](consignas/sin_agenda/TPI-educacion-virtual.md)
- [Mercado Financiero](consignas/sin_agenda/TPI-mercado-financiero.md)
- [Telecomunicaciones y Red](consignas/sin_agenda/TPI-telecom-red.md)
- [Monitoreo Ambiental](consignas/sin_agenda/TPI-monitoreo-ambiental.md)
- [Cadena de Frío](consignas/sin_agenda/TPI-cadena-frio.md)
- [Riesgo Crediticio](consignas/sin_agenda/TPI-riesgo-crediticio.md)
- [Distribución de Agua](consignas/sin_agenda/TPI-distribucion-agua.md)

### Dominio libre

Se permite la propuesta de un dominio propio, siempre que cumpla con los siguientes requisitos de complejidad:

1. **Mapeo de Entidades**: Debe identificar claramente qué representan el `MultiGestor`, la `Unidad`, el `ItemOperativo`
   y el `Actor` en su dominio.
2. **Jerarquía de Estados**: El `ItemOperativo` debe tener al menos 3 estados posibles y transiciones reguladas por
   reglas de negocio.
3. **Métricas**: Debe proponer al menos 2 cálculos estadísticos significativos para el dominio.
4. **Validación Previa**: El equipo debe presentar un breve resumen (5 líneas) del dominio elegido al docente para
   asegurar que el nivel de complejidad sea equivalente a los dominios predefinidos.

Independientemente del dominio (predefinido o libre), se deben respetar todos
los [Requisitos técnicos estrictos](#requisitos-técnicos-estrictos) y [Patrones obligatorios](#patrones-obligatorios).

## Validación y documentación técnica

- Ejecutar y adaptar tests de regresión de TP8 (y TP9 si aplica) para demostrar reutilización.
- Agregar tests del dominio elegido, patrones y persistencia.
- Documentar pre/postcondiciónes y excepciónes específicas.
- Cada situación excepciónal relevante debe tener su excepción propia.

## Regla de cierre

Una solución con clases anémicas, listas concretas sin abstracción y lógica centralizada en un único objeto
**no aprueba**. El TPI debe mostrar diseño orientado a objetos, reutilización real y extensibilidad sustentada
por patrones.
