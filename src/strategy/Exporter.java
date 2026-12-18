package strategy;

import model.Document;

import java.util.HashMap;
import java.util.Map;

public class Exporter {

    private final Map<String, ExportStrategy> strategies = new HashMap<>();

    public void register(String format, ExportStrategy strategy) {
        strategies.put(format, strategy);
    }

    public String run(Document document) {
        ExportStrategy strategy = strategies.get(document.getFormat());
        if (strategy == null)
            throw new IllegalArgumentException("Неизвестный формат: " + document.getFormat());
        return strategy.export(document);
    }
}