package ar.unrn;

import java.util.HashMap;
import java.util.Map;

public class FabricaEspecies {
    private final Map<String, EspecieArbol> cache = new HashMap<>();

    public EspecieArbol obtener(String nombre, String colorFollaje, String textura) {
        if (nombre == null || nombre.isBlank() || colorFollaje == null || textura == null) {
            throw new IllegalArgumentException("Datos de especie inválidos");
        }
        String clave = nombre + "|" + colorFollaje + "|" + textura;
        return cache.computeIfAbsent(clave, k -> new EspecieArbol(nombre, colorFollaje, textura));
    }

    public int cantidadEspeciesCacheadas() {
        return cache.size();
    }
}
