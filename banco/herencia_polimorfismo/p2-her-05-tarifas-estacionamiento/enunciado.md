# Tarifas de Estacionamiento

Implementá `Vehiculo` (abstracta) con `patente` y `abstract double tarifaPorHora()`.
Subclases:
- `Moto`: `$500/hora`.
- `Auto`: `$1000/hora`.
- `Camioneta(String patente, boolean dobleCabina)`: `$1500/hora`, o `$1800/hora` si `dobleCabina` es `true`.
- `Estacionamiento`: `double calcularEstadia(Vehiculo v, int horas)` (`horas >= 1`, si `horas >= 12` aplica 20% de descuento sobre el total).
