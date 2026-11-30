package ar.unrn;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Clase Archivos para manipulación de arreglos en disco.
 */
public class Archivos {

    /**
     * Carga un arreglo de enteros desde un archivo.
     * @param ruta La ruta del archivo.
     * @return El arreglo cargado.
     * @throws IOException Si ocurre un error de E/S.
     */
    public static int[] cargar(Path ruta) throws IOException {
        throw new UnsupportedOperationException("No implementado");
    }

    /**
     * Escribe un arreglo de enteros en un archivo.
     * @param arreglo El arreglo a escribir.
     * @param ruta La ruta del archivo.
     * @throws IOException Si ocurre un error de E/S.
     */
    public static void escribir(int[] arreglo, Path ruta) throws IOException {
        throw new UnsupportedOperationException("No implementado");
    }

    /**
     * Actualiza un valor en una posición específica del archivo.
     * @param posicion La posición a actualizar.
     * @param valor El nuevo valor.
     * @param ruta La ruta del archivo.
     * @throws IOException Si ocurre un error de E/S.
     */
    public static void actualizar(int posicion, int valor, Path ruta) throws IOException {
        throw new UnsupportedOperationException("No implementado");
    }
}
