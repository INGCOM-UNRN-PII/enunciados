# Motor de torneos deportivos y tabla de posiciones

Implementá en el paquete `ar.unrn` un motor de torneos de fútbol:

- `PosicionEquipo`: clase o record con `nombre`, `puntos`, `partidosJugados`, `golesFavor`, `golesContra` y método `int diferenciaGol()`.
- `Torneo`:
  - `void inscribirEquipo(String nombre)`: si es nulo/vacío o ya existe, lanza `IllegalArgumentException`.
  - `void registrarPartido(String local, String visitante, int golesLocal, int golesVisitante)`:
    - Valida que ambos equipos estén inscriptos, sean distintos y los goles sean `>= 0`.
    - Asigna 3 puntos al ganador, 1 a cada uno en empate, 0 al perdedor.
  - `List<PosicionEquipo> tablaPosiciones()`: devuelve la tabla ordenada por:
    1. Mayor `puntos`
    2. Mayor `diferenciaGol()`
    3. Mayor `golesFavor`
    4. Orden alfabético ascendente por `nombre`

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class PosicionEquipo <<record>> {
    + diferenciaGol() : int
  }
  class Torneo {
    + inscribirEquipo(String) : void
    + registrarPartido(String, String, int, int) : void
    + tablaPosiciones() : List<PosicionEquipo>
  }
}
Torneo ..> PosicionEquipo
```
