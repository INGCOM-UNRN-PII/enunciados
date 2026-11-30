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
