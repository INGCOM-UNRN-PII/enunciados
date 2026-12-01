package ar.unrn;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CatalogoXml {
    public void exportar(Path archivo, List<Libro> libros) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<catalogo>\n");
        for (Libro l : libros) {
            sb.append("  <libro isbn=\"").append(escapar(l.isbn())).append("\">\n");
            sb.append("    <titulo>").append(escapar(l.titulo())).append("</titulo>\n");
            sb.append("    <anio>").append(l.anio()).append("</anio>\n");
            sb.append("  </libro>\n");
        }
        sb.append("</catalogo>\n");
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        Files.writeString(archivo, sb.toString(), StandardCharsets.UTF_8);
    }

    public List<Libro> importar(Path archivo) throws IOException {
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(archivo.toFile());
            NodeList nodos = doc.getElementsByTagName("libro");
            List<Libro> res = new ArrayList<>();
            for (int i = 0; i < nodos.getLength(); i++) {
                Element el = (Element) nodos.item(i);
                String isbn = el.getAttribute("isbn");
                String titulo = el.getElementsByTagName("titulo").item(0).getTextContent();
                int anio = Integer.parseInt(el.getElementsByTagName("anio").item(0).getTextContent().trim());
                res.add(new Libro(isbn, titulo, anio));
            }
            return res;
        } catch (Exception e) {
            throw new IOException("Error al parsear XML", e);
        }
    }

    private String escapar(String s) {
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
