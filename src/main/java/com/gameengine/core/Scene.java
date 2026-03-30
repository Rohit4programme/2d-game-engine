package com.gameengine.core;

import java.util.*;

public class Scene {
    private UUID id;
    private String name;
    private final List<GameObject> rootGameObjects = new ArrayList<>();
    private final Map<UUID, GameObject> gameObjectMap = new HashMap<>();

    public Scene(String name) {
        this.id = new UUID();
        this.name = name;
    }

    public Scene(String name, UUID id) {
        this.id = id;
        this.name = name;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void addGameObject(GameObject gameObject) {
        if (gameObject.getParent() == null) {
            rootGameObjects.add(gameObject);
        }
        gameObject.setScene(this);
        gameObjectMap.put(gameObject.getId(), gameObject);
    }

    public void removeGameObject(GameObject gameObject) {
        rootGameObjects.remove(gameObject);
        gameObjectMap.remove(gameObject.getId());
        gameObject.destroy();
    }

    public GameObject findGameObjectById(UUID id) {
        return gameObjectMap.get(id);
    }

    public GameObject findGameObjectByName(String name) {
        for (GameObject root : rootGameObjects) {
            GameObject result = findGameObjectByNameRecursive(root, name);
            if (result != null) return result;
        }
        return null;
    }

    private GameObject findGameObjectByNameRecursive(GameObject obj, String name) {
        if (obj.getName().equals(name)) return obj;
        for (GameObject child : obj.getChildren()) {
            GameObject result = findGameObjectByNameRecursive(child, name);
            if (result != null) return result;
        }
        return null;
    }

    public List<GameObject> getRootGameObjects() {
        return new ArrayList<>(rootGameObjects);
    }

    public List<GameObject> getAllGameObjects() {
        List<GameObject> all = new ArrayList<>();
        for (GameObject root : rootGameObjects) {
            collectGameObjects(root, all);
        }
        return all;
    }

    private void collectGameObjects(GameObject obj, List<GameObject> list) {
        list.add(obj);
        for (GameObject child : obj.getChildren()) {
            collectGameObjects(child, list);
        }
    }

    public void start() {
        for (GameObject root : rootGameObjects) {
            root.start();
        }
    }

    public void update(float deltaTime) {
        for (GameObject root : rootGameObjects) {
            root.update(deltaTime);
        }
    }

    public void destroy() {
        for (GameObject root : new ArrayList<>(rootGameObjects)) {
            root.destroy();
        }
        rootGameObjects.clear();
        gameObjectMap.clear();
    }

    @Override
    public String toString() {
        return "Scene: " + name + " (" + id + ")";
    }
}

