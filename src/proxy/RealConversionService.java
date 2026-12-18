package proxy;

import adapter.FileStorage;
import chain.TextHandler;
import decorator.LineNumberDecorator;
import decorator.Output;
import decorator.PlainOutput;
import model.Document;
import strategy.Exporter;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RealConversionService implements ConversionService {

    private final TextHandler chain;
    private final Exporter exporter;
    private final FileStorage storage;

    public RealConversionService(TextHandler chain, Exporter exporter, FileStorage storage) {
        this.chain = chain;
        this.exporter = exporter;
        this.storage = storage;
    }

    @Override
    public String convert(Document document) {
        String processed = chain.handle(document.getContent());
        document.setContent(processed);

        String rendered = exporter.run(document);

        Output output = new PlainOutput(rendered);
        if (document.isLineNumbers()) {
            output = new LineNumberDecorator(output);
        }
        String finalContent = output.render();

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String fileName = "Converted_" + document.getBaseName() + "_" + timestamp + "." + document.getFormat();

        Path saved = storage.save(document.getOutputDirectory(), fileName, finalContent);
        System.out.println("\nГотово! Файл сохранён: " + saved);
        return saved.getFileName().toString();
    }
}