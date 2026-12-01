# Lector y escritor de archivos de configuración INI

Implementá en el paquete `ar.unrn` la clase `ArchivoINI` para leer, consultar, modificar y guardar archivos `.ini` organizados por secciones (`[seccion]`) y pares `clave=valor`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ArchivoINI {
    + cargar(Path) : void
    + guardar(Path) : void
    + establecer(String, String, String) : void
    + obtener(String, String) : Optional<String>
    + clavesDeSeccion(String) : Set<String>
  }
}
```

## Requisitos

- `public void cargar(Path archivo)`: lee el archivo. Ignora líneas en blanco y comentarios que comienzan con `#` o `;`. Lanza `IllegalArgumentException` si el archivo no existe o si una línea `clave=valor` aparece fuera de toda sección o sin `=`.
- `public void guardar(Path archivo)`: escribe todas las secciones y sus pares `clave=valor`.
- `public void establecer(String seccion, String clave, String valor)`
- `public Optional<String> obtener(String seccion, String clave)`
- `public Set<String> clavesDeSeccion(String seccion)`: devuelve un `Set` inmutable (vacío si la sección no existe).
