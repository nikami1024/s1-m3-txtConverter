package proxy;

import model.Document;

import java.util.HashMap;
import java.util.Map;

public class CachingConversionProxy implements ConversionService {

    private final ConversionService real;
    private final Map<String, String> registry = new HashMap<>();

    public CachingConversionProxy(ConversionService real) {
        this.real = real;
    }

    @Override
    public String convert(Document document) {
        String key = buildKey(document);
        if (registry.containsKey(key)) {
            System.out.println("\nЭтот файл уже обрабатывался с такими же параметрами.");
            System.out.println("Ранее созданный файл: " + registry.get(key));
            return registry.get(key);
        }

        String predictedName = real.convert(document);
        return registry.put(key, predictedName);
    }

    private String buildKey(Document document) {
        return document.getSourcePath().toAbsolutePath().toString()
                + "|" + document.getFormat()
                + "|" + document.isLineNumbers();
    }
}