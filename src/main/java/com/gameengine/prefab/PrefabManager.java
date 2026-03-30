package com.gameengine.prefab;

import com.gameengine.core.GameObject;
import com.gameengine.core.Component;
import com.gameengine.core.components.Transform;
import java.util.*;

class Prefab {
    private String name;
    private List<ComponentData> components;
    private Map<String, Object> metadata;

    public Prefab(String name) {
        this.name = name;
        this.components = new ArrayList<>();
        this.metadata = new HashMap<>();
    }

    public static Prefab createFromGameObject(GameObject gameObject, String prefabName) {
        Prefab prefab = new Prefab(prefabName);

        java.util.Collection<Component> comps = gameObject.getAllComponents();
        for (Component comp : comps) {
            ComponentData data = new ComponentData(
                comp.getComponentType(),
                comp.serialize()
            );
            prefab.components.add(data);
        }

        prefab.metadata.put("objectName", gameObject.getName());
        prefab.metadata.put("createdAt", System.currentTimeMillis());

        return prefab;
    }

    public GameObject instantiate() {
        GameObject newObject = new GameObject((String) metadata.get("objectName"));

        for (ComponentData data : components) {

        }

        return newObject;
    }

    public String getName() { return name; }
    public List<ComponentData> getComponents() { return components; }
    public Map<String, Object> getMetadata() { return metadata; }
}

class ComponentData {
    private String componentType;
    private Map<String, Object> properties;

    public ComponentData(String type, Map<String, Object> properties) {
        this.componentType = type;
        this.properties = properties;
    }

    public String getComponentType() { return componentType; }
    public Map<String, Object> getProperties() { return properties; }
}

public class PrefabManager {
    private static PrefabManager instance;
    private Map<String, Prefab> prefabLibrary;

    private PrefabManager() {
        this.prefabLibrary = new HashMap<>();
    }

    public static PrefabManager getInstance() {
        if (instance == null) {
            instance = new PrefabManager();
        }
        return instance;
    }

    public void register(Prefab prefab) {
        prefabLibrary.put(prefab.getName(), prefab);
    }

    public GameObject instantiate(String prefabName) {
        Prefab prefab = prefabLibrary.get(prefabName);
        if (prefab != null) {
            return prefab.instantiate();
        }
        return null;
    }

    public Prefab getPrefab(String name) {
        return prefabLibrary.get(name);
    }

    public void savePrefab(String name, GameObject gameObject) {
        Prefab prefab = Prefab.createFromGameObject(gameObject, name);
        register(prefab);
    }

    public Collection<String> getAvailablePrefabs() {
        return prefabLibrary.keySet();
    }

    public int getPrefabCount() {
        return prefabLibrary.size();
    }
}

