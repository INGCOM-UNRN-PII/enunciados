## [2.8] Valor medio

Desarrollar una función que, dado un arreglo de números enteros, devuelva el elemento del arreglo que esté más cercano
al valor medio entre el máximo y el mínimo del arreglo.

#### Detalles

**Cálculo del Valor Medio**: La función debe calcular el valor medio entre el elemento máximo y el elemento mínimo del
arreglo.

**Búsqueda del Elemento Más Cercano**: Luego, debe iterar sobre el arreglo para encontrar el elemento cuya diferencia
absoluta con el valor medio calculado sea la menor.

**Manejo de empates**: Si hay varios elementos equidistantes al valor medio, la función puede devolver a cualquiera de
ellas.

Ejemplo 1, él medio está al medio:

- Arreglo: `[1, 2, 3, 4, 5]`
- Máximo: `5`
- Mínimo: `1`
- Valor medio: `(5 + 1) / 2 = 3`
- Elemento más cercano: `3`

Ejemplo 2, empate:

- Arreglo: `[2, 4, 6, 8]`
- Máximo: `8`
- Mínimo: `2`
- Valor medio: `(8 + 2) / 2 = 5`
- Elemento más cercano: `4` o `6` Como ambos estan a la misma 'distancia', elijan uno.

Ejemplo 3:

- Arreglo: `[-3, 0, 5, 10]`
- Máximo: `10`
- Mínimo: `-3`
- Valor medio: `(10 - 3) / 2 = 3.5`
- Elemento más cercano: `5`

Pueden usar [`Math.abs`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Math.html#abs(int)) para
obtener el valor absoluto.
