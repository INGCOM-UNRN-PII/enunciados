package ar.unrn;

import java.util.NoSuchElementException;

public class GestorSocios {
    private final RepositorioSocios repo;

    public GestorSocios(RepositorioSocios repo) {
        if (repo == null) {
            throw new IllegalArgumentException("El repositorio no puede ser nulo");
        }
        this.repo = repo;
    }

    public Socio registrar(String dni, String nombre) {
        if (dni == null || dni.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("DNI y nombre son obligatorios");
        }
        if (repo.buscarPorDni(dni).isPresent()) {
            throw new IllegalStateException("Ya existe un socio con DNI " + dni);
        }
        Socio nuevo = new Socio(dni.trim(), nombre.trim(), true);
        repo.guardar(nuevo);
        return nuevo;
    }

    public void darDeBaja(String dni) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI es obligatorio");
        }
        Socio actual = repo.buscarPorDni(dni)
                .orElseThrow(() -> new NoSuchElementException("Socio no encontrado: " + dni));
        if (!actual.activo()) {
            throw new IllegalStateException("El socio ya está dado de baja");
        }
        repo.guardar(new Socio(actual.dni(), actual.nombre(), false));
    }

    public boolean estaActivo(String dni) {
        if (dni == null || dni.isBlank()) {
            return false;
        }
        return repo.buscarPorDni(dni).map(Socio::activo).orElse(false);
    }
}
