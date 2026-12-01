package ar.unrn;

import java.util.List;
import java.util.Objects;

public class ServicioFacturacion {
    private final CalculadoraFactura calculadora;
    private final AutorizadorFiscal autorizador;
    private final FormateadorFactura formateador;

    public ServicioFacturacion(CalculadoraFactura calculadora, AutorizadorFiscal autorizador, FormateadorFactura formateador) {
        this.calculadora = Objects.requireNonNull(calculadora);
        this.autorizador = Objects.requireNonNull(autorizador);
        this.formateador = Objects.requireNonNull(formateador);
    }

    public FacturaEmitida emitir(String cuitCliente, List<ItemFactura> items) {
        if (cuitCliente == null || cuitCliente.isBlank()) {
            throw new IllegalArgumentException("CUIT inválido");
        }
        TotalesFactura totales = calculadora.calcular(items);
        String cae = autorizador.solicitarCae(cuitCliente, totales.totalFinal());
        String comprobante = formateador.formatear(cuitCliente, totales, cae);
        return new FacturaEmitida(cuitCliente, totales, cae, comprobante);
    }
}
