# Tabla Hash con direccionamiento abierto (linear probing)

Implementá en el paquete `ar.unrn` la clase `TablaHashLineal<K, V>` usando direccionamiento abierto con sondeo lineal (*linear probing*) y marcadores de borrado (*tombstones*).

## Requisitos

- `public TablaHashLineal()`: capacidad inicial `8`.
- `public void poner(K clave, V valor)`: si `clave == null` o `valor == null`, lanza `IllegalArgumentException`. Si el factor de carga `(tamanio + tombstones) / capacidad` supera `0.6`, duplica la capacidad y rehashea limpiando los tombstones.
- `public java.util.Optional<V> obtener(K clave)`
- `public boolean eliminar(K clave)`: marca la celda como borrada sin romper la cadena de sondeo.
- `public int tamanio()`
- `public double factorDeCarga()`: devuelve `(double) tamanio() / capacidadActual`.
