# Contador de Frecuencias `ContadorFrecuencias<T>`

Implementá `ContadorFrecuencias<T>` en `ar.unrn`:
- `void registrar(T elemento)`
- `void registrarTodos(Iterable<? extends T> elementos)`
- `int frecuenciaDe(T elemento)` (0 si no existe)
- `Optional<T> masFrecuente()` (`Optional.empty()` si está vacío)

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ContadorFrecuencias<T> {
    + registrar(T) : void
    + registrarTodos(Iterable<?extends T>) : void
    + frecuenciaDe(T) : int
    + masFrecuente() : Optional<T>
  }
}
```
