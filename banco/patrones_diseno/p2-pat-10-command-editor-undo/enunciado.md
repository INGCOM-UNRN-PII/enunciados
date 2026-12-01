# Command — Editor de texto con historial de deshacer y rehacer

Implementá el patrón **Command** en `ar.unrn` con soporte completo para `deshacer()` y `rehacer()` sobre un documento de texto.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Comando {
    + ejecutar() : void
    + deshacer() : void
  }
  class ComandoBorrar {
    + <<create>> ComandoBorrar(DocumentoTexto, int)
    + ejecutar() : void
    + deshacer() : void
  }
  class ComandoEscribir {
    + <<create>> ComandoEscribir(DocumentoTexto, String)
    + ejecutar() : void
    + deshacer() : void
  }
  class DocumentoTexto {
    + append(String) : void
    + borrarUltimos(int) : String
    + contenido() : String
  }
  class HistorialComandos {
    + ejecutar(Comando) : void
    + deshacer() : boolean
    + rehacer() : boolean
  }
}
Comando <|.. ComandoBorrar
Comando <|.. ComandoEscribir
ComandoBorrar ..> DocumentoTexto
ComandoEscribir ..> DocumentoTexto
HistorialComandos ..> Comando
```

## Especificación

1. `DocumentoTexto` (receptor):
   - `void append(String texto)`
   - `String borrarUltimos(int cantidad)`: borra los últimos `cantidad` caracteres (o todos si `cantidad > longitud`) y devuelve el fragmento borrado.
   - `String contenido()`

2. `Comando` (interfaz):
   - `void ejecutar()`
   - `void deshacer()`

3. Comandos concretos:
   - `ComandoEscribir(DocumentoTexto doc, String texto)`: `ejecutar()` agrega `texto`; `deshacer()` borra `texto.length()` caracteres.
   - `ComandoBorrar(DocumentoTexto doc, int cantidad)`: `ejecutar()` borra `cantidad` caracteres y guarda el texto borrado; `deshacer()` vuelve a agregar el texto borrado.

4. `HistorialComandos` (invocador):
   - `void ejecutar(Comando cmd)`: ejecuta el comando, lo apila en la pila de deshacer y **limpia** la pila de rehacer.
   - `boolean deshacer()`: si hay comandos para deshacer, deshace el último, lo pasa a la pila de rehacer y devuelve `true`; si no, `false`.
   - `boolean rehacer()`: si hay comandos para rehacer, lo vuelve a ejecutar, lo pasa a la pila de deshacer y devuelve `true`; si no, `false`.
