package com.gameengine.input;

import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.KeyEvent;
import java.util.*;

public class InputManager {
    private final Set<KeyCode> pressedKeys = new HashSet<>();
    private final Set<KeyCode> releasedKeys = new HashSet<>();
    private final Set<MouseButton> pressedMouseButtons = new HashSet<>();
    private float mouseX = 0;
    private float mouseY = 0;
    private float mouseScrollDelta = 0;

    public boolean isKeyPressed(KeyCode key) {
        return pressedKeys.contains(key);
    }

    public boolean isKeyReleased(KeyCode key) {
        return releasedKeys.contains(key);
    }

    public boolean isMouseButtonPressed(MouseButton button) {
        return pressedMouseButtons.contains(button);
    }

    public float getMouseX() { return mouseX; }
    public float getMouseY() { return mouseY; }
    public float getMouseScrollDelta() { return mouseScrollDelta; }

    public void update() {
        releasedKeys.clear();
        mouseScrollDelta = 0;
    }

    public void handleKeyPressed(KeyEvent event) {
        pressedKeys.add(event.getCode());
    }

    public void handleKeyReleased(KeyEvent event) {
        pressedKeys.remove(event.getCode());
        releasedKeys.add(event.getCode());
    }

    public void handleMousePressed(MouseEvent event) {
        mouseX = (float) event.getX();
        mouseY = (float) event.getY();
        pressedMouseButtons.add(event.getButton());
    }

    public void handleMouseReleased(MouseEvent event) {
        mouseX = (float) event.getX();
        mouseY = (float) event.getY();
        pressedMouseButtons.remove(event.getButton());
    }

    public void handleMouseMoved(MouseEvent event) {
        mouseX = (float) event.getX();
        mouseY = (float) event.getY();
    }

    public void handleMouseScroll(double deltaY) {
        mouseScrollDelta = (float) deltaY;
    }

    public boolean isWKeyPressed() { return isKeyPressed(KeyCode.W); }
    public boolean isAKeyPressed() { return isKeyPressed(KeyCode.A); }
    public boolean isSKeyPressed() { return isKeyPressed(KeyCode.S); }
    public boolean isDKeyPressed() { return isKeyPressed(KeyCode.D); }

    public boolean isUpArrowPressed() { return isKeyPressed(KeyCode.UP); }
    public boolean isDownArrowPressed() { return isKeyPressed(KeyCode.DOWN); }
    public boolean isLeftArrowPressed() { return isKeyPressed(KeyCode.LEFT); }
    public boolean isRightArrowPressed() { return isKeyPressed(KeyCode.RIGHT); }

    public boolean isSpacePressed() { return isKeyPressed(KeyCode.SPACE); }
    public boolean isEnterPressed() { return isKeyPressed(KeyCode.ENTER); }
}

