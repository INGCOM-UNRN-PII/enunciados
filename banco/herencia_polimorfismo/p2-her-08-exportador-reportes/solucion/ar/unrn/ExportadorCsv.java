package ar.unrn;
public class ExportadorCsv extends ExportadorReporte {
    @Override protected String cabecera() { return "clave,valor"; }
    @Override protected String formatearFila(RegistroReporte r) { return r.clave() + "," + r.valor(); }
    @Override protected String pie(int cantidad) { return "TOTAL," + cantidad; }
}
