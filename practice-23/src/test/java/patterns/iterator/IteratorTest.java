package patterns.iterator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class IteratorTest {
    // Course
    // ├── Module 1
    // │   ├── Topic 1.1
    // │   │   └── Subtopic 1.1.1
    // │   └── Topic 1.2
    // └── Module 2
    private final TreeNode course = new TreeNode("Course",
            new TreeNode("Module 1",
                    new TreeNode("Topic 1.1", new TreeNode("Subtopic 1.1.1")),
                    new TreeNode("Topic 1.2")),
            new TreeNode("Module 2"));

    @Test void visitsNodesInDepthFirstPreOrder() {
        List<String> names = new ArrayList<>();
        for (TreeNode n : course.depthFirst()) names.add(n.name());
        assertEquals(List.of("Course", "Module 1", "Topic 1.1", "Subtopic 1.1.1", "Topic 1.2", "Module 2"), names);
    }

    @Test void singleNodeTreeYieldsOnlyItself() {
        Iterator<TreeNode> it = new DepthFirstIterator(new TreeNode("Only"));
        assertEquals("Only", it.next().name());
        assertFalse(it.hasNext());
    }

    @Test void nextAfterEndThrows() {
        Iterator<TreeNode> it = new DepthFirstIterator(new TreeNode("Only"));
        it.next();
        assertThrows(NoSuchElementException.class, it::next);
    }
}
