package patterns.prototype;

import java.util.*;

class ReviewSettings implements Prototype<ReviewSettings> {
    boolean required;
    List<String> reviewers;

    ReviewSettings(boolean required, List<String> reviewers) {
        this.required = required;
        this.reviewers = new ArrayList<>(reviewers);
    }

    @Override
    public ReviewSettings copy() {
        return new ReviewSettings(required, reviewers); // конструктор копіює список
    }
}
