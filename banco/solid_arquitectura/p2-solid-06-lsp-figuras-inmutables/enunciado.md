# LSP — Jerarquía de figuras sin violar contratos de área y perímetro

El clásico problema de `Cuadrado extends Rectangulo` con setters mutables viola el **Principio de Sustitución de Liskov (LSP)** porque cambiar el ancho de un cuadrado altera su alto. Diseñá una jerarquía inmutable y polimórfica bajo `Figura` en `ar.unrn`.

## Especificación

1. `Figura` (interfaz):
   - `double area()`
   - `double perimetro()`

2. `Rectangulo` (clase inmutable):
   - `Rectangulo(double ancho, double alto)` (ambos `> 0`, si no `IllegalArgumentException`).
   - `double ancho()`, `double alto()`.
   - Implementa `Figura`.

3. `Cuadrado` (clase inmutable que implementa `Figura`, sin heredar setters incompatibles):
   - `Cuadrado(double lado)` (`lado > 0`).
   - `double lado()`.
   - Implementa `Figura`.

4. `Circulo` (clase inmutable):
   - `Circulo(double radio)` (`radio > 0`).
   - `double radio()`.
   - Implementa `Figura` usando `Math.PI`.

5. `CalculadoraGeometrica` (clase):
   - `double areaTotal(List<Figura> figuras)`
   - `double perimetroTotal(List<Figura> figuras)`
