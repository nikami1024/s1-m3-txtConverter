package chain;

public class DuplicateSpacesHandler extends TextHandler {

    @Override
    protected String process(String text) {
        return text.replaceAll("[ \\t]{2,}", " ");
    }
}