# Impuestos Polimórficos por Categoría Fiscal

Implementá la interfaz `CategoriaFiscal`, sus implementaciones y `CalculadoraFiscal` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CategoriaFiscal {
    + calcularImpuestoCentavos(long) : long
  }
  class CalculadoraFiscal {
    + {static} totalImpuestos(List<ProductoFiscal>) : long
  }
  class CategoriaCanastaBasica {
    + calcularImpuestoCentavos(long) : long
  }
  class CategoriaExenta {
    + calcularImpuestoCentavos(long) : long
  }
  class CategoriaGeneral {
    + calcularImpuestoCentavos(long) : long
  }
  class CategoriaLujo {
    + calcularImpuestoCentavos(long) : long
  }
  class ProductoFiscal {
    + <<create>> ProductoFiscal(String, long, CategoriaFiscal)
    + impuestoCentavos() : long
    + precioFinalCentavos() : long
  }
}
CategoriaFiscal <|.. CategoriaCanastaBasica
CategoriaFiscal <|.. CategoriaExenta
CategoriaFiscal <|.. CategoriaGeneral
CategoriaFiscal <|.. CategoriaLujo
CalculadoraFiscal ..> ProductoFiscal
ProductoFiscal ..> CategoriaFiscal
```

## Requisitos
- Interfaz `CategoriaFiscal`:
  - `long calcularImpuestoCentavos(long precioBaseCentavos);`
- Implementaciones:
  - `CategoriaExenta`: `0%`.
  - `CategoriaCanastaBasica`: `10%` del precio base.
  - `CategoriaGeneral`: `21%` del precio base.
  - `CategoriaLujo`: `35%` del precio base más un adicional fijo de `500` centavos (si `precioBaseCentavos > 0`, si es `0` retorna `0`).
  - Todas validan `precioBaseCentavos >= 0` (`IllegalArgumentException`).
- `ProductoFiscal(String nombre, long precioBaseCentavos, CategoriaFiscal categoria)`:
  - `nombre` no nulo ni en blanco, `precioBaseCentavos >= 0`, `categoria != null` (`IllegalArgumentException`).
  - `long precioFinalCentavos()`: `precioBaseCentavos + categoria.calcularImpuestoCentavos(precioBaseCentavos)`.
- `CalculadoraFiscal`:
  - `static long totalImpuestos(List<ProductoFiscal> productos)`: suma los impuestos de todos los productos (`productos != null`, sin elementos nulos).
