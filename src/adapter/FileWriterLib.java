package adapter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriterLib {

    public void writeBytes(String absolutePath, byte[] data) throws IOException {
        Files.write(Path.of(absolutePath), data);
    }

    public static byte[] encodeUtf8(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }
}