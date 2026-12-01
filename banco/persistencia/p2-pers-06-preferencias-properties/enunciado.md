# Gestor tipado de preferencias sobre archivo Properties

Implementá en el paquete `ar.unrn` la clase `GestorPreferencias` respaldada por un archivo `.properties` (`java.util.Properties`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class GestorPreferencias {
    + <<create>> GestorPreferencias(Path)
    + establecer(String, String) : void
    + obtenerTexto(String, String) : String
    + obtenerEntero(String, int) : int
    + obtenerBooleano(String, boolean) : boolean
    + guardar() : void
    + recargar() : void
  }
}
```

## Requisitos

- `public GestorPreferencias(Path archivo)`: si el archivo existe, lo carga automáticamente en UTF-8; si no existe, inicia vacío.
- `public void establecer(String clave, String valor)`
- `public String obtenerTexto(String clave, String valorDefecto)`
- `public int obtenerEntero(String clave, int valorDefecto)`: si no existe, devuelve `valorDefecto`; si existe pero no es un entero válido, lanza `IllegalStateException`.
- `public boolean obtenerBooleano(String clave, boolean valorDefecto)`
- `public void guardar()`: persiste las preferencias en `archivo` en UTF-8.
- `public void recargar()`: vuelve a leer desde `archivo` (si existe), descartando cambios no guardados.
