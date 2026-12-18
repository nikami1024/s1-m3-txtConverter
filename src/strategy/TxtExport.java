package strategy;

import model.Document;

public class TxtExport implements ExportStrategy {

    @Override
    public String export(Document document) {
        return document.getContent() + "\n";
    }
}