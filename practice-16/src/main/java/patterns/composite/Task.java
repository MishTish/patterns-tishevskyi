package patterns.composite;

class Task implements WorkItem {
    private final String title;
    private final int hours;

    Task(String title, int hours) {
        this.title = title;
        this.hours = hours;
    }

    public String title() {
        return title;
    }

    public int totalHours() {
        return hours;
    }
}
