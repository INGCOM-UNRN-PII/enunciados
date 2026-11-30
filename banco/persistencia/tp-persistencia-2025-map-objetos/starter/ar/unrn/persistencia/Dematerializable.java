package ar.unrn.persistencia;

import java.util.Map;

public interface Dematerializable<T> {
    /**
     * Extrae los datos clave-valor del objeto dado.
     *
     * @return Un mapa que representa los atributos del objeto.
     */
    Map<String, Object> desmaterializar();
}