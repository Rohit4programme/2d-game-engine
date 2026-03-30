package com.gameengine.events;

public class InputEvent extends GameEvent {
    private String inputKey;
    private boolean isPressed;

    public InputEvent(Object source, String key, boolean pressed) {
        super(source);
        this.inputKey = key;
        this.isPressed = pressed;
    }

    public String getInputKey() { return inputKey; }
    public boolean isPressed() { return isPressed; }
}

