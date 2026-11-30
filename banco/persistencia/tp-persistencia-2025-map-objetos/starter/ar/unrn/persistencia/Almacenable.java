package ar.unrn.persistencia;


import java.util.Map;

public interface Almacenable<T> {
    public Materializable<T> materializador(Map<String, Object> data);

    public Dematerializable<T> dematerialidaor();

}