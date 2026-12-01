# TP-objetos-1
No olviden completar los comentarios de documentación faltantes.
Y si ven alguna pre/poscondición que falte, agreguenla.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package programacion.practica.arreglo {
  class ArregloDinamico {
    + <<create>> ArregloDinamico(int)
    + largo() : int
    + insertar(int, int) : void
    + insertarAlFinal(int) : void
    + insertarAlComienzo(int) : void
    + insertarEnOrdenAscendente(int) : void
    + extraer(int) : int
    + borrar(int) : void
    + obtener(int) : int
    + compactar() : void
    + ampliar(int) : void
    .. y 3 métodos más ..
  }
}
```

## ¡Otra vez arreglos!
A diferencia de los arreglos tradicionales, nuestro `ArregloDinamico`, puede
cambiar de tamaño!

Para hacer un battle-royale de tests, la estructura de la clase y los métodos
base serán dados.

### Parte 1
Implementar los métodos en blanco que están en la clase `programacion.practica.arreglo`
Y agregar los tests que crean necesarios.
*Nota*: Los métodos void/void no son testeables.

La especificación detallada está en la clase misma. Agreguen todos los métodos
que crean convenientes.

### Parte 2
En la clase MainApp y utilizando el `ArregloDinamico`:

- 1 Carguen un archivo con números
- 2 Ordenen su contenido
- 3 Vuelvan a escribirlo con otro nombre.

## Automóviles

Creen las clases necesarias para representar un automóvil como usuario, incluyendo
los métodos y atributos necesarios. en el paquete `programacion.practica.auto`

En el `main`, pueden crear una interfaz que nos permita "manejarlo", en donde
podemos acelerar, frenar, cargar combustible y cosas de ese tipo.

Planteen los tests, no es necesario implementarlos.
