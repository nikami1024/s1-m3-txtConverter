package builder;

import model.Document;

import java.nio.file.Path;

public class DocumentBuilder {

    private final Document document = new Document();

    public DocumentBuilder fromFile(Path path) {
        document.setSourcePath(path);
        return this;
    }

    public DocumentBuilder withContent(String content) {
        document.setContent(content);
        return this;
    }

    public DocumentBuilder withFormat(String format) {
        document.setFormat(format);
        return this;
    }

    public DocumentBuilder withLineNumbers(boolean flag) {
        document.setLineNumbers(flag);
        return this;
    }

    public DocumentBuilder withOutputDir(Path dir) {
        document.setOutputDir(dir);
        return this;
    }

    public Document build() {
        if (document.getSourcePath() == null)
            throw new IllegalStateException("Не указан исходный файл");
        if (document.getContent() == null)
            throw new IllegalStateException("Нет содержимого");
        if (document.getFormat() == null)
            throw new IllegalStateException("Не указан формат");
        return document;
    }
}