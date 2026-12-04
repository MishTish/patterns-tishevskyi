package patterns.mediator;

import java.util.ArrayList;
import java.util.List;

class ChatRoom implements ChatMediator {
    private final List<ChatUser> users = new ArrayList<>();

    @Override
    public void register(ChatUser user) {
        if (!users.contains(user)) users.add(user);
    }

    @Override
    public void send(String message, ChatUser from) {
        if (!users.contains(from)) {
            throw new IllegalStateException(from.name + " is not registered in this room");
        }
        for (ChatUser u : users) {
            if (u != from) u.receive(from, message);
        }
    }
}
