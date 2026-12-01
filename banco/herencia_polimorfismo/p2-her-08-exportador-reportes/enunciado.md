# Exportador de Reportes

Implementá `RegistroReporte(String clave, int valor)` y la clase abstracta `ExportadorReporte` en `ar.unrn` con el método plantilla `final String exportar(List<RegistroReporte> registros)`:
- Valida `registros != null`.
- Arma: `cabecera()` + cada `formatearFila(r)` + `pie(registros.size())` unidos por `\n`.
- `ExportadorCsv`: cabecera `"clave,valor"`, fila `r.clave() + "," + r.valor()`, pie `"TOTAL," + cantidad`.
- `ExportadorMarkdown`: cabecera `"| Clave | Valor |\n|---|---|"`, fila `"| " + r.clave() + " | " + r.valor() + " |"`, pie `"Total registros: " + cantidad`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ExportadorCsv
  class ExportadorMarkdown
  abstract class ExportadorReporte {
    + exportar(List<RegistroReporte>) : String
  }
  class RegistroReporte <<record>>
}
ExportadorReporte <|-- ExportadorCsv
ExportadorReporte <|-- ExportadorMarkdown
ExportadorReporte ..> RegistroReporte
```
