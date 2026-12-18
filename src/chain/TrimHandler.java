package chain;

import java.util.Arrays;
import java.util.stream.Collectors;

public class TrimHandler extends TextHandler {

    @Override
    protected String process(String text) {
        return Arrays.stream(text.split("\n", -1))
                .map(String::strip)
                .collect(Collectors.joining("\n"));
    }
}