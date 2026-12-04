package patterns.mediator;

import java.util.ArrayList;
import java.util.List;

class ChatUser {
    final String name;
    final List<String> inbox = new ArrayList<>();
    private final ChatMediator mediator;

    ChatUser(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    void send(String text) {
        mediator.send(text, this);
    }

    void receive(ChatUser from, String text) {
        inbox.add(from.name + ": " + text);
    }
}
