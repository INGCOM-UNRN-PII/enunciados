## [2.3] Biblioteca y Socio

Gestión de préstamos con límites.

- El `Socio` conoce su límite de préstamos (ej. 3 libros).
- La `Biblioteca` sabe si el `Libro` está disponible.
- La lógica de "puedo pedir más" debe vivir en el `Socio`. El proceso de préstamo debe fallar si alguno de los dos
  objetos pone condiciones.
- **Identidad:** Tanto `Socio` como `Libro` deben poder identificarse unívocamente por un ID o ISBN (implementar
  `equals` y `hashCode`).
