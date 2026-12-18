package adapter;

import java.nio.file.Path;

public interface FileStorage {
    Path save(Path directory, String fileName, String content);
}