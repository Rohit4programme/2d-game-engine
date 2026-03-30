package com.gameengine.core;

public abstract class Component {
    protected GameObject gameObject;
    protected boolean enabled = true;

    public Component(GameObject gameObject) {
        this.gameObject = gameObject;
    }

    public GameObject getGameObject() {
        return gameObject;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void onStart() {}

    public void onUpdate(float deltaTime) {}

    public void onDestroy() {}

    public abstract java.util.Map<String, Object> serialize();

    public abstract String getComponentType();
}

