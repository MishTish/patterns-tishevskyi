package patterns.adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class AdapterTest {
    // записує виклики замість друкування
    static class RecordingWriter extends LegacyFileWriter {
        final List<String> calls = new ArrayList<>();
        @Override void writeEntry(String tag, String payload) { calls.add(tag + "|" + payload); }
    }

    @Test void translatesLogToWriteEntry() {
        RecordingWriter w = new RecordingWriter();
        new LegacyLoggerAdapter(w, "APP").log("started");
        assertEquals(List.of("APP|started"), w.calls);
    }

    @Test void usableThroughTargetInterface() {
        RecordingWriter w = new RecordingWriter();
        Logger logger = new LegacyLoggerAdapter(w, "SVC");
        logger.log("a");
        logger.log("b");
        assertEquals(List.of("SVC|a", "SVC|b"), w.calls);
    }

    @Test void tagIsConfigurable() {
        RecordingWriter w = new RecordingWriter();
        new LegacyLoggerAdapter(w, "X").log("m");
        new LegacyLoggerAdapter(w, "Y").log("m");
        assertEquals(List.of("X|m", "Y|m"), w.calls);
    }
}
