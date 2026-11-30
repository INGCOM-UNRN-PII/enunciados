# Tabla Hash con encadenamiento separado y rehashing

Implementá en el paquete `ar.unrn` la clase `TablaHashEncadenada<K, V>` usando un arreglo de listas enlazadas propias (buckets) para resolver colisiones por encadenamiento separado.

## Requisitos

- `public TablaHashEncadenada()`: capacidad inicial `8` cubetas.
- `public void poner(K clave, V valor)`: si `clave == null` o `valor == null`, lanza `IllegalArgumentException`. Si la clave existe, reemplaza el valor. Si luego de insertar el factor de carga (`tamanio / capacidad`) supera `0.75`, duplica la cantidad de cubetas y reubica todas las entradas.
- `public java.util.Optional<V> obtener(K clave)`
- `public boolean eliminar(K clave)`: devuelve `true` si existía y la removió.
- `public boolean contiene(K clave)`
- `public int tamanio()`
- `public int capacidadActual()`
