package ar.unrn;

import java.util.*;

public class RepositorioEnMemoria<ID, T extends Identificable<ID>> implements Repositorio<ID, T> {
    private final Map<ID, T> almacenamiento = new LinkedHashMap<>();

    @Override
    public void guardar(T entidad) {
        Objects.requireNonNull(entidad, "Entidad obligatoria");
        Objects.requireNonNull(entidad.id(), "ID obligatorio");
        almacenamiento.put(entidad.id(), entidad);
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        return Optional.ofNullable(almacenamiento.get(id));
    }

    @Override
    public boolean eliminar(ID id) {
        return almacenamiento.remove(id) != null;
    }

    @Override
    public List<T> listarTodos() {
        return List.copyOf(almacenamiento.values());
    }
}
