# Calendario Gregoriano y Bisiestos

Implementá en el paquete `ar.unrn` la clase `CalendarioGregoriano` con:
- `public static boolean esBisiesto(int anio)`
- `public static int diasDelMes(int mes, int anio)`
- `public static boolean esFechaValida(int dia, int mes, int anio)`
- `public static int diaDelAnio(int dia, int mes, int anio)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: La regla del año bisiesto del calendario gregoriano, tal como la da la consigna.
:name: algoritmo
start
:anio;
if (anio <= 0?) then (sí)
  :IllegalArgumentException;
  stop
endif
if (divisible por 4?) then (no)
  :no es bisiesto;
elseif (divisible por 100?) then (no)
  :es bisiesto;
elseif (divisible por 400?) then (sí)
  :es bisiesto;
else (no)
  :no es bisiesto;
endif
stop
```

## Reglas
- Un año (`anio >= 1`) es bisiesto si es divisible por 4 y (no por 100, o sí por 400). Si `anio <= 0`, todos los métodos lanzan `IllegalArgumentException`.
- `diasDelMes`: `mes` entre `1` y `12`; si está fuera de rango, lanza `IllegalArgumentException`.
- `esFechaValida`: retorna `false` si `mes` o `dia` están fuera de rango válido para ese año/mes (si `anio <= 0`, lanza `IllegalArgumentException`).
- `diaDelAnio`: retorna el número de día ordinal del año (`1` para 1 de enero, `366` para 31 de diciembre bisiesto). Si la fecha es inválida, lanza `IllegalArgumentException`.
