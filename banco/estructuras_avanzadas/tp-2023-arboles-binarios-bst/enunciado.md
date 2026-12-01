# TP-arboles-1

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package programacion.practica.arboles {
  interface Arbol<T> {
    + laRaiz() : NodoBinario<T>
    + cantidadHojas() : int
    + cantidadNodos() : int
    + altura() : int
    + existe(T) : boolean
    + borrar(T) : void
    + insertarIzquierdaDe(T, T) : void
    + insertarDerechaDe(T, T) : void
    + espejo() : void
    + esVacio() : void
    .. y 3 métodos más ..
  }
  interface ArbolOrdenado {
    + insercionOrdenada(T) : void
  }
  interface NodoBinario<T> {
    + izquierda() : NodoBinario<T>
    + derecha() : NodoBinario<T>
    + setIzquierda(NodoBinario<T>) : void
    + setDerecha(NodoBinario<T>) : void
    + obtenerContenido() : T
    + reemplazarContenido(T) : void
    + esHoja() : boolean
  }
}
Arbol <|-- ArbolOrdenado
Arbol ..> NodoBinario
```

## Arboles Binarios

No olviden crear los tests y documentar los métodos implementados.

### Cantidad de hojas
¿Cuantas hojas tiene el árbol?

### Cantidad de nodos
¿Cuántos nodos tiene el árbol?

### Altura
¿Cual es la altura del árbol?

### Existe?
Indicar si un valor ya se encuentra en el árbol.

### Borrar
Borrar un valor de tipo T que su `equals` coincida.

### Insertar a la Izquierda
Insertar el valor a la izquierda del valor indicado.

### Insertar a la Derecha
Insertar el valor a la derecha del valor indicado.

### Espejo
Lo que es izquierdo, ahora es derecho.

### Esta vacío
Es  `True` cuando el árbol no tiene ningún nodo.

### Recorridos preorden, inorden y posorden del árbol
Crear una lista enlazada con los valores del árbol para cada tipo de recorrido.

## Arboles Binarios de Búsqueda
Extender la clase anterior en una nueva implementando `ArbolOrdenado` y el
método `insercionOrdenada`.

1. Si el árbol esta vacío, el valor será la raíz.
2. El valor se insertará a la izquierda cuando este sea menor.
3. El valor se insertará a la derecha cuando este sea mayor o igual
