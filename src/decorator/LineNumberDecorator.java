package decorator;

import java.util.stream.Collectors;

public class LineNumberDecorator extends OutputDecorator {

    public LineNumberDecorator(Output wrapped) {
        super(wrapped);
    }

    @Override
    public String render() {
        String[] lines = wrapped.render().split("\n", -1);
        return java.util.stream.IntStream.range(0, lines.length)
                .mapToObj(i -> String.format("%4d | %s", i + 1, lines[i]))
                .collect(Collectors.joining("\n"));
    }
}