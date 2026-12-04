package patterns.builder;


import java.util.Set;

final class Report {
    final String title;
    final String format;
    final String language;
    final boolean withCharts;
    final int pageLimit;
    final boolean draft;

    private Report(Builder b) {
        this.title = b.title;
        this.format = b.format;
        this.language = b.language;
        this.withCharts = b.withCharts;
        this.pageLimit = b.pageLimit;
        this.draft = b.draft;
    }

    static Builder builder() { return new Builder(); }

    static final class Builder {
        private String title;
        private String format = "PDF";
        private String language = "en";
        private boolean withCharts = false;
        private int pageLimit = 100;
        private boolean draft = false;

        Builder title(String v)        { this.title = v; return this; }
        Builder format(String v)       { this.format = v; return this; }
        Builder language(String v)     { this.language = v; return this; }
        Builder withCharts(boolean v)  { this.withCharts = v; return this; }
        Builder pageLimit(int v)       { this.pageLimit = v; return this; }
        Builder draft(boolean v)       { this.draft = v; return this; }

        Report build() {
            // the single place where invariants are checked
            if (title == null || title.isBlank())
                throw new IllegalArgumentException("потрібна назва файлу");
            if (!Set.of("PDF", "HTML", "DOCX").contains(format))
                throw new IllegalArgumentException("формат не підтримується: " + format);
            if (pageLimit < 1 || pageLimit > 1000)
                throw new IllegalArgumentException("pageLimit повинен буити у діапазоні 1..1000");
            return new Report(this);
        }
    }
}