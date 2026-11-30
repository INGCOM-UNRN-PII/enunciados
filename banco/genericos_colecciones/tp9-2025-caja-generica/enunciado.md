## Punto 1

Implementen la siguiente interfaz

```java
/**
 * La interfaz Caja define los métodos para manipular y acceder a un elemento que puede no estar presente.
 *
 * @param <T> El tipo de elementos va a terminar conteniendo la caja.
 */
public interface Caja<T> {

  /**
   * Nos indica si la caja contiene algo.
   * @return true cuando hemos agregado algo.
   */
  boolean estaVacia();

  /**
   * Nos indica si el contenido de la caja es igual al que se indica como argumento
   * @param otro objeto a comparar con el contenido de este. 
   * @return true si el contenido es igual al pasado como argumento.
   */
  @Override
  boolean equals(Object otro);

  /**
   * Este método retorna el valor de hashCode del contenido.
   * @return el valor de hashCode del contenido o `0` si la caja está vacía.
   */
  @Override
  int hashCode();

  /**
   * Devuelve el valor contenido si está presente, en caso contrario, devuelve `otro`.
   * @param otro objeto a retornar cuando la caja esté vacía.
   * @return el valor contenido u otro según corresponda.
   */
  T oEste(T otro);

  /**
   * Devuelve el valor contenido si está presente, en caso contrario lanza la excepción `CajaVaciaException`.
   * @return el valor contenido
   * @throws CajaVaciaException cuando la caja esteVacia
   */
  T oFallamos();
}
```

La Caja es una clase genérica que nos permite crear conjuntos de referencias que nunca _técnicamente_
son `null`.

La `Caja` encapsula la posibilidad de que un valor exista o no. Y nos obliga a pensar y manejar activamente el caso
en que esté vacía, en lugar de asumir que siempre habrá un valor o que este sea `null`.

Esto permite dejar a los `NullPointerException` con casos en los que _realmente_ exista un problema, en
lugar de que forme parte del funcionamiento normal del programa.
