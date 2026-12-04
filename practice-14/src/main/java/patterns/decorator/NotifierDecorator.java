package patterns.decorator;

abstract class NotifierDecorator implements Notifier {
    protected final Notifier wrapped;

    NotifierDecorator(Notifier wrapped) {
        this.wrapped = wrapped;
    }
}
