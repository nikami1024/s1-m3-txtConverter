package decorator;

public class PlainOutput implements Output {

    private final String content;

    public PlainOutput(String content) {
        this.content = content;
    }

    @Override
    public String render() {
        return content;
    }
}