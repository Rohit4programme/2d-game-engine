package com.gameengine.persistence;

import com.gameengine.core.GameObject;
import com.gameengine.core.Component;
import com.gameengine.core.Scene;
import com.gameengine.core.components.Transform;
import java.util.*;

public class LevelSerializer {

    public static class SerializedGameObject {
        public String id;
        public String name;
        public boolean active;
        public float x, y;
        public Map<String, Map<String, Object>> components;

        public SerializedGameObject(GameObject gameObject) {
            this.id = gameObject.getId().toString();
            this.name = gameObject.getName();
            this.active = gameObject.isActive();

            Transform transform = gameObject.getComponent(Transform.class);
            if (transform != null) {
                this.x = transform.getX();
                this.y = transform.getY();
            }

            this.components = new HashMap<>();
            for (Component comp : gameObject.getAllComponents()) {
                Map<String, Object> compData = comp.serialize();
                components.put(comp.getComponentType(), compData);
            }
        }
    }

    public static class SerializedLevel {
        public String levelName;
        public long timestamp;
        public List<SerializedGameObject> gameObjects;
        public String metadata;

        public SerializedLevel(String levelName) {
            this.levelName = levelName;
            this.timestamp = System.currentTimeMillis();
            this.gameObjects = new ArrayList<>();
        }

        public void addGameObject(GameObject gameObject) {
            gameObjects.add(new SerializedGameObject(gameObject));
        }
    }

    public static String serializeScene(Scene scene, String levelName) {
        SerializedLevel level = new SerializedLevel(levelName);

        for (GameObject gameObject : scene.getAllGameObjects()) {
            level.addGameObject(gameObject);
        }

        return toJsonString(level);
    }

    public static Scene deserializeScene(String jsonData) {
        Scene scene = new Scene("Deserialized Scene");

        return scene;
    }

    private static String toJsonString(SerializedLevel level) {
        StringBuilder json = new StringBuilder("{");
        json.append("\"levelName\":\"").append(level.levelName).append("\",");
        json.append("\"timestamp\":").append(level.timestamp).append(",");
        json.append("\"objectCount\":").append(level.gameObjects.size());
        json.append("}");
        return json.toString();
    }
}

