package patterns.command;

class RemoveLastCommand implements Command {
    private final StringBuilder doc;
    private final int length;
    private String removed = ""; // стан, збережений методом execute() і необхідний для undo()

    RemoveLastCommand(StringBuilder doc, int length) {
        this.doc = doc;
        this.length = length;
    }

    public void execute() {
        int n = Math.min(length, doc.length());
        removed = doc.substring(doc.length() - n);
        doc.setLength(doc.length() - n);
    }

    public void undo() {
        doc.append(removed);
    }
}
