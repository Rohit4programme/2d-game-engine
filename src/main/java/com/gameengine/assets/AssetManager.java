package com.gameengine.assets;

import com.gameengine.render.Sprite;
import javafx.scene.image.Image;
import java.io.File;
import java.util.*;

public class AssetManager {
    private final Map<String, Sprite> sprites = new HashMap<>();
    private final Map<String, Image> images = new HashMap<>();
    private final String assetPath;

    public AssetManager(String assetPath) {
        this.assetPath = assetPath;
        loadDefaultAssets();
    }

    public Sprite loadSprite(String filePath) {
        if (sprites.containsKey(filePath)) {
            return sprites.get(filePath);
        }

        String fullPath = assetPath + File.separator + filePath;
        File file = new File(fullPath);

        if (!file.exists()) {
            System.err.println("Sprite file not found: " + fullPath);
            return createPlaceholderSprite();
        }

        try {
            Image image = new Image(file.toURI().toString());
            Sprite sprite = new Sprite(filePath, image);
            sprites.put(filePath, sprite);
            return sprite;
        } catch (Exception e) {
            System.err.println("Failed to load sprite: " + filePath);
            e.printStackTrace();
            return createPlaceholderSprite();
        }
    }

    public Sprite getSprite(String filePath) {
        return sprites.get(filePath);
    }

    public Collection<Sprite> getAllSprites() {
        return new ArrayList<>(sprites.values());
    }

    public void unloadSprite(String filePath) {
        sprites.remove(filePath);
        images.remove(filePath);
    }

    public void unloadAll() {
        sprites.clear();
        images.clear();
    }

    private Sprite createPlaceholderSprite() {

        Image placeholder = new Image(createPlaceholderImageData(), 64, 64, false, true);
        return new Sprite("placeholder", placeholder);
    }

    private String createPlaceholderImageData() {
        return "data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='64' height='64'%3E%3Crect fill='%23ccc' width='64' height='64'/%3E%3C/svg%3E";
    }

    private void loadDefaultAssets() {

    }

    public List<String> scanAvailableSprites() {
        List<String> available = new ArrayList<>();
        File assetsDir = new File(assetPath);

        if (!assetsDir.exists() || !assetsDir.isDirectory()) {
            return available;
        }

        File[] files = assetsDir.listFiles((dir, name) ->
            name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg"));

        if (files != null) {
            for (File file : files) {
                available.add(file.getName());
            }
        }

        return available;
    }
}

