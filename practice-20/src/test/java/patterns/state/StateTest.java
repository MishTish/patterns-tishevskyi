package patterns.state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class StateTest {
    @Test void happyPathMovesThroughStates() {
        Application app = new Application();
        assertEquals("створено", app.status());
        app.submit();
        assertEquals("надіслано", app.status());
        app.review();
        assertEquals("здійснено огляд", app.status());
    }

    @Test void cannotReviewBeforeSubmit() {
        Application app = new Application();
        IllegalStateException e = assertThrows(IllegalStateException.class, app::review);
        assertEquals("Неможливо здійснити огляд з створено", e.getMessage());
        assertEquals("створено", app.status()); // стан не змінюється після збою
    }

    @Test void cannotSubmitTwice() {
        Application app = new Application();
        app.submit();
        IllegalStateException e = assertThrows(IllegalStateException.class, app::submit);
        assertEquals("Неможнливо надіслати з надіслано", e.getMessage());
    }
}
