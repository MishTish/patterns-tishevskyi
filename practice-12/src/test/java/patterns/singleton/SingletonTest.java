package patterns.singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class SingletonTest {
    @Test void usesInjectedConfigInsteadOfGlobal() {
        ReportService service = new ReportService(() -> "test"); // фейк через lambda
        assertEquals("Звіт [mode=test]", service.header());
    }

    @Test void productionWiringUsesSingleton() {
        ReportService service = new ReportService(AppConfig.INSTANCE);
        assertEquals("Звіт [mode=prod]", service.header());
    }

    @Test void enumGivesExactlyOneInstance() {
        assertSame(AppConfig.INSTANCE, AppConfig.valueOf("INSTANCE"));
        assertEquals(1, AppConfig.values().length);
    }
}
