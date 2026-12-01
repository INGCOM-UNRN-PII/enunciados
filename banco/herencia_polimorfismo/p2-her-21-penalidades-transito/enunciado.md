# Penalidades de Tránsito e Historial de Conductor

Implementá `Infraccion` (abstracta), sus subclases y `HistorialConductor` en `ar.unrn`.

## Requisitos
- Clase abstracta `Infraccion(String patente, LocalDate fecha)`:
  - `patente` no nula ni en blanco, `fecha != null` (`IllegalArgumentException`).
  - `public abstract long calcularMultaCentavos();`
  - `public abstract int puntosDescontados();`
- Subclases:
  - `ExcesoVelocidad(String patente, LocalDate fecha, int kmExcedidos)`: `kmExcedidos > 0` (`IllegalArgumentException`). Multa: `kmExcedidos * 1500`. Puntos: si `kmExcedidos > 30` descuenta `8`; si no, `4`.
  - `EstacionamientoProhibido(String patente, LocalDate fecha)`: Multa `12000`, puntos `2`.
  - `SemaforoRojo(String patente, LocalDate fecha)`: Multa `45000`, puntos `10`.
- `HistorialConductor(String nombre)`:
  - `void registrarInfraccion(Infraccion infraccion)` (`infraccion != null`).
  - `long totalMultasCentavos()`.
  - `int totalPuntosDescontados()`.
  - `boolean licenciaSuspendida()`: `true` si `totalPuntosDescontados() >= 20`.
