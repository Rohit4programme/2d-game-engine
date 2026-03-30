package com.gameengine.core;

import java.util.*;

public class GameObject {
    private UUID id;
    private String name;
    private Scene scene;
    private GameObject parent;
    private final List<GameObject> children = new ArrayList<>();
    private final Map<Class<?>, Component> components = new HashMap<>();
    private boolean active = true;

    public GameObject(String name) {
        this.id = new UUID();
        this.name = name;
    }

    public GameObject(String name, UUID id) {
        this.id = id;
        this.name = name;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public Scene getScene() { return scene; }
    public void setScene(Scene scene) { this.scene = scene; }

    public GameObject getParent() { return parent; }
    public List<GameObject> getChildren() { return new ArrayList<>(children); }

    public void setParent(GameObject parent) {
        if (this.parent != null) {
            this.parent.children.remove(this);
        }
        this.parent = parent;
        if (parent != null && !parent.children.contains(this)) {
            parent.children.add(this);
        }
    }

    public void addChild(GameObject child) {
        child.setParent(this);
    }

    public void removeChild(GameObject child) {
        children.remove(child);
        if (child.parent == this) {
            child.parent = null;
        }
    }

    public <T extends Component> T addComponent(T component) {
        components.put(component.getClass(), component);
        return component;
    }

    public <T extends Component> T getComponent(Class<T> componentClass) {
        return componentClass.cast(components.get(componentClass));
    }

    public <T extends Component> boolean hasComponent(Class<T> componentClass) {
        return components.containsKey(componentClass);
    }

    public <T extends Component> void removeComponent(Class<T> componentClass) {
        Component component = components.remove(componentClass);
        if (component != null) {
            component.onDestroy();
        }
    }

    public Collection<Component> getAllComponents() {
        return new ArrayList<>(components.values());
    }

    public void start() {
        for (Component component : components.values()) {
            if (component.isEnabled()) {
                component.onStart();
            }
        }
        for (GameObject child : children) {
            child.start();
        }
    }

    public void update(float deltaTime) {
        if (!active) return;

        for (Component component : components.values()) {
            if (component.isEnabled()) {
                component.onUpdate(deltaTime);
            }
        }

        for (GameObject child : children) {
            child.update(deltaTime);
        }
    }

    public void destroy() {
        for (Component component : components.values()) {
            component.onDestroy();
        }
        components.clear();

        for (GameObject child : new ArrayList<>(children)) {
            child.destroy();
        }
        children.clear();
    }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}

