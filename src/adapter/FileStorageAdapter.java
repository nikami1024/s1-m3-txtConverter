package adapter;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;

public class FileStorageAdapter implements FileStorage {

    private final FileWriterLib lib = new FileWriterLib();

    @Override
    public Path save(Path directory, String fileName, String content) {
        Path target = directory.resolve(fileName).toAbsolutePath();
        try {
            lib.writeBytes(target.toString(), FileWriterLib.encodeUtf8(content));
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось сохранить файл: " + target, e);
        }
        return target;
    }
}