# Tanque de Combustible

Implementá la clase `TanqueCombustible` en `ar.unrn` que controle carga, consumo por kilómetro y autonomía restante.

## Requisitos
- Constructor `TanqueCombustible(double capacidadLitros, double consumoLitrosCada100Km)`:
  - Ambos `> 0` (`IllegalArgumentException`). Inicia vacío (`0.0` litros).
- `double cargar(double litros)`: `litros > 0` (`IllegalArgumentException`). Carga hasta `capacidadLitros` y retorna el excedente no cargado (`0.0` si entró todo).
- `void recorrer(double kilometros)`: `kilometros > 0` (`IllegalArgumentException`). Calcula `necesario = (kilometros / 100.0) * consumoLitrosCada100Km`. Si `necesario > nivelActual()`, lanzá `IllegalStateException` sin consumir.
- `double nivelActual()`, `double autonomiaRestanteKm()`, `double porcentajeLlenado()`.
