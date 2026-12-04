package patterns.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class MediatorTest {
    @Test void everyoneExceptSenderReceivesMessage() {
        ChatRoom room = new ChatRoom();
        ChatUser ann = new ChatUser("Ann", room);
        ChatUser bob = new ChatUser("Bob", room);
        ChatUser eve = new ChatUser("Eve", room);
        room.register(ann); room.register(bob); room.register(eve);

        ann.send("hello");

        assertEquals(List.of("Ann: hello"), bob.inbox);
        assertEquals(List.of("Ann: hello"), eve.inbox);
        assertTrue(ann.inbox.isEmpty());
    }

    @Test void unregisteredUserDoesNotReceiveMessages() {
        ChatRoom room = new ChatRoom();
        ChatUser ann = new ChatUser("Ann", room);
        ChatUser bob = new ChatUser("Bob", room);
        ChatUser outsider = new ChatUser("Zed", room); // не зарегістрован
        room.register(ann); room.register(bob);

        ann.send("hi");

        assertEquals(List.of("Ann: hi"), bob.inbox);
        assertTrue(outsider.inbox.isEmpty());
    }

    @Test void unregisteredUserCannotSend() {
        ChatRoom room = new ChatRoom();
        ChatUser ann = new ChatUser("Ann", room);
        ChatUser outsider = new ChatUser("Zed", room);
        room.register(ann);

        assertThrows(IllegalStateException.class, () -> outsider.send("let me in"));
        assertTrue(ann.inbox.isEmpty());
    }
}
