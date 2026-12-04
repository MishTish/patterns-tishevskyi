package patterns.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class DecoratorTest {
    @Test void prefixDecoratorAddsPrefix() {
        List<String> got = new ArrayList<>();
        Notifier n = new PrefixNotifier(got::add, "urgent: ");
        n.send("hi");
        assertEquals(List.of("urgent: hi"), got);
    }

    @Test void orderOfStackingMatters() {
        List<String> a = new ArrayList<>();
        new PrefixNotifier(new UppercaseNotifier(a::add), "urgent: ").send("hi"); // префікс, потім капс
        List<String> b = new ArrayList<>();
        new UppercaseNotifier(new PrefixNotifier(b::add, "urgent: ")).send("hi"); // капс, потім префікс
        assertEquals(List.of("URGENT: HI"), a);
        assertEquals(List.of("urgent: HI"), b);
    }

    @Test void countingDecoratorDelegatesAndCounts() {
        List<String> got = new ArrayList<>();
        CountingNotifier n = new CountingNotifier(got::add);
        n.send("a");
        n.send("b");
        assertEquals(2, n.count);
        assertEquals(List.of("a", "b"), got);
    }
}
