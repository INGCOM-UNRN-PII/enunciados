# Criba de Eratóstenes

Implementá en el paquete `ar.unrn` la clase `CribaEratostenes` con:
- `public static int[] primosHasta(int n)`
- `public static int cantidadPrimosHasta(int n)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Criba hasta 15: se tachan (✗) los múltiplos de cada primo a partir de su cuadrado; con 2 y 3 alcanza, porque 4² > 15. Los que quedan sin tachar son los primos.
- type: array
  title: "Al empezar: 2..15"
  values: [2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]
  showIndices: false
- type: array
  title: "Después de tachar los múltiplos de 2 (desde 4)"
  values: [2, 3, "✗", 5, "✗", 7, "✗", 9, "✗", 11, "✗", 13, "✗", 15]
  showIndices: false
- type: array
  title: "Después de tachar los múltiplos de 3 (desde 9): quedan los primos"
  values: [2, 3, "✗", 5, "✗", 7, "✗", "✗", "✗", 11, "✗", 13, "✗", "✗"]
  showIndices: false
```

## Reglas
- Si `n < 0`, ambos métodos lanzan `IllegalArgumentException`.
- Para `n < 2`, `primosHasta` retorna un arreglo vacío `new int[0]` y `cantidadPrimosHasta` retorna `0`.
- Debe implementarse usando el algoritmo de la Criba de Eratóstenes con arreglo booleano de marcados hasta `n` inclusive.
