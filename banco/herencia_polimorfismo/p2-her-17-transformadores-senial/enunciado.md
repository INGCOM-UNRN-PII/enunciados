# Transformadores de Señal (*Template Method*)

Implementá la clase abstracta `TransformadorSenial` y sus subclases en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Amplificador {
    + <<create>> Amplificador(double)
  }
  class NormalizadorMax
  class RecortadorPicos {
    + <<create>> RecortadorPicos(double)
  }
  abstract class TransformadorSenial {
    + transformar(double[]) : double[]
  }
}
TransformadorSenial <|-- Amplificador
TransformadorSenial <|-- NormalizadorMax
TransformadorSenial <|-- RecortadorPicos
```

## Requisitos
- Clase abstracta `TransformadorSenial`:
  - Método plantilla `public final double[] transformar(double[] muestras)`:
    - Valida que `muestras != null` y `muestras.length > 0` (`IllegalArgumentException`).
    - No muta el arreglo recibido: delega una copia en `protected abstract double[] procesar(double[] copia);`.
- Subclases:
  - `Amplificador(double ganancia)`: `ganancia > 0` (`IllegalArgumentException`). Multiplica cada muestra por `ganancia`.
  - `RecortadorPicos(double limite)`: `limite > 0` (`IllegalArgumentException`). Recorta cada muestra al rango `[-limite, limite]`.
  - `NormalizadorMax()`: divide todas las muestras por el máximo valor absoluto del arreglo (si todas las muestras son `0.0`, deja los ceros sin dividir por cero).
