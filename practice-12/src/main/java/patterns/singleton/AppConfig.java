package patterns.singleton;

enum AppConfig implements Config {
    INSTANCE;

    @Override
    public String mode() {
        return "prod";
    }
}
