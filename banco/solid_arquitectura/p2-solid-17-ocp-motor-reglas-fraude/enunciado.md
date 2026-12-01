# OCP — Motor extensible de detección de fraude

Implementá en `ar.unrn` un motor de evaluación de fraude abierto a nuevas reglas sin modificar el evaluador principal.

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
