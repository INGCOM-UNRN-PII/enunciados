# Buffer circular de métricas con ventana móvil

Implementá en el paquete `ar.unrn` la clase `BufferMetricas` que almacene como máximo las últimas `N` muestras numéricas (`double`), sobrescribiendo la más antigua cuando el buffer está lleno.

## Requisitos

- `public BufferMetricas(int capacidad)`: si `capacidad <= 0`, lanza `IllegalArgumentException`.
- `public void registrar(double valor)`: registra `valor`. Si `Double.isNaN(valor)` o `Double.isInfinite(valor)`, lanza `IllegalArgumentException`.
- `public double promedio()`: devuelve el promedio de las muestras actuales. Lanza `IllegalStateException` si no hay muestras.
- `public double maximo()`: devuelve el máximo actual. Lanza `IllegalStateException` si no hay muestras.
- `public double minimo()`: devuelve el mínimo actual. Lanza `IllegalStateException` si no hay muestras.
- `public int cantidadActual()`
- `public java.util.List<Double> ultimasMuestras()`: devuelve las muestras en orden cronológico (de la más antigua a la más reciente).
