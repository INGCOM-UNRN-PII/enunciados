package ar.unrn;

public record FacturaEmitida(String cuitCliente, TotalesFactura totales, String cae, String comprobante) {
}
