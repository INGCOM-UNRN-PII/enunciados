package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class PipelineTexto {
    private final List<EtapaTexto> etapas;

    public PipelineTexto(List<EtapaTexto> etapas) {
        if (etapas == null) {
            throw new IllegalArgumentException("Las etapas no pueden ser nulas");
        }
        for (EtapaTexto e : etapas) {
            if (e == null) {
                throw new IllegalArgumentException("Ninguna etapa puede ser nula");
            }
        }
        this.etapas = List.copyOf(etapas);
    }

    public String ejecutarEstricto(String entrada) throws PipelineException {
        if (entrada == null) {
            throw new IllegalArgumentException("La entrada no puede ser nula");
        }
        String actual = entrada;
        for (int i = 0; i < etapas.size(); i++) {
            EtapaTexto etapa = etapas.get(i);
            try {
                actual = etapa.aplicar(actual);
            } catch (Exception e) {
                throw new PipelineException(etapa.nombre(), i, e);
            }
        }
        return actual;
    }

    public ResultadoPipeline ejecutarTolerante(String entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("La entrada no puede ser nula");
        }
        String actual = entrada;
        List<String> errores = new ArrayList<>();
        for (int i = 0; i < etapas.size(); i++) {
            EtapaTexto etapa = etapas.get(i);
            try {
                actual = etapa.aplicar(actual);
            } catch (Exception e) {
                PipelineException pe = new PipelineException(etapa.nombre(), i, e);
                errores.add(pe.getMessage());
            }
        }
        return new ResultadoPipeline(actual, errores);
    }
}
