# Sorteador de premios con generador aleatorio determinístico

Implementá en el paquete `ar.unrn`:

1. `FuenteAleatoria` (interfaz ya provista): `double siguienteFraccion();` (devuelve un valor en `[0.0, 1.0)`).
2. `Participante` (inmutable): `String nombre()`, `int boletos()` (`nombre` no vacío, `boletos > 0`, sino `IllegalArgumentException`).
3. `SorteadorPremios`:
   - Constructor `public SorteadorPremios(FuenteAleatoria fuente)` (`fuente == null` -> `IllegalArgumentException`).
   - `public String sortear(List<Participante> participantes)`:
     - Si `participantes == null || participantes.isEmpty()`, lanza `IllegalStateException`.
     - Calcula `totalBoletos`. Obtiene `double r = fuente.siguienteFraccion()`. Si `r < 0.0 || r >= 1.0`, lanza `IllegalStateException`.
     - Calcula `int objetivo = (int) (r * totalBoletos)` (en `0 .. totalBoletos - 1`) y recorre la lista acumulando boletos hasta que `acumulado > objetivo`, devolviendo el nombre del participante ganador.
