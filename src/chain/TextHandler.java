package chain;

public abstract class TextHandler {

    protected TextHandler next;

    public TextHandler setNext(TextHandler next) {
        this.next = next;
        return next;
    }

    public String handle(String text) {
        String processed = process(text);
        return next == null ? processed : next.handle(processed);
    }

    protected abstract String process(String text);
}