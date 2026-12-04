package patterns.facade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class FacadeTest {
    private final List<String> calls = new ArrayList<>();

    private OrderFacade facade(boolean valid) {
        return new OrderFacade(
                new OrderValidator() { boolean validate(String id) { calls.add("validate"); return valid; } },
                new OrderProcessor() { void process(String id)    { calls.add("process"); } },
                new ReceiptPrinter() { void print(String id)      { calls.add("print"); } });
    }

    @Test void callsSubsystemsInCorrectOrder() {
        assertTrue(facade(true).checkout("o1"));
        assertEquals(List.of("validate", "process", "print"), calls);
    }

    @Test void invalidOrderStopsAfterValidation() {
        assertFalse(facade(false).checkout("o2"));
        assertEquals(List.of("validate"), calls);
    }

    @Test void defaultConstructorWorks() {
        assertTrue(new OrderFacade().checkout("o3"));
    }
}
