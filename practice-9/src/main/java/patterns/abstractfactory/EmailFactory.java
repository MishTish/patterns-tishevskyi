package patterns.abstractfactory;

import java.util.List;

class EmailFactory implements MessagingFactory {
    private final List<String> log;

    EmailFactory(List<String> log) {
        this.log = log;
    }

    public MessageFormatter createFormatter() {
        return new EmailFormatter();
    }

    public MessageSender createSender() {
        return new EmailSender(log);
    }
}
