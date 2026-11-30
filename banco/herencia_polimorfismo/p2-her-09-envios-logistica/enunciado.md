# Envíos Logísticos

Implementá `Envio` (abstracta) con `pesoKg` (`> 0`), `abstract double calcularCosto()` y `abstract int diasEstimados()`.
Subclases:
- `EnvioLocal(double pesoKg)`: costo `1000 + pesoKg * 100`, 1 día.
- `EnvioNacional(double pesoKg, int distanciaKm)`: costo `2000 + pesoKg * 150 + distanciaKm * 5`, días `1 + (distanciaKm / 500)`.
- `EnvioInternacional(double pesoKg, double arancelFijo)`: costo `5000 + pesoKg * 800 + arancelFijo`, 7 días.
