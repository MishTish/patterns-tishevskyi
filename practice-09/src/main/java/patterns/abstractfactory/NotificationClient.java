package patterns.abstractfactory;

// Клієнт бачить лише абстрактну фабрику, тому він не може змішувати сімейства.
class NotificationClient {
    private final MessageFormatter formatter;
    private final MessageSender sender;

    NotificationClient(MessagingFactory factory) {
        this.formatter = factory.createFormatter();
        this.sender = factory.createSender();
    }

    void notify(String text) { sender.send(formatter.format(text)); }
}
