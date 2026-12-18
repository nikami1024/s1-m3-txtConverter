package chain;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordReplaceHandler extends TextHandler {

    private final Map<String, String> replacements;

    public WordReplaceHandler(Map<String, String> replacements) {
        this.replacements = replacements;
    }

    @Override
    protected String process(String text) {
        String result = text;
        for (Map.Entry<String, String> e : replacements.entrySet()) {
            Pattern pattern = Pattern.compile(
                    "\\b" + Pattern.quote(e.getKey()) + "\\b",
                    Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE
            );
            Matcher matcher = pattern.matcher(result);
            result = matcher.replaceAll(Matcher.quoteReplacement(e.getValue()));
        }
        return result;
    }
}