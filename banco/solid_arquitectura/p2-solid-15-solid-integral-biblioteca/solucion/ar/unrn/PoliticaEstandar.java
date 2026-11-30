package ar.unrn;

public class PoliticaEstandar implements PoliticaPrestamo {
    @Override
    public int diasPermitidos(String tipoSocio) {
        if ("DOCENTE".equalsIgnoreCase(tipoSocio)) return 14;
        if ("ESTUDIANTE".equalsIgnoreCase(tipoSocio)) return 7;
        throw new IllegalArgumentException("Tipo de socio desconocido: " + tipoSocio);
    }
}
