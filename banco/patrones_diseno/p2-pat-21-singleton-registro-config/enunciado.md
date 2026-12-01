# Singleton — Registro de configuración thread-safe y testeable

Implementá un **Singleton** thread-safe en `ar.unrn` usando inicialización lazy con holder estático (`Initialization-on-demand holder`), ofreciendo además métodos para leer, escribir y limpiar propiedades en pruebas.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class RegistroConfiguracion {
    + {static} instancia() : RegistroConfiguracion
    + definir(String, String) : void
    + obtener(String) : Optional<String>
    + limpiar() : void
  }
}
```

## Especificación

1. `RegistroConfiguracion`:
   - Constructor privado.
   - `static RegistroConfiguracion instancia()`: devuelve siempre la misma instancia única.
   - `void definir(String clave, String valor)`: valida clave y valor no nulos ni clave en blanco.
   - `Optional<String> obtener(String clave)`.
   - `void limpiar()`: vacía el mapa de configuración.
