# Repositorio de eventos con lectura paginada desde archivo

Implementá en `ar.unrn` un repositorio de líneas en archivo que permita agregar eventos y consultarlos de forma paginada sin cargar todas las líneas en memoria mediante `BufferedReader` / `Files.lines`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Pagina<T> <<record>>
  class RepositorioEventosPaginado {
    + <<create>> RepositorioEventosPaginado(Path)
    + agregar(String) : void
    + leerPagina(int, int) : Pagina<String>
  }
}
RepositorioEventosPaginado ..> Pagina
```

## Especificación

1. `Pagina<T>` (record): `(int numeroPagina, int tamanioPagina, List<T> elementos, boolean tieneSiguiente)`.
2. `RepositorioEventosPaginado`:
   - Constructor `RepositorioEventosPaginado(Path archivo)`.
   - `void agregar(String evento)`: valida no nulo ni en blanco y lo escribe al final del archivo.
   - `Pagina<String> leerPagina(int numeroPagina, int tamanioPagina)`:
     - `numeroPagina >= 0`, `tamanioPagina >= 1` (si no, `IllegalArgumentException`).
     - Si el archivo no existe devuelve página vacía con `tieneSiguiente = false`.
     - Lee secuencialmente saltando `numeroPagina * tamanioPagina` líneas, toma hasta `tamanioPagina` y detecta si existe al menos una línea más para `tieneSiguiente`.
