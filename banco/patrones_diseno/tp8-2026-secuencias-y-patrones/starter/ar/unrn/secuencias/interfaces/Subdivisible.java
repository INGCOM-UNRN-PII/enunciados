package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;

/**
 * Extiende {@link Indexable} para permitir la creación de porciones de la secuencia.
 *
 * <h3>Contratos de Subdivisión</h3>
 * <ul>
 *   <li><b>Validación Estricta:</b> Los índices deben cumplir
 *       {@code 0 <= desde <= hasta <= largo()}. Cualquier otra combinación
 *       debe disparar {@link ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException}.</li>
 *   <li><b>Vistas vs Copias:</b> Si la implementación retorna una <b>vista</b>,
 *       las modificaciones en la sub-secuencia deben reflejarse en la original.
 *       Si el padre es {@link Expandable}, cualquier cambio estructural en él
 *       DEBE invalidar la sub-secuencia para evitar accesos inconsistentes.</li>
 *   <li><b>Rango Vacío:</b> Si {@code desde == hasta}, el largo de la
 *       sub-secuencia debe ser 0.</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos.
 */
public interface Subdivisible<T> extends Indexable<T> {

    /**
     * Crea una sub-secuencia en el rango [desde, hasta).
     *
     * @param indiceDesde Límite inferior (inclusivo).
     * @param indiceHasta Límite superior (exclusivo).
     * @return Una nueva instancia de {@link Indexable} con la porción solicitada.
     * @throws ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException si los
     *         índices son inválidos o {@code desde > hasta}.
     * @contract.pre {@code 0 <= desde <= hasta <= largo()}
     * @contract.post {@code result.largo() == hasta - desde}
     */
    Indexable<T> subSecuencia(int indiceDesde, int indiceHasta);
}
