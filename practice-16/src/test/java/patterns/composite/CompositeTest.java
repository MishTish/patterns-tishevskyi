package patterns.composite;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class CompositeTest {
    @Test void leafReturnsItsOwnHours() {
        assertEquals(5, new Task("Design", 5).totalHours());
    }

    @Test void emptyGroupHasZeroHours() {
        assertEquals(0, new TaskGroup("Empty").totalHours());
    }

    @Test void nestedGroupsAreSummedRecursively() {
        TaskGroup backend = new TaskGroup("Backend")
                .add(new Task("API", 8))
                .add(new Task("DB", 4));
        TaskGroup project = new TaskGroup("Project")
                .add(new Task("Kickoff", 1))
                .add(backend)
                .add(new TaskGroup("Frontend").add(new Task("UI", 6)));
        assertEquals(19, project.totalHours());
    }
}
