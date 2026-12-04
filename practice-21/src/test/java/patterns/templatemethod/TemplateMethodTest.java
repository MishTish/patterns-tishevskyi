package patterns.templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class TemplateMethodTest {
    @Test void salesReportFollowsSkeleton() {
        assertEquals(
                List.of("Завантаження даних продажі", "Форматування як таблиці", "Збереження звіту продажі"),
                new SalesReportGenerator().generate());
    }

    @Test void inventoryReportFollowsSameSkeleton() {
        assertEquals(
                List.of("Завантаження даних інвентар", "Форматування як таблиці", "Збереження звіту інвентар"),
                new InventoryReportGenerator().generate());
    }

    @Test void hookCanBeOverriddenWithoutChangingOrder() {
        ReportGenerator g = new InventoryReportGenerator() {
            @Override protected void format() { emit("Форматування як список"); }
        };
        assertEquals(
                List.of("Завантаження даних інвентар", "Форматування як список", "Збереження звіту інвентар"),
                g.generate());
    }
}
