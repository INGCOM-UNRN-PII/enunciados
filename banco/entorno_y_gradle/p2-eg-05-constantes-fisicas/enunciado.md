# Constantes físicas y conversiones básicas

Implementá en el paquete `ar.unrn` la clase `ConstantesApp` con:

- Constantes públicas:
  - `public static final double GRAVEDAD_TIERRA = 9.80665;`
  - `public static final long VELOCIDAD_LUZ = 299_792_458L;`
  - `public static final double CERO_ABSOLUTO_C = -273.15;`
- Métodos estáticos:
  - `public static double pesoEnTierra(double masaKg)` (retorna `masaKg * GRAVEDAD_TIERRA`; lanza `IllegalArgumentException` si `masaKg < 0`).
  - `public static double celsiusAKelvin(double celsius)` (retorna `celsius - CERO_ABSOLUTO_C`; lanza `IllegalArgumentException` si `celsius < CERO_ABSOLUTO_C`).
