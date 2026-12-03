package patterns.abstractfactory;

import java.util.List;

class EmailSender implements MessageSender {
    private final List<String> log;

    EmailSender(List<String> log) {
        this.log = log;
    }

    public void send(String formatted) {
        log.add("EMAIL> " + formatted);
    }
}
