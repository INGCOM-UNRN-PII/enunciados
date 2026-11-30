# Exportador de Reportes

Implementá `RegistroReporte(String clave, int valor)` y la clase abstracta `ExportadorReporte` en `ar.unrn` con el método plantilla `final String exportar(List<RegistroReporte> registros)`:
- Valida `registros != null`.
- Arma: `cabecera()` + cada `formatearFila(r)` + `pie(registros.size())` unidos por `\n`.
- `ExportadorCsv`: cabecera `"clave,valor"`, fila `r.clave() + "," + r.valor()`, pie `"TOTAL," + cantidad`.
- `ExportadorMarkdown`: cabecera `"| Clave | Valor |\n|---|---|"`, fila `"| " + r.clave() + " | " + r.valor() + " |"`, pie `"Total registros: " + cantidad`.
