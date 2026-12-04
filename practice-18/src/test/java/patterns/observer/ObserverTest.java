package patterns.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class ObserverTest {
    @Test void allSubscribersAreNotifiedInOrder() {
        OrderStatusPublisher pub = new OrderStatusPublisher();
        List<String> log = new ArrayList<>();
        pub.subscribe((id, s) -> log.add("audit:" + id + ":" + s));
        pub.subscribe((id, s) -> log.add("notify:" + id + ":" + s));
        pub.subscribe((id, s) -> log.add("analytics:" + id + ":" + s));
        pub.changeStatus("o1", "SHIPPED");
        assertEquals(List.of("audit:o1:SHIPPED", "notify:o1:SHIPPED", "analytics:o1:SHIPPED"), log);
    }

    @Test void unsubscribedListenerGetsNothing() {
        OrderStatusPublisher pub = new OrderStatusPublisher();
        AuditListener audit = new AuditListener();
        pub.subscribe(audit);
        pub.changeStatus("o1", "NEW");
        pub.unsubscribe(audit);
        pub.changeStatus("o1", "PAID");
        assertEquals(List.of("AUDIT o1:NEW"), audit.entries);
    }

    @Test void listenerMayUnsubscribeDuringNotification() {
        OrderStatusPublisher pub = new OrderStatusPublisher();
        List<String> log = new ArrayList<>();
        OrderStatusListener[] once = new OrderStatusListener[1];
        once[0] = (id, s) -> { log.add(s); pub.unsubscribe(once[0]); };
        pub.subscribe(once[0]);
        assertDoesNotThrow(() -> { pub.changeStatus("o", "A"); pub.changeStatus("o", "B"); });
        assertEquals(List.of("A"), log);
    }
}
