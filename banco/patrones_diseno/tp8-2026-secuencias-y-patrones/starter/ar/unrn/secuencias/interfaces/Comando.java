package ar.unrn.secuencias.interfaces;

/**
 * Encapsula una solicitud como un objeto, permitiendo soportar
 * operaciones que se pueden deshacer.
 */
public interface Comando {
    /**
     * Ejecuta la acción del comando.
     */
    void ejecutar();

    /**
     * Revierte la acción del comando.
     */
    void deshacer();
}
