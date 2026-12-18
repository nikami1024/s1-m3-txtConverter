package strategy;

import model.Document;

public interface ExportStrategy {
    String export(Document document);
}