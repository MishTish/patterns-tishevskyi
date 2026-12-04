package patterns.decorator;

class PrefixNotifier extends NotifierDecorator {
    private final String prefix;

    PrefixNotifier(Notifier wrapped, String prefix) {
        super(wrapped);
        this.prefix = prefix;
    }

    public void send(String message) {
        wrapped.send(prefix + message);
    }
}
