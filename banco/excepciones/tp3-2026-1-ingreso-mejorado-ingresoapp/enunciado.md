## [1] Ingreso mejorado (`IngresoApp`)

Implementá las siguientes funciones a partir de sus prototipos y documentación.

```java
/**
 * Solicita al usuario un número entero, repitiendo la solicitud hasta un máximo de 'intentos' veces.
 *
 * @param mensaje es lo que se le mostrara al usuario para solicitar el número entero.
 * @param intentos es la cantidad de intentos permitidos para obtener un entero válido.
 * @return El número entero válido ingresado por el usuario.
 * @throws NoMasIntentosException Si el usuario no ingresa un entero válido 
 *              después de 'intentos' intentos.
 */
public static int obtieneEntero(String mensaje, int intentos)
        throws NoMasIntentosException

/**
 * Solicita al usuario un número entero dentro de un rango específico, repitiendo la solicitud 
 * hasta un máximo de 'intentos' veces.
 *
 * @param mensaje es lo que se le mostrara al usuario para solicitar el número entero.
 * @param intentos es la cantidad de intentos permitidos para obtener un entero válido.
 * @param minimo El valor mínimo permitido para el entero ingresado.
 * @param maximo El valor máximo permitido para el entero ingresado.
 * @return El número entero válido ingresado por el usuario, dentro del rango especificado.
 * @throws NoMasIntentosException Si el usuario no ingresa un entero válido dentro del rango 
 *              después de 'intentos' intentos.
 */
public static int obtieneEntero(String mensaje, int intentos,
                                int minimo, int maximo)
        throws NoMasIntentosException
```

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class IngresoApp {
    + {static} obtieneEntero(String, int) : int
    + {static} obtieneEntero(String, int, int, int) : int
  }
  class ArregloException <<exception>>
  class NoMasIntentosException <<exception>>
}
class Exception #f4f4f4
Exception <|-- ArregloException
Exception <|-- NoMasIntentosException
```
