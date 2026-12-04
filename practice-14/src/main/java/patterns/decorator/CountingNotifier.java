package patterns.decorator;

class CountingNotifier extends NotifierDecorator {
    int count;

    CountingNotifier(Notifier wrapped) {
        super(wrapped);
    }

    public void send(String message) {
        count++;
        wrapped.send(message);
    }
}
