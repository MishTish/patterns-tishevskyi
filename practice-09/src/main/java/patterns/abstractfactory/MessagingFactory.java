package patterns.abstractfactory;

interface MessagingFactory {
    MessageFormatter createFormatter();

    MessageSender createSender();
}
