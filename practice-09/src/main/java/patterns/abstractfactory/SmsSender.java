package patterns.abstractfactory;

import java.util.List;

class SmsSender implements MessageSender {
    private final List<String> log;

    SmsSender(List<String> log) {
        this.log = log;
    }

    public void send(String formatted) {
        log.add("SMS> " + formatted);
    }
}
