package patterns.composite;

import java.util.*;

class TaskGroup implements WorkItem {
    private final String title;
    private final List<WorkItem> children = new ArrayList<>();

    TaskGroup(String title) {
        this.title = title;
    }

    TaskGroup add(WorkItem item) {
        children.add(item);
        return this;
    }

    public String title() {
        return title;
    }

    public int totalHours() {
        int sum = 0;
        for (WorkItem child : children) {
            sum += child.totalHours(); // рекурсія через спільний контракт
        }
        return sum;
    }
}
