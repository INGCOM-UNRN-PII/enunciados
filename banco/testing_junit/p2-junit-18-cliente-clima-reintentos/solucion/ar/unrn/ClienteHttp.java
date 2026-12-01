package ar.unrn;

import java.io.IOException;

public interface ClienteHttp {
    String get(String url) throws IOException;
}
