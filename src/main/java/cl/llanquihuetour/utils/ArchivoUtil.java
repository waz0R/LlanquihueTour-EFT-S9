package cl.llanquihuetour.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class ArchivoUtil {

    private ArchivoUtil() { }

    public static List<String> leerLineas(String ruta) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (String linea : Files.readAllLines(Path.of(ruta), StandardCharsets.UTF_8)) {
            String limpia = linea.trim();
            if (!limpia.isEmpty() && !limpia.startsWith("#")) {
                lineas.add(limpia);
            }
        }
        return lineas;
    }
}
