package ar.unrn;
public class ExportadorMarkdown extends ExportadorReporte {
    @Override protected String cabecera() { return "| Clave | Valor |\n|---|---|"; }
    @Override protected String formatearFila(RegistroReporte r) { return "| " + r.clave() + " | " + r.valor() + " |"; }
    @Override protected String pie(int cantidad) { return "Total registros: " + cantidad; }
}
