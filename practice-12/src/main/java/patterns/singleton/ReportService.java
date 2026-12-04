package patterns.singleton;

class ReportService {
    private final Config config; // залежність є явною

    ReportService(Config config) {
        this.config = config;
    }

    String header() {
        return "Звіт [mode=" + config.mode() + "]";
    }
}
