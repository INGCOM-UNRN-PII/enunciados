# Encadenamiento de causas en lector de configuración

Implementá en el paquete `ar.unrn`:

1. `ConfiguracionException` (checked, hereda de `Exception`) con constructores `(String mensaje)` y `(String mensaje, Throwable causa)`.
2. `LectorConfiguracion` con:
   - `public static int leerEntero(Map<String, String> config, String clave) throws ConfiguracionException`
   - `public static int leerEnteroO(Map<String, String> config, String clave, int valorPorDefecto) throws ConfiguracionException`

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class LectorConfiguracion {
    + {static} leerEntero(Map<String, String>, String) : int
    + {static} leerEnteroO(Map<String, String>, String, int) : int
  }
  class ConfiguracionException <<exception>>
}
class Exception #f4f4f4
Exception <|-- ConfiguracionException
```

## Reglas
- Si `config == null` o `clave == null`, lanzá `ConfiguracionException`.
- En `leerEntero`: si la clave no existe o su valor es `null`, lanzá `ConfiguracionException`. Si `Integer.parseInt` falla con `NumberFormatException`, capturala y lanzá `ConfiguracionException` **encadenando la causa** (`getCause()` debe ser la `NumberFormatException`).
- En `leerEnteroO`: si la clave no existe, retorná `valorPorDefecto`; si existe pero no es entero válido, lanzá `ConfiguracionException` con la causa encadenada.
