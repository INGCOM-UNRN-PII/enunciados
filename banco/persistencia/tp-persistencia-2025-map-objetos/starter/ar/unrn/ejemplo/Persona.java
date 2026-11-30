package ar.unrn.ejemplo;

import ar.unrn.persistencia.Dematerializable;
import ar.unrn.persistencia.Materializable;
import ar.unrn.persistencia.PersistenciaException;
import ar.unrn.persistencia.Almacenable;

import java.util.Map;

public class Persona implements Almacenable<Persona> {
    private String nombre;
    private int edad;
Direccion ubicacion;
    public Persona(String nombre, Integer edad) {

    }

    private Persona(Object... params) {

    }


    public Dematerializable<Persona> dematerialidaor() {
        return new Dematerializable<Persona>() {
            @Override
            public Map<String, Object> desmaterializar() {
                ubicacion.dematerialidaor().desmaterializar(ubicacion);
                return Map.of("nombre", nombre, "edad", edad, "direccion");
            }
        };
    }

    @Override
    public Materializable<Persona> materializador(Map<String, Object> data) {
        return new Materializable<Persona>() {


            @Override
            public Persona materializar() throws PersistenciaException {
                return new Persona(data.values().toArray());
            }

        };
    }
}
