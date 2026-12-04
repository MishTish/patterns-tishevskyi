package patterns.command;

class InsertTextCommand implements Command {
    private final StringBuilder doc;
    private final String text;

    InsertTextCommand(StringBuilder doc, String text) {
        this.doc = doc;
        this.text = text;
    }

    public void execute() {
        doc.append(text);
    }

    public void undo() {
        doc.setLength(doc.length() - text.length());
    }
}
