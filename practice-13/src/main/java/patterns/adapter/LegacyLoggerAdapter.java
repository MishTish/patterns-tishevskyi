package patterns.adapter;

class LegacyLoggerAdapter implements Logger {
    private final LegacyFileWriter writer;
    private final String tag;

    LegacyLoggerAdapter(LegacyFileWriter writer, String tag) {
        this.writer = writer;
        this.tag = tag;
    }

    @Override
    public void log(String message) {
        writer.writeEntry(tag, message);
    }
}
