import adapter.*;
import builder.*;
import chain.*;
import config.*;
import input.*;
import model.*;
import proxy.*;
import strategy.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    // Папка с исходными .txt файлами
    private static final Path INPUT_DIR = Paths.get("input");

    // Папка для сохранения результатов
    private static final Path OUTPUT_DIR = Paths.get("output");

    public static void main(String[] args) throws IOException {
        System.out.println("===== Конвертер-нормализатор документов =====\n");

        Scanner scanner = new Scanner(System.in);

        if (!prepareDirectories()) return;

        Map<String, String> replacements = ConfigLoader.load("wordsToReplace.config");
        TextHandler chain = new TrimHandler();
        chain.setNext(new DuplicateSpacesHandler())
                .setNext(new WordReplaceHandler(replacements))
                .setNext(new SentenceCaseHandler());

        Exporter exporter = new Exporter();
        exporter.register("txt", new TxtExport());
        exporter.register("md", new MarkdownExport());

        FileStorage storage = new FileStorageAdapter();

        ConversionService real = new RealConversionService(chain, exporter, storage);
        ConversionService proxy = new CachingConversionProxy(real);

        InputValidator validator = new InputValidator();

        while (true) {
            List<Path> txtFiles = findTxtFiles(INPUT_DIR);
            if (txtFiles.isEmpty()) {
                System.out.println("В папке " + INPUT_DIR + " нет .txt файлов.");
                return;
            }

            System.out.println("\nНайдены файлы в папке " + INPUT_DIR + ":");
            for (int i = 0; i < txtFiles.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + txtFiles.get(i).getFileName());
            }
            System.out.println();

            int fileIndex = validator.promptFileIndex(txtFiles.size());
            Path chosenFile = txtFiles.get(fileIndex - 1);

            String format = validator.promptFormat();
            boolean lineNumbers = validator.promptLineNumbers();

            String content = Files.readString(chosenFile);
            Document document = new DocumentBuilder()
                    .fromFile(chosenFile)
                    .withContent(content)
                    .withFormat(format)
                    .withLineNumbers(lineNumbers)
                    .withOutputDir(OUTPUT_DIR)
                    .build();

            proxy.convert(document);

            if (!validator.promptContinue()) {
                System.out.println("\nСпасибо за использование нашего сервиса! Приходите ещё!");
                return;
            }
            System.out.println();
        }
    }

    private static boolean prepareDirectories() throws IOException {
        if (!Files.exists(INPUT_DIR)) {
            System.out.println("Папка " + INPUT_DIR.toAbsolutePath()
                    + " не найдена. Создайте её и положите туда .txt файлы.");
            return false;
        }
        if (!Files.isDirectory(INPUT_DIR)) {
            System.out.println("Путь " + INPUT_DIR + " не является папкой. Перепроверьте папку.");
            return false;
        }
        if (!Files.exists(OUTPUT_DIR)) {
            Files.createDirectories(OUTPUT_DIR);
            System.out.println("Создана папка для результатов: " + OUTPUT_DIR.toAbsolutePath());
        }
        return true;
    }

    private static List<Path> findTxtFiles(Path dir) throws IOException {
        return Files.list(dir)
                .filter(p -> p.toString().toLowerCase().endsWith(".txt"))
                .filter(Files::isRegularFile)
                .sorted()
                .collect(Collectors.toList());
    }
}