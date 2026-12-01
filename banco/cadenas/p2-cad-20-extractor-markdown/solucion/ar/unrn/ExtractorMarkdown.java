package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractorMarkdown {
    private static final Pattern TITULO = Pattern.compile("^#{1,6}\\s+(.+)$");
    private static final Pattern ENLACE = Pattern.compile("(?<!!)\\[([^\\]\\n]+)\\]\\(([^)\\n]+)\\)");

    public static List<String> extraerTitulos(String md) {
        if (md == null) {
            throw new IllegalArgumentException("Markdown nulo");
        }
        List<String> titulos = new ArrayList<>();
        for (String linea : md.split("\\R")) {
            Matcher m = TITULO.matcher(linea.stripLeading());
            if (m.matches()) {
                String texto = m.group(1).trim();
                if (!texto.isEmpty()) {
                    titulos.add(texto);
                }
            }
        }
        return List.copyOf(titulos);
    }

    public static List<String> extraerEnlaces(String md) {
        if (md == null) {
            throw new IllegalArgumentException("Markdown nulo");
        }
        List<String> urls = new ArrayList<>();
        Matcher m = ENLACE.matcher(md);
        while (m.find()) {
            String url = m.group(2).trim();
            if (!url.isEmpty()) {
                urls.add(url);
            }
        }
        return List.copyOf(urls);
    }
}
