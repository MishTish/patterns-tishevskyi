package patterns.revisit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

class OrderServiceTest {

    // Runs the action with System.out redirected and returns what it printed.
    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
        } finally {
            System.setOut(original); // always restore, even if the action throws
        }
        return buffer.toString().replace(System.lineSeparator(), "\n");
    }

    private static OrderController consoleController() {
        return new OrderController(new OrderService(
                new PricingStrategyFactory(), new ConsoleOrderRepository(), new ConsoleNotifier()));
    }

    @Test void sameConsoleOutputAsLegacy() {
        for (String type : List.of("vip", "regular", "guest")) {
            String legacy = capture(() -> new LegacyOrderService().handle(type, 100, "a@x.com"));
            String refactored = capture(() -> consoleController().placeOrder(type, 100, "a@x.com"));
            assertEquals(legacy, refactored, "output differs for type " + type);
        }
    }

    @Test void savesOrderWithDiscountedTotalAndNotifies() {
        InMemoryOrderRepository repo = new InMemoryOrderRepository();
        List<Order> notified = new ArrayList<>();
        new OrderService(new PricingStrategyFactory(), repo, notified::add).handle("vip", 200, "b@x.com");

        assertEquals(180.0, repo.all().get(0).total(), 1e-9);
        assertEquals(1, notified.size());
    }

    @Test void factoryReturnsRightStrategyAndFallback() {
        PricingStrategyFactory f = new PricingStrategyFactory();
        assertInstanceOf(VipPricing.class, f.forType("vip"));
        assertInstanceOf(RegularPricing.class, f.forType("regular"));
        assertInstanceOf(RegularPricing.class, f.forType("guest"));
    }
}
