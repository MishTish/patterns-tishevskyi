package patterns.abstractfactory;

import java.util.List;

class SmsFactory implements MessagingFactory {
    private final List<String> log;

    SmsFactory(List<String> log) {
        this.log = log;
    }

    public MessageFormatter createFormatter() {
        return new SmsFormatter();
    }

    public MessageSender createSender() {
        return new SmsSender(log);
    }
}
