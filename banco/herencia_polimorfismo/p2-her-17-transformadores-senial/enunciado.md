# Transformadores de Señal (*Template Method*)

Implementá la clase abstracta `TransformadorSenial` y sus subclases en `ar.unrn`.

## Requisitos
- Clase abstracta `TransformadorSenial`:
  - Método plantilla `public final double[] transformar(double[] muestras)`:
    - Valida que `muestras != null` y `muestras.length > 0` (`IllegalArgumentException`).
    - No muta el arreglo recibido: delega una copia en `protected abstract double[] procesar(double[] copia);`.
- Subclases:
  - `Amplificador(double ganancia)`: `ganancia > 0` (`IllegalArgumentException`). Multiplica cada muestra por `ganancia`.
  - `RecortadorPicos(double limite)`: `limite > 0` (`IllegalArgumentException`). Recorta cada muestra al rango `[-limite, limite]`.
  - `NormalizadorMax()`: divide todas las muestras por el máximo valor absoluto del arreglo (si todas las muestras son `0.0`, deja los ceros sin dividir por cero).
