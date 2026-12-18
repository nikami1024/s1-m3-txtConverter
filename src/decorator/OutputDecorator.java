package decorator;

public abstract class OutputDecorator implements Output {

    protected final Output wrapped;

    protected OutputDecorator(Output wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String render() {
        return wrapped.render();
    }
}