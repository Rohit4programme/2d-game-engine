package com.gameengine.editor.extensions;

import com.gameengine.core.GameObject;
import com.gameengine.core.Scene;
import com.gameengine.core.components.Transform;
import java.util.*;

public class LevelEditor {

    public static class EditorGrid {
        public float gridSize;
        public boolean showGrid;
        public boolean snapToGrid;

        public EditorGrid(float gridSize) {
            this.gridSize = gridSize;
            this.showGrid = true;
            this.snapToGrid = true;
        }

        public float snapPosition(float position) {
            if (!snapToGrid) return position;
            return Math.round(position / gridSize) * gridSize;
        }
    }

    private Scene editingScene;
    private EditorGrid grid;
    private GameObject selectedObject;
    private List<GameObject> selectedObjects;
    private boolean isDragging;
    private float dragOffsetX, dragOffsetY;
    private Map<String, GameObject> prefabTemplates;

    public LevelEditor() {
        this.grid = new EditorGrid(32);
        this.selectedObjects = new ArrayList<>();
        this.prefabTemplates = new HashMap<>();
        this.isDragging = false;
    }

    public void newLevel(String levelName) {
        this.editingScene = new Scene(levelName);
        this.selectedObjects.clear();
        this.selectedObject = null;
    }

    public void loadLevel(Scene scene) {
        this.editingScene = scene;
        this.selectedObjects.clear();
        this.selectedObject = null;
    }

    public GameObject placeObject(String prefabName, float x, float y) {
        if (editingScene == null) return null;

        GameObject obj = new GameObject(prefabName);
        Transform transform = new Transform(obj);
        transform.setPosition(grid.snapPosition(x), grid.snapPosition(y));
        obj.addComponent(transform);
        editingScene.addGameObject(obj);

        return obj;
    }

    public void deleteSelected() {
        if (selectedObject != null && editingScene != null) {
            editingScene.removeGameObject(selectedObject);
            selectedObject = null;
        }
    }

    public void selectObject(GameObject obj) {
        this.selectedObject = obj;
        this.selectedObjects.clear();
        this.selectedObjects.add(obj);
    }

    public void selectObjectAdditional(GameObject obj) {
        if (!selectedObjects.contains(obj)) {
            selectedObjects.add(obj);
        }
        selectedObject = obj;
    }

    public void startDrag(float mouseX, float mouseY) {
        if (selectedObject != null) {
            Transform transform = selectedObject.getComponent(Transform.class);
            if (transform != null) {
                dragOffsetX = mouseX - transform.getX();
                dragOffsetY = mouseY - transform.getY();
                isDragging = true;
            }
        }
    }

    public void drag(float mouseX, float mouseY) {
        if (isDragging && selectedObject != null) {
            Transform transform = selectedObject.getComponent(Transform.class);
            if (transform != null) {
                float newX = grid.snapPosition(mouseX - dragOffsetX);
                float newY = grid.snapPosition(mouseY - dragOffsetY);
                transform.setPosition(newX, newY);
            }
        }
    }

    public void endDrag() {
        isDragging = false;
    }

    public void registerPrefab(String name, GameObject prefabTemplate) {
        prefabTemplates.put(name, prefabTemplate);
    }

    public Scene getEditingScene() { return editingScene; }
    public GameObject getSelectedObject() { return selectedObject; }
    public List<GameObject> getSelectedObjects() { return new ArrayList<>(selectedObjects); }
    public EditorGrid getGrid() { return grid; }
    public boolean isDragging() { return isDragging; }
    public Collection<String> getAvailablePrefabs() { return prefabTemplates.keySet(); }
}

