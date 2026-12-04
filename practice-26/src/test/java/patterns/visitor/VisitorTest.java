package patterns.visitor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class VisitorTest {
    // ((1 + 2) + (3 + 4)): three levels of nesting
    private final Node tree = new AddNode(
            new AddNode(new NumberNode(1), new NumberNode(2)),
            new AddNode(new NumberNode(3), new NumberNode(4)));

    @Test void evaluatesNestedExpression() {
        assertEquals(10, tree.accept(new EvaluationVisitor()));
    }

    @Test void printsNestedExpression() {
        assertEquals("((1 + 2) + (3 + 4))", tree.accept(new PrintVisitor()));
    }

    @Test void deeplyLeftNestedExpression() {
        Node deep = new AddNode(new AddNode(new AddNode(new NumberNode(1), new NumberNode(2)), new NumberNode(3)), new NumberNode(4));
        assertEquals(10, deep.accept(new EvaluationVisitor()));
        assertEquals("(((1 + 2) + 3) + 4)", deep.accept(new PrintVisitor()));
    }
}
