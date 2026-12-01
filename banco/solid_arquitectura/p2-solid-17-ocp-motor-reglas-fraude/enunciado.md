# OCP — Motor extensible de detección de fraude

Implementá en `ar.unrn` un motor de evaluación de fraude abierto a nuevas reglas sin modificar el evaluador principal.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ReglaFraude {
    + puntajeRiesgo(Transaccion) : int
    + nombre() : String
  }
  class EvaluadorFraude {
    + <<create>> EvaluadorFraude(List<ReglaFraude>, int)
    + evaluar(Transaccion) : ResultadoFraude
  }
  class ReglaHorarioNocturno {
    + <<create>> ReglaHorarioNocturno(int, int, int)
    + puntajeRiesgo(Transaccion) : int
    + nombre() : String
  }
  class ReglaMontoAlto {
    + <<create>> ReglaMontoAlto(double, int)
    + puntajeRiesgo(Transaccion) : int
    + nombre() : String
  }
  class ReglaPaisRestringido {
    + <<create>> ReglaPaisRestringido(Set<String>, int)
    + puntajeRiesgo(Transaccion) : int
    + nombre() : String
  }
  class ResultadoFraude <<record>>
  class Transaccion <<record>>
}
ReglaFraude <|.. ReglaHorarioNocturno
ReglaFraude <|.. ReglaMontoAlto
ReglaFraude <|.. ReglaPaisRestringido
EvaluadorFraude ..> ReglaFraude
EvaluadorFraude ..> ResultadoFraude
EvaluadorFraude ..> Transaccion
ReglaFraude ..> Transaccion
ReglaHorarioNocturno ..> Transaccion
ReglaMontoAlto ..> Transaccion
ReglaPaisRestringido ..> Transaccion
```

## Especificación

1. `Transaccion` (record): `(String id, double monto, int horaDelDia, String paisOrigen)`.
   - Validar `id` y `paisOrigen` no nulos ni en blanco, `monto > 0`, `horaDelDia` entre 0 y 23 inclusive.
2. `ReglaFraude` (interfaz):
   - `int puntajeRiesgo(Transaccion tx)` (devuelve 0 si no dispara, o un puntaje positivo si detecta riesgo).
   - `String nombre()`
3. Implementaciones de `ReglaFraude`:
   - `ReglaMontoAlto(double umbral, int puntaje)`: si `tx.monto() > umbral` devuelve `puntaje`, sino 0.
   - `ReglaHorarioNocturno(int horaInicio, int horaFin, int puntaje)`: si `tx.horaDelDia() >= horaInicio && tx.horaDelDia() <= horaFin` devuelve `puntaje`, sino 0.
   - `ReglaPaisRestringido(Set<String> paises, int puntaje)`: si `paises.contains(tx.paisOrigen())` devuelve `puntaje`, sino 0.
4. `ResultadoFraude` (record): `(int puntajeTotal, boolean bloqueada, List<String> reglasDisparadas)`.
5. `EvaluadorFraude`:
   - Constructor `EvaluadorFraude(List<ReglaFraude> reglas, int umbralBloqueo)`.
   - `ResultadoFraude evaluar(Transaccion tx)`: suma los puntajes de todas las reglas; si el puntaje de una regla es `> 0`, agrega su `nombre()` a `reglasDisparadas` (en orden). `bloqueada` es `true` cuando `puntajeTotal >= umbralBloqueo`.
