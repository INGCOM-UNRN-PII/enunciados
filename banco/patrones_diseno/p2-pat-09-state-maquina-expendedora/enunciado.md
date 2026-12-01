# State — Máquina expendedora con estados de operación

Implementá el patrón **State** en `ar.unrn` para modelar una máquina expendedora con estados `SinMoneda`, `ConMoneda` y `SinStock`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EstadoMaquina {
    + insertarMoneda(MaquinaExpendedora) : String
    + expulsarMoneda(MaquinaExpendedora) : String
    + dispensar(MaquinaExpendedora) : String
    + nombre() : String
  }
  class ConMoneda {
    + insertarMoneda(MaquinaExpendedora) : String
    + expulsarMoneda(MaquinaExpendedora) : String
    + dispensar(MaquinaExpendedora) : String
    + nombre() : String
  }
  class MaquinaExpendedora {
    + <<create>> MaquinaExpendedora(int)
    + insertarMoneda() : String
    + expulsarMoneda() : String
    + dispensar() : String
    + stock() : int
    + nombreEstado() : String
    + cambiarEstado(EstadoMaquina) : void
    + descontarStock() : void
  }
  class SinMoneda {
    + insertarMoneda(MaquinaExpendedora) : String
    + expulsarMoneda(MaquinaExpendedora) : String
    + dispensar(MaquinaExpendedora) : String
    + nombre() : String
  }
  class SinStock {
    + insertarMoneda(MaquinaExpendedora) : String
    + expulsarMoneda(MaquinaExpendedora) : String
    + dispensar(MaquinaExpendedora) : String
    + nombre() : String
  }
}
EstadoMaquina <|.. ConMoneda
EstadoMaquina <|.. SinMoneda
EstadoMaquina <|.. SinStock
ConMoneda ..> MaquinaExpendedora
EstadoMaquina ..> MaquinaExpendedora
MaquinaExpendedora ..> EstadoMaquina
SinMoneda ..> MaquinaExpendedora
SinStock ..> MaquinaExpendedora
```

## Especificación

1. `EstadoMaquina` (interfaz):
   - `String insertarMoneda(MaquinaExpendedora maquina)`
   - `String expulsarMoneda(MaquinaExpendedora maquina)`
   - `String dispensar(MaquinaExpendedora maquina)`

2. `MaquinaExpendedora` (contexto):
   - Constructor `MaquinaExpendedora(int stockInicial)` (`stockInicial >= 0`). Si `> 0` inicia en estado `"SIN_MONEDA"`, si es `0` inicia en `"SIN_STOCK"`.
   - Métodos delegados: `insertarMoneda()`, `expulsarMoneda()`, `dispensar()`.
   - `int stock()`, `String nombreEstado()`.
   - Métodos paquete/públicos para transición: `cambiarEstado(EstadoMaquina nuevo)`, `descontarStock()`.

3. Comportamiento por estado:
   - `SinMoneda` (`"SIN_MONEDA"`):
     - `insertarMoneda`: pasa a `ConMoneda`, devuelve `"Moneda aceptada"`.
     - `expulsarMoneda`: devuelve `"No hay moneda"`.
     - `dispensar`: devuelve `"Inserte una moneda primero"`.
   - `ConMoneda` (`"CON_MONEDA"`):
     - `insertarMoneda`: devuelve `"Ya hay una moneda insertada"`.
     - `expulsarMoneda`: pasa a `SinMoneda`, devuelve `"Moneda devuelta"`.
     - `dispensar`: descuenta 1 unidad de stock; si queda `stock > 0` pasa a `SinMoneda`, si queda `0` pasa a `SinStock`; devuelve `"Producto entregado"`.
   - `SinStock` (`"SIN_STOCK"`):
     - `insertarMoneda`: devuelve `"Máquina sin stock"`.
     - `expulsarMoneda`: devuelve `"No hay moneda"`.
     - `dispensar`: devuelve `"Máquina sin stock"`.
