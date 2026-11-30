## [2.3] Carga aleatoria

Implementar una función que cargue un arreglo con números aleatorios.
Utilizando [`java.util.Random`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Random.html)

```java
Random generator = new Random();
int aleatorio = generator.nextInt(minimo, maximo + 1);
```

Para darle uso, es necesario importarlo;

```java
import java.util.Random;
```

Y la función a implementar debe tener este prototipo.

```java
public static int[] aleatorio(int minimo, int maximo, int cantidad)
```

Esta función es interesante para probar el funcionamiento del resto.
