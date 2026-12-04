package patterns.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class BuilderTest {
    @Test void buildsReportWithDefaults() {
        Report r = Report.builder().title("Q3").build();
        assertEquals("Q3", r.title);
        assertEquals("PDF", r.format);
        assertEquals("en", r.language);
        assertFalse(r.draft);
    }

    @Test void buildsReportWithNamedOptions() {
        Report r = Report.builder().title("Q3").format("HTML").language("uk")
                .withCharts(true).pageLimit(20).draft(true).build();
        assertEquals("HTML", r.format);
        assertTrue(r.withCharts);
        assertEquals(20, r.pageLimit);
        assertTrue(r.draft);
    }

    @Test void validationRejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> Report.builder().build());                         // no title
        assertThrows(IllegalArgumentException.class, () -> Report.builder().title("x").format("TXT").build()); // bad format
        assertThrows(IllegalArgumentException.class, () -> Report.builder().title("x").pageLimit(0).build());  // bad limit
    }
}
