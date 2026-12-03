package JavaDesignPatterns.MementoPattern;

/*
Memento Design Pattern (Category: Behavioral)
Captures and externalizes an object's internal state without violating encapsulation,
so that the object can be restored to this state later.
This program demonstrates a TextEditor (Originator), an immutable EditorMemento snapshot,
and a HistoryManager (Caretaker) supporting save and undo operations.

Hint =>
1. Create an immutable EditorMemento class that stores a snapshot of the editor's text content.
2. Create a TextEditor (Originator) class with methods to type text, save() a memento, and restore() from one.
3. Create a HistoryManager (Caretaker) using a stack to store saved mementos without inspecting their contents.
4. Demonstrate editing, saving snapshots, and undoing changes back to earlier states in main().

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayDeque;
import java.util.Deque;

// Immutable Memento holding a point-in-time snapshot of the editor's content
final class EditorMemento {
    // Captured text state stored immutably
    private final String contentSnapshot;

    // Package-private constructor so only classes in this package (Originator) create snapshots
    EditorMemento(String contentSnapshot) {
        this.contentSnapshot = contentSnapshot;
    }

    // Package-private getter allowing the Originator to retrieve saved state
    String getSavedContent() {
        return contentSnapshot;
    }
}

// Originator class whose internal state needs to be saved and restored
class TextEditor {
    // Current mutable text buffer
    private String content = "";

    // Append new text to the editor buffer
    public void write(String text) {
        this.content += text;
    }

    // Return the current text content
    public String getContent() {
        return content;
    }

    // Create an immutable memento capturing the current text state
    public EditorMemento save() {
        return new EditorMemento(content);
    }

    // Restore the editor's content from a previously saved memento
    public void restore(EditorMemento memento) {
        if (memento != null) {
            this.content = memento.getSavedContent();
        }
    }
}

// Caretaker class responsible for maintaining the undo history of mementos
class HistoryManager {
    // LIFO stack storing saved EditorMemento snapshots
    private final Deque<EditorMemento> history = new ArrayDeque<>();

    // Push a snapshot onto the history stack
    public void saveState(TextEditor editor) {
        history.push(editor.save());
    }

    // Pop the most recent snapshot and restore it to the editor
    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            EditorMemento previousState = history.pop();
            editor.restore(previousState);
        } else {
            System.out.println("Nothing to undo.");
        }
    }
}

// Client class demonstrating the Memento Design Pattern
public class MementoPattern {
    public static void main(String[] args) {
        // Create the Originator (TextEditor) and Caretaker (HistoryManager)
        TextEditor editor = new TextEditor();
        HistoryManager history = new HistoryManager();

        // Save initial empty state before editing
        history.saveState(editor);

        // First edit and save snapshot
        editor.write("Hello, ");
        System.out.println("Current Content: \"" + editor.getContent() + "\"");
        history.saveState(editor);

        // Second edit and save snapshot
        editor.write("Behavioral Patterns! ");
        System.out.println("Current Content: \"" + editor.getContent() + "\"");
        history.saveState(editor);

        // Third unsaved edit
        editor.write("Accidental extra text.");
        System.out.println("After Mistake:   \"" + editor.getContent() + "\"");

        // Undo back to the second saved state
        history.undo(editor);
        System.out.println("After 1st Undo:  \"" + editor.getContent() + "\"");

        // Undo back to the first saved state
        history.undo(editor);
        System.out.println("After 2nd Undo:  \"" + editor.getContent() + "\"");

        // Undo back to the initial empty state
        history.undo(editor);
        System.out.println("After 3rd Undo:  \"" + editor.getContent() + "\"");
    }
}
