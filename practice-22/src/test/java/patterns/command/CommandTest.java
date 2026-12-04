package patterns.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class CommandTest {
    @Test void executeChangesDocumentAndUndoRestoresIt() {
        StringBuilder doc = new StringBuilder("Hello");
        EditorInvoker editor = new EditorInvoker();
        editor.run(new InsertTextCommand(doc, ", world"));
        assertEquals("Hello, world", doc.toString());
        assertTrue(editor.undo());
        assertEquals("Hello", doc.toString());
    }

    @Test void undoOnEmptyHistoryDoesNotCrash() {
        EditorInvoker editor = new EditorInvoker();
        assertDoesNotThrow(editor::undo);
        assertFalse(editor.undo());
        assertEquals(0, editor.historySize());
    }

    @Test void removeIsUndoneAndMultipleUndosRunInReverseOrder() {
        StringBuilder doc = new StringBuilder();
        EditorInvoker editor = new EditorInvoker();
        editor.run(new InsertTextCommand(doc, "abc"));
        editor.run(new InsertTextCommand(doc, "def"));
        editor.run(new RemoveLastCommand(doc, 4));
        assertEquals("ab", doc.toString());
        editor.undo();
        assertEquals("abcdef", doc.toString());
        editor.undo();
        assertEquals("abc", doc.toString());
        editor.undo();
        assertEquals("", doc.toString());
    }
}
