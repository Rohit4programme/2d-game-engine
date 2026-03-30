package com.gameengine.scene;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import com.gameengine.core.Scene;
import com.gameengine.core.UUID;
import com.gameengine.core.components.Transform;
import com.gameengine.physics.components.BoxCollider2D;
import com.gameengine.physics.components.CircleCollider2D;
import com.gameengine.physics.components.Rigidbody2D;
import com.gameengine.render.components.SpriteRenderer;
import com.google.gson.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SceneSerializer {
    private static final Logger logger = LoggerFactory.getLogger(SceneSerializer.class);
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void saveScene(Scene scene, String filePath) {
        try {
            JsonObject sceneJson = serializeScene(scene);
            try (FileWriter writer = new FileWriter(filePath)) {
                gson.toJson(sceneJson, writer);
            }
            logger.info("Scene saved: " + filePath);
        } catch (Exception e) {
            logger.error("Failed to save scene: " + filePath, e);
        }
    }

    public static Scene loadScene(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            JsonObject sceneJson = JsonParser.parseReader(reader).getAsJsonObject();
            Scene scene = deserializeScene(sceneJson);
            logger.info("Scene loaded: " + filePath);
            return scene;
        } catch (Exception e) {
            logger.error("Failed to load scene: " + filePath, e);
            return null;
        }
    }

    private static JsonObject serializeScene(Scene scene) {
        JsonObject sceneJson = new JsonObject();
        sceneJson.addProperty("id", scene.getId().toString());
        sceneJson.addProperty("name", scene.getName());

        JsonArray gameObjectsJson = new JsonArray();
        for (GameObject root : scene.getRootGameObjects()) {
            gameObjectsJson.add(serializeGameObject(root));
        }
        sceneJson.add("gameObjects", gameObjectsJson);

        return sceneJson;
    }

    private static JsonObject serializeGameObject(GameObject gameObject) {
        JsonObject objJson = new JsonObject();
        objJson.addProperty("id", gameObject.getId().toString());
        objJson.addProperty("name", gameObject.getName());
        objJson.addProperty("active", gameObject.isActive());

        JsonArray componentsJson = new JsonArray();
        for (Component component : gameObject.getAllComponents()) {
            JsonObject componentJson = new JsonObject();
            componentJson.addProperty("type", component.getComponentType());

            Map<String, Object> componentData = component.serialize();
            for (Map.Entry<String, Object> entry : componentData.entrySet()) {
                addPropertyToJson(componentJson, entry.getKey(), entry.getValue());
            }

            componentsJson.add(componentJson);
        }
        objJson.add("components", componentsJson);

        if (!gameObject.getChildren().isEmpty()) {
            JsonArray childrenJson = new JsonArray();
            for (GameObject child : gameObject.getChildren()) {
                childrenJson.add(serializeGameObject(child));
            }
            objJson.add("children", childrenJson);
        }

        return objJson;
    }

    private static void addPropertyToJson(JsonObject json, String key, Object value) {
        if (value instanceof String) {
            json.addProperty(key, (String) value);
        } else if (value instanceof Number) {
            json.addProperty(key, (Number) value);
        } else if (value instanceof Boolean) {
            json.addProperty(key, (Boolean) value);
        }
    }

    private static Scene deserializeScene(JsonObject sceneJson) {
        String id = sceneJson.get("id").getAsString();
        String name = sceneJson.get("name").getAsString();

        Scene scene = new Scene(name, new UUID(id));

        if (sceneJson.has("gameObjects")) {
            for (JsonElement element : sceneJson.getAsJsonArray("gameObjects")) {
                GameObject gameObject = deserializeGameObject(element.getAsJsonObject());
                scene.addGameObject(gameObject);
            }
        }

        return scene;
    }

    private static GameObject deserializeGameObject(JsonObject objJson) {
        String id = objJson.get("id").getAsString();
        String name = objJson.get("name").getAsString();
        boolean active = objJson.has("active") ? objJson.get("active").getAsBoolean() : true;

        GameObject gameObject = new GameObject(name, new UUID(id));
        gameObject.setActive(active);

        if (objJson.has("components")) {
            for (JsonElement element : objJson.getAsJsonArray("components")) {
                JsonObject componentJson = element.getAsJsonObject();
                String type = componentJson.get("type").getAsString();
                Component component = deserializeComponent(gameObject, type, componentJson);
                if (component != null) {
                    gameObject.addComponent(component);
                }
            }
        }

        if (objJson.has("children")) {
            for (JsonElement element : objJson.getAsJsonArray("children")) {
                GameObject child = deserializeGameObject(element.getAsJsonObject());
                gameObject.addChild(child);
            }
        }

        return gameObject;
    }

    private static Component deserializeComponent(GameObject gameObject, String type, JsonObject componentJson) {
        switch (type) {
            case "Transform":
                Transform transform = new Transform(gameObject);
                if (componentJson.has("x")) transform.setX(componentJson.get("x").getAsFloat());
                if (componentJson.has("y")) transform.setY(componentJson.get("y").getAsFloat());
                if (componentJson.has("rotation")) transform.setRotation(componentJson.get("rotation").getAsFloat());
                if (componentJson.has("scaleX")) transform.setScaleX(componentJson.get("scaleX").getAsFloat());
                if (componentJson.has("scaleY")) transform.setScaleY(componentJson.get("scaleY").getAsFloat());
                if (componentJson.has("z")) transform.setZ(componentJson.get("z").getAsFloat());
                return transform;

            case "SpriteRenderer":
                SpriteRenderer spriteRenderer = new SpriteRenderer(gameObject);
                if (componentJson.has("opacity")) spriteRenderer.setOpacity(componentJson.get("opacity").getAsFloat());
                if (componentJson.has("flipX")) spriteRenderer.setFlipX(componentJson.get("flipX").getAsBoolean());
                if (componentJson.has("flipY")) spriteRenderer.setFlipY(componentJson.get("flipY").getAsBoolean());
                return spriteRenderer;

            case "BoxCollider2D":
                BoxCollider2D boxCollider = new BoxCollider2D(gameObject);
                if (componentJson.has("offsetX")) boxCollider.setOffset(componentJson.get("offsetX").getAsFloat(), componentJson.get("offsetY").getAsFloat());
                if (componentJson.has("width")) boxCollider.setSize(componentJson.get("width").getAsFloat(), componentJson.get("height").getAsFloat());
                if (componentJson.has("isTrigger")) boxCollider.setTrigger(componentJson.get("isTrigger").getAsBoolean());
                return boxCollider;

            case "CircleCollider2D":
                CircleCollider2D circleCollider = new CircleCollider2D(gameObject);
                if (componentJson.has("offsetX")) circleCollider.setOffset(componentJson.get("offsetX").getAsFloat(), componentJson.get("offsetY").getAsFloat());
                if (componentJson.has("radius")) circleCollider.setRadius(componentJson.get("radius").getAsFloat());
                if (componentJson.has("isTrigger")) circleCollider.setTrigger(componentJson.get("isTrigger").getAsBoolean());
                return circleCollider;

            case "Rigidbody2D":
                Rigidbody2D rigidbody = new Rigidbody2D(gameObject);
                if (componentJson.has("mass")) rigidbody.setMass(componentJson.get("mass").getAsFloat());
                if (componentJson.has("drag")) rigidbody.setDrag(componentJson.get("drag").getAsFloat());
                if (componentJson.has("gravityScale")) rigidbody.setGravityScale(componentJson.get("gravityScale").getAsFloat());
                if (componentJson.has("useGravity")) rigidbody.setUseGravity(componentJson.get("useGravity").getAsBoolean());
                if (componentJson.has("isKinematic")) rigidbody.setKinematic(componentJson.get("isKinematic").getAsBoolean());
                return rigidbody;

            default:
                logger.warn("Unknown component type: " + type);
                return null;
        }
    }
}

