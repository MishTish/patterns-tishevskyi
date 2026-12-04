package patterns.adapter;

// застарілий клас стороннього розробника, без змін
class LegacyFileWriter {
    void writeEntry(String tag, String payload) {
        System.out.println("[" + tag + "] " + payload);
    }
}
