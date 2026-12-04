package patterns.decorator;

class UppercaseNotifier extends NotifierDecorator {
    UppercaseNotifier(Notifier wrapped) {
        super(wrapped);
    }

    public void send(String message) {
        wrapped.send(message.toUpperCase());
    }
}
