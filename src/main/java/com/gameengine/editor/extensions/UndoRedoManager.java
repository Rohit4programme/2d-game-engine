package com.gameengine.editor.extensions;

import java.util.*;

public class UndoRedoManager {

    public interface EditorAction {
        void execute();
        void undo();
        String getDescription();
    }

    private Stack<EditorAction> undoStack;
    private Stack<EditorAction> redoStack;

    public UndoRedoManager() {
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public void executeAction(EditorAction action) {
        action.execute();
        undoStack.push(action);
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            EditorAction action = undoStack.pop();
            action.undo();
            redoStack.push(action);
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            EditorAction action = redoStack.pop();
            action.execute();
            undoStack.push(action);
        }
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public void clear() {
        undoStack.clear();
        redoStack.clear();
    }

    public int getUndoCount() { return undoStack.size(); }
    public int getRedoCount() { return redoStack.size(); }

    public String getLastUndoDescription() {
        if (!undoStack.isEmpty()) {
            return undoStack.peek().getDescription();
        }
        return "";
    }

    public String getLastRedoDescription() {
        if (!redoStack.isEmpty()) {
            return redoStack.peek().getDescription();
        }
        return "";
    }
}

