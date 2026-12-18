package chain;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SentenceCaseHandler extends TextHandler {

    @Override
    protected String process(String text) {
        return Arrays.stream(text.split("\n", -1))
                .map(SentenceCaseHandler::toSentenceCase)
                .collect(Collectors.joining("\n"));
    }

    private static String toSentenceCase(String line) {
        if (line.isBlank()) return line;
        String lower = line.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}