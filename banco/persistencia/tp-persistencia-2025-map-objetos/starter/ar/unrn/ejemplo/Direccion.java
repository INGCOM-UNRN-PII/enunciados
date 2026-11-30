package ar.unrn.ejemplo;

import ar.unrn.persistencia.Almacenable;
import ar.unrn.persistencia.Dematerializable;
import ar.unrn.persistencia.Materializable;
import ar.unrn.persistencia.PersistenciaException;

import java.util.Map;

public class Direccion implements Almacenable<Direccion> {

    @Override
    public Dematerializable<Direccion> dematerialidaor() {
        return new Dematerializable<Direccion>() {
            @Override
            public Map<String, Object> desmaterializar() {
                return Map.of();
            }
        };
    }

    @Override
    public Materializable<Direccion> materializador(Map<String, Object> data) {
        return new Materializable<Direccion>() {
            @Override
            public Direccion materializar() throws PersistenciaException {
                return null;
            }
        };
    }
}
