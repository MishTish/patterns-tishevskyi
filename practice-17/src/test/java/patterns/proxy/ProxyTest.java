package patterns.proxy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class ProxyTest {
    @Test void realImageNotCreatedUntilDisplayed() {
        int[] created = {0};
        new ImageProxy(() -> { created[0]++; return () -> {}; });
        assertEquals(0, created[0]);
    }

    @Test void realImageCreatedOnceAndReused() {
        int[] created = {0};
        int[] displayed = {0};
        ImageLoader proxy = new ImageProxy(() -> { created[0]++; return () -> displayed[0]++; });
        proxy.display();
        proxy.display();
        assertEquals(1, created[0]);
        assertEquals(2, displayed[0]);
    }

    @Test void worksWithRealImageThroughSameInterface() {
        ImageLoader proxy = new ImageProxy("photo.png");
        assertDoesNotThrow(proxy::display);
    }
}
