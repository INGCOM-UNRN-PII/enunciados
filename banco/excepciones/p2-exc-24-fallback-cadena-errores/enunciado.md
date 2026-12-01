# Ejecutor con fallback y preservación de errores previos

Implementá en el paquete `ar.unrn`:

1. `EjecucionFallidaException` (checked, hereda de `Exception`).
2. `ProveedorServicio` (interfaz funcional ya provista): `String ejecutar(String solicitud) throws EjecucionFallidaException;`.
3. `EjecutorConFallback`:
   - Constructor `public EjecutorConFallback(List<ProveedorServicio> proveedores)`: requiere lista no nula, no vacía y sin elementos nulos (`IllegalArgumentException`).
   - `public String ejecutar(String solicitud) throws EjecucionFallidaException`:
     - Si `solicitud == null`, lanza `IllegalArgumentException`.
     - Intenta ejecutar los proveedores en orden y devuelve el resultado del primero que no lance `EjecucionFallidaException`.
     - Si todos fallan, lanza la excepción del último proveedor habiendo adjuntado las excepciones anteriores mediante `addSuppressed` en orden de ocurrencia.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ProveedorServicio {
    + ejecutar(String) : String
  }
  class EjecutorConFallback {
    + <<create>> EjecutorConFallback(List<ProveedorServicio>)
    + ejecutar(String) : String
  }
  class EjecucionFallidaException <<exception>>
}
class Exception #f4f4f4
Exception <|-- EjecucionFallidaException
EjecutorConFallback ..> ProveedorServicio
```
