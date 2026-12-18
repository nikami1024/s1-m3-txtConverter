package model;

import java.nio.file.Path;

public class Document {

    private Path sourcePath;
    private Path outputDir;
    private String content;
    private String format;
    private boolean lineNumbers;

    public Path getSourcePath() { return sourcePath; }
    public void setSourcePath(Path sourcePath) { this.sourcePath = sourcePath; }

    public Path getOutputDir() { return outputDir; }
    public void setOutputDir(Path outputDir) { this.outputDir = outputDir; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    public boolean isLineNumbers() { return lineNumbers; }
    public void setLineNumbers(boolean lineNumbers) { this.lineNumbers = lineNumbers; }

    public String getSourceFileName() {
        return sourcePath == null ? "document" : sourcePath.getFileName().toString();
    }

    public String getBaseName() {
        String name = getSourceFileName();
        int dot = name.lastIndexOf('.');
        return dot > 0 ? name.substring(0, dot) : name;
    }

    public Path getOutputDirectory() {
        return outputDir != null ? outputDir : getSourceDirectory();
    }

    public Path getSourceDirectory() {
        return sourcePath == null ? null : sourcePath.toAbsolutePath().getParent();
    }
}