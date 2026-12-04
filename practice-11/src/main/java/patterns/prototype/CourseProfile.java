package patterns.prototype;

import java.util.*;

class CourseProfile implements Prototype<CourseProfile> {
    String name;
    String language;
    List<String> tags;
    ReviewSettings reviewSettings;

    CourseProfile(String name, String language, List<String> tags, ReviewSettings reviewSettings) {
        this.name = name;
        this.language = language;
        this.tags = new ArrayList<>(tags);
        this.reviewSettings = reviewSettings;
    }

    @Override public CourseProfile copy() {
        return new CourseProfile(name, language, tags, reviewSettings.copy()); // глибока копія
    }
}
