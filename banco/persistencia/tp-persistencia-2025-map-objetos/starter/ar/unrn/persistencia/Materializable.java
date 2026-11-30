package ar.unrn.persistencia;

import java.util.Map;

public interface Materializable<T> {


   /**
     * Construye la instancia final a partir de los datos almacenados.
     *
     * @return Una nueva instancia de T
     */
    T materializar() throws PersistenciaException;

}