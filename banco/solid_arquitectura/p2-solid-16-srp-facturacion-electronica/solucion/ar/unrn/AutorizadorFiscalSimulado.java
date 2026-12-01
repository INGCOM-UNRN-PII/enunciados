package ar.unrn;

public class AutorizadorFiscalSimulado implements AutorizadorFiscal {
    private final String prefijo;
    private int secuencia = 0;

    public AutorizadorFiscalSimulado(String prefijo) {
        if (prefijo == null || prefijo.isBlank()) {
            throw new IllegalArgumentException("Prefijo inválido");
        }
        this.prefijo = prefijo;
    }

    @Override
    public String solicitarCae(String cuitCliente, double totalFinal) {
        if (cuitCliente == null || cuitCliente.isBlank() || totalFinal <= 0) {
            throw new IllegalArgumentException("Datos inválidos para CAE");
        }
        secuencia++;
        return prefijo + "-" + secuencia;
    }
}
