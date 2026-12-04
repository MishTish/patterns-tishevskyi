package patterns.command;

import java.util.ArrayDeque;
import java.util.Deque;

class EditorInvoker {
    private final Deque<Command> history = new ArrayDeque<>();

    void run(Command c) {
        c.execute();
        history.push(c);
    }

    /**
     * @return false якщо не було чого скасовувати
     */
    boolean undo() {
        if (history.isEmpty()) return false;
        history.pop().undo();
        return true;
    }

    int historySize() {
        return history.size();
    }
}
