package patterns.revisit;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

class LegacyLegacyOrderServiceTest {
    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream captured = new ByteArrayOutputStream();

    @BeforeEach
    void capture()  { System.setOut(new PrintStream(captured)); }
    @AfterEach  void restore()  { System.setOut(originalOut); }

    private String run(String type, double amount) {
        new LegacyOrderService().handle(type, amount, "a@x.com");
        return captured.toString().replace(System.lineSeparator(), "\n");
    }

    @Test void vipGetsTenPercentDiscount() {
        assertEquals("Saving order for a@x.com\nTotal: 90.0\nEmail sent to a@x.com\n", run("vip", 100));
    }

    @Test void regularPaysFullAmount() {
        assertEquals("Saving order for a@x.com\nTotal: 100.0\nEmail sent to a@x.com\n", run("regular", 100));
    }

    @Test void unknownTypePaysFullAmount() {
        assertEquals("Saving order for a@x.com\nTotal: 100.0\nEmail sent to a@x.com\n", run("guest", 100));
    }
}
