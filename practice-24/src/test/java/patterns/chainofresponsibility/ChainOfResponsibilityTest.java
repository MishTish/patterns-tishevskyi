package patterns.chainofresponsibility;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class ChainOfResponsibilityTest {
    private Validator chain() {
        Validator head = new RequiredValidator();
        head.setNext(new MinLengthValidator(3)).setNext(new FormatValidator());
        return head;
    }

    @Test void validInputPassesAllLinks() {
        ValidationResult r = chain().validate("user_01");
        assertTrue(r.valid());
        assertNull(r.rejectedBy());
    }

    @Test void emptyInputIsRejectedByRequiredLinkFirst() {
        ValidationResult r = chain().validate("");
        assertFalse(r.valid());
        assertEquals("RequiredValidator", r.rejectedBy());
    }

    @Test void shortAndBadFormatAreRejectedByTheRightLink() {
        assertEquals("MinLengthValidator", chain().validate("ab").rejectedBy());
        assertEquals("FormatValidator", chain().validate("1user").rejectedBy());
    }
}
