# Validación de propiedad BST y k-ésimo elemento menor

Dado el nodo binario público `NodoArbol` en `ar.unrn`:
```java
public class NodoArbol {
    public int valor;
    public NodoArbol izquierdo;
    public NodoArbol derecho;
    public NodoArbol(int valor) { this.valor = valor; }
}
```
Implementá la clase `InspectorBST` con los métodos:

- `public boolean esBSTValido(NodoArbol raiz)`: verifica estrictamente si el árbol cumple la propiedad de BST (todos los nodos del subárbol izquierdo son `< nodo.valor` y todos los del subárbol derecho son `> nodo.valor`). Un árbol vacío (`raiz == null`) es válido (`true`).
- `public int kEsimoMenor(NodoArbol raiz, int k)`: dado un BST válido, devuelve el k-ésimo menor elemento (`k = 1` es el mínimo). Si `raiz == null`, `k <= 0` o `k` supera la cantidad de nodos, lanza `IllegalArgumentException`. Si el árbol no es un BST válido, también debe lanzar `IllegalArgumentException`.

### 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: La propiedad se verifica con el rango que imponen todos los ancestros, no sólo el padre: en el segundo árbol, 12 es mayor que su padre 5 pero está en el subárbol izquierdo de 10. En el primero, `kEsimoMenor(raiz, 3)` es 7 (inorden: 2, 5, 7, …).
- type: tree
  title: "BST válido"
  values: [10, 5, 15, 2, 7, 12, 20]
- type: tree
  title: "No es BST: 12 está a la izquierda de 10"
  values: [10, 5, 15, 2, 12]
  highlight: [12]
```

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class InspectorBST {
    + esBSTValido(NodoArbol) : boolean
    + kEsimoMenor(NodoArbol, int) : int
  }
  class NodoArbol {
    + <<create>> NodoArbol(int)
  }
}
InspectorBST ..> NodoArbol
```
