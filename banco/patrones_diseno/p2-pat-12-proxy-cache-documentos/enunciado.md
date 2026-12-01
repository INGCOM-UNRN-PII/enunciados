# Proxy — Caché y control de acceso para documentos

Implementá el patrón **Proxy** en `ar.unrn` para controlar el acceso por rol y cachear las lecturas de un almacén de documentos costoso.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface AlmacenDocumentos {
    + obtenerContenido(String) : String
  }
  class AlmacenDocumentosReal {
    + <<create>> AlmacenDocumentosReal(Map<String, String>)
    + obtenerContenido(String) : String
    + cantidadLecturasReales() : int
  }
  class ProxyAlmacenDocumentos {
    + <<create>> ProxyAlmacenDocumentos(AlmacenDocumentos, String)
    + obtenerContenido(String) : String
  }
}
AlmacenDocumentos <|.. AlmacenDocumentosReal
AlmacenDocumentos <|.. ProxyAlmacenDocumentos
```

## Especificación

1. `AlmacenDocumentos` (interfaz):
   - `String obtenerContenido(String idDocumento)`
2. `AlmacenDocumentosReal` (sujeto real):
   - `AlmacenDocumentosReal(Map<String, String> documentos)`
   - `obtenerContenido(id)`: incrementa `cantidadLecturasReales()`, busca el documento; si no existe, lanza `IllegalArgumentException`.
   - `int cantidadLecturasReales()`.
3. `ProxyAlmacenDocumentos` (proxy, implementa `AlmacenDocumentos`):
   - `ProxyAlmacenDocumentos(AlmacenDocumentos real, String rolUsuario)`
   - Si `rolUsuario` no es `"ADMIN"` ni `"LECTOR"` (case-insensitive), lanza `SecurityException("Acceso denegado")` al invocar `obtenerContenido`.
   - Si tiene permiso, busca primero en su caché interna; si no está cacheado, delega en `real`, guarda en caché y devuelve el contenido.
