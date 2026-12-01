# Contratos Laborales y Liquidación Mensual

Implementá la clase abstracta `ContratoLaboral` y sus subclases en `ar.unrn`.

## Requisitos
- Clase abstracta `ContratoLaboral(String empleado, String legajo)`:
  - `empleado` y `legajo` no nulos ni en blanco (`IllegalArgumentException`).
  - `public abstract long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos);` (ambos `>= 0`).
- Subclases:
  - `ContratoRelacionDependencia(String empleado, String legajo, long sueldoBasicoCentavos, long bonoPresentismoCentavos)`:
    - `sueldoBasicoCentavos > 0`, `bonoPresentismoCentavos >= 0`.
    - Si `horasTrabajadas >= 160`, cobra `sueldoBasico + bonoPresentismo`; si no, solo `sueldoBasico`.
  - `ContratoPorHora(String empleado, String legajo, long tarifaHoraCentavos)`:
    - `tarifaHoraCentavos > 0`.
    - Hasta `160` horas cobra `horas * tarifa`; cada hora adicional por encima de `160` se paga al `150%` (`(tarifa * 3) / 2`).
  - `ContratoComision(String empleado, String legajo, long baseCentavos, int porcentajeComision)`:
    - `baseCentavos >= 0`, `porcentajeComision` en `[1, 100]`.
    - Cobra `baseCentavos + (ventasMesCentavos * porcentajeComision) / 100`.
