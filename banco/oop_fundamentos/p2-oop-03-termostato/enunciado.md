# Termostato de Climatización

Implementá la clase `Termostato` en `ar.unrn` que controle la temperatura objetivo dentro de un rango permitido.

## Requisitos
- Constructor `Termostato(double temperaturaInicial, double minObjetivo, double maxObjetivo)`:
  - `minObjetivo < maxObjetivo` (si no, `IllegalArgumentException`).
  - Inicia apagado, con `temperaturaObjetivo` igual al punto medio `(minObjetivo + maxObjetivo) / 2.0`.
- `void encender()` y `void apagar()`.
- `boolean estaEncendido()`.
- `void fijarObjetivo(double objetivo)`: si `objetivo < minObjetivo || objetivo > maxObjetivo`, lanzá `IllegalArgumentException`.
- `void actualizarTemperaturaAmbiente(double nuevaTemp)`.
- `boolean necesitaCalefaccion()`: `true` solo si está encendido y `temperaturaActual < temperaturaObjetivo - 0.5`.
- `boolean necesitaRefrigeracion()`: `true` solo si está encendido y `temperaturaActual > temperaturaObjetivo + 0.5`.
- `double temperaturaActual()` y `double temperaturaObjetivo()`.
