# Abstract Factory — Familias de componentes UI por tema

Implementá el patrón **Abstract Factory** en `ar.unrn` para construir interfaces de usuario coherentes según un tema visual (Claro u Oscuro).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Boton {
    + renderizar(String) : String
  }
  interface CuadroTexto {
    + renderizar(String) : String
  }
  interface FabricaComponentesUI {
    + crearBoton() : Boton
    + crearCuadroTexto() : CuadroTexto
  }
  class BotonClaro {
    + renderizar(String) : String
  }
  class BotonOscuro {
    + renderizar(String) : String
  }
  class CuadroTextoClaro {
    + renderizar(String) : String
  }
  class CuadroTextoOscuro {
    + renderizar(String) : String
  }
  class FabricaTemaClaro {
    + crearBoton() : Boton
    + crearCuadroTexto() : CuadroTexto
  }
  class FabricaTemaOscuro {
    + crearBoton() : Boton
    + crearCuadroTexto() : CuadroTexto
  }
  class FormularioLogin {
    + <<create>> FormularioLogin(FabricaComponentesUI)
    + renderizar() : String
  }
}
Boton <|.. BotonClaro
Boton <|.. BotonOscuro
CuadroTexto <|.. CuadroTextoClaro
CuadroTexto <|.. CuadroTextoOscuro
FabricaComponentesUI <|.. FabricaTemaClaro
FabricaComponentesUI <|.. FabricaTemaOscuro
FabricaComponentesUI ..> Boton
FabricaComponentesUI ..> CuadroTexto
FabricaTemaClaro ..> Boton
FabricaTemaClaro ..> CuadroTexto
FabricaTemaOscuro ..> Boton
FabricaTemaOscuro ..> CuadroTexto
FormularioLogin ..> FabricaComponentesUI
```

## Especificación

1. Productos abstractos:
   - `Boton`: `String renderizar(String etiqueta)`
   - `CuadroTexto`: `String renderizar(String placeholder)`
2. Familia Tema Claro:
   - `BotonClaro`: `"[BotonClaro:" + etiqueta + "]"`
   - `CuadroTextoClaro`: `"[TextoClaro:" + placeholder + "]"`
3. Familia Tema Oscuro:
   - `BotonOscuro`: `"[BotonOscuro:" + etiqueta + "]"`
   - `CuadroTextoOscuro`: `"[TextoOscuro:" + placeholder + "]"`
4. `FabricaComponentesUI` (interfaz):
   - `Boton crearBoton()`
   - `CuadroTexto crearCuadroTexto()`
5. Fábricas concretas: `FabricaTemaClaro`, `FabricaTemaOscuro`.
6. `FormularioLogin` (cliente):
   - Constructor `FormularioLogin(FabricaComponentesUI fabrica)`.
   - `String renderizar()`: devuelve `cuadroTexto.renderizar("Usuario") + " " + boton.renderizar("Ingresar")`.
