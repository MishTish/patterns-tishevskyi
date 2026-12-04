package patterns.prototype;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

class PrototypeTest {
    private CourseProfile base() {
        return new CourseProfile("Java", "ua", List.of("oop", "basics"),
                new ReviewSettings(true, List.of("марія", "денис")));
    }

    @Test void copyHasEqualValuesButIsADifferentGraph() {
        CourseProfile base = base();
        CourseProfile copy = base.copy();
        assertNotSame(base, copy);
        assertNotSame(base.tags, copy.tags);
        assertNotSame(base.reviewSettings, copy.reviewSettings);
        assertEquals(base.tags, copy.tags);
        assertEquals(base.reviewSettings.reviewers, copy.reviewSettings.reviewers);
    }

    @Test void changingCopyTagsDoesNotAffectBase() {
        CourseProfile base = base();
        CourseProfile copy = base.copy();
        copy.tags.add("вищий");
        assertEquals(2, base.tags.size());
        assertEquals(3, copy.tags.size());
    }

    @Test void changingCopyReviewSettingsDoesNotAffectBase() {
        CourseProfile base = base();
        CourseProfile copy = base.copy();
        copy.reviewSettings.required = false;
        copy.reviewSettings.reviewers.add("анна");
        assertTrue(base.reviewSettings.required);
        assertEquals(List.of("марія", "денис"), base.reviewSettings.reviewers);
    }
}
