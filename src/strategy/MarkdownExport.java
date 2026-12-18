package strategy;

import model.Document;

public class MarkdownExport implements ExportStrategy {

    @Override
    public String export(Document document) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ").append(document.getBaseName()).append("\n\n");
        sb.append(document.getContent());
        sb.append("\n");
        return sb.toString();
    }
}