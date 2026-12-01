# Parcial 1 – Manejo de Cadenas a base de `char[]`

Cadenas seguras parte XVI

Debes implementar una serie de funciones para manipular cadenas representadas como arreglos de caracteres (`char[]`),
utilizando `\0` como terminador de cadena al estilo C.

Cada carácter en la cadena se almacena directamente en el arreglo sin codificación adicional.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Cadena {
    + {static} largo(char[]) : int
    + {static} ampliar(char[], int) : char[]
    + {static} concatena(char[], char[]) : void
    + {static} contarCaracter(char[], char) : int
    + {static} removerCaracter(char[], char) : void
  }
  class CadenaApp {
    + {static} muestraArreglo(char[]) : String
    + {static} arregloComoCadena(char[]) : String
    + {static} cadenaComoArreglo(String) : char[]
  }
  class CadenaSolucion {
    + {static} largo(char[]) : int
    + {static} ampliar(char[], int) : char[]
    + {static} concatena(char[], char[]) : void
    + {static} contarCaracter(char[], char) : int
    + {static} removerCaracter(char[], char) : void
    + {static} verificarNulo(char[]) : void
    + {static} verificarNulo(char[], String) : void
  }
  class CharArrayException <<exception>>
  class NullCharArrayException <<exception>>
}
class RuntimeException #f4f4f4
CharArrayException <|-- NullCharArrayException
RuntimeException <|-- CharArrayException
```

## Restricciones

No está permitido el uso de la funcionalidad de librería para resolver los ejercicios, pero sí en los tests.

-   No debes utilizar `String` ni métodos de la clase `String`.
-   No debes utilizar los métodos de la clase `Arrays`. 
-   No debes utilizar clases de colecciones (`ArrayList`, `List`, etc.).
-   No debes modificar el `CadenaApp.main` provisto, pero tu código debe ejecutarse correctamente con él.

## Aspectos a evaluar
Esto también será el orden de prioridades recomendado para completar los ejercicios.

1. El funcionamiento del código pedido
2. Uso de excepciones
3. Documentación

Los tests son opcionales, pero muy recomendables.

## Funciones a implementar
Los prototipos de las funciones **no pueden** cambiar.

### `int largo(char[] cadena)`
Devuelve el largo de la cadena, esto es, hasta el caracter terminador `\0`.

### `char[] ampliar(char[] cadena, int nuevoTamanio)`
Devuelve una nueva cadena con el `nuevoTamanio`, el contenido es el mismo que la cadena original.

### `void concatena(char[] concatenada, char[] concatente)`
Une la cadena `concatenante` en `concatenada`.

### `int contarCaracter(char[] cadena, char caracter)`
Devuelve la cantidad de veces que aparece `caracter` en `cadena`.

### `void removerCaracter(char[] cadena, char caracter)`
Elimina todas las ocurrencias de `caracter` en `cadena`.
