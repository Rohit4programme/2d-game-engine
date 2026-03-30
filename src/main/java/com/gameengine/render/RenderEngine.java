package com.gameengine.render;

import com.gameengine.core.*;
import com.gameengine.core.components.Transform;
import com.gameengine.render.components.SpriteRenderer;
import javafx.scene.paint.Color;
import java.util.*;

public class RenderEngine {
    private RenderCanvas canvas;
    private Camera2D camera;
    private float fps = 0;
    private long lastFrameTime = System.currentTimeMillis();

    public RenderEngine(RenderCanvas canvas) {
        this.canvas = canvas;
        this.camera = new Camera2D(800, 600);
    }

    public RenderCanvas getCanvas() {
        return canvas;
    }

    public Camera2D getCamera() {
        return camera;
    }

    public float getFPS() {
        return fps;
    }

    public void render(Scene scene) {
        if (scene == null) return;

        canvas.clear();

        List<GameObject> allObjects = scene.getAllGameObjects();
        allObjects.sort((a, b) -> {
            Transform tA = a.getComponent(Transform.class);
            Transform tB = b.getComponent(Transform.class);
            float zA = tA != null ? tA.getZ() : 0;
            float zB = tB != null ? tB.getZ() : 0;
            return Float.compare(zA, zB);
        });

        for (GameObject gameObject : allObjects) {
            if (!gameObject.isActive()) continue;

            SpriteRenderer spriteRenderer = gameObject.getComponent(SpriteRenderer.class);
            Transform transform = gameObject.getComponent(Transform.class);

            if (spriteRenderer != null && transform != null && spriteRenderer.isEnabled()) {
                renderGameObject(gameObject, spriteRenderer, transform);
            }
        }

        canvas.render();

        updateFPS();
    }

    private void renderGameObject(GameObject gameObject, SpriteRenderer renderer, Transform transform) {
        Sprite sprite = renderer.getSprite();
        if (sprite == null) return;

        float screenX = transform.getX() - camera.getX();
        float screenY = transform.getY() - camera.getY();
        float spriteWidth = sprite.getWidth() * transform.getScaleX();
        float spriteHeight = sprite.getHeight() * transform.getScaleY();

        canvas.drawSprite(
            sprite.getImage(),
            screenX,
            screenY,
            spriteWidth,
            spriteHeight,
            transform.getRotation(),
            renderer.getTintColor(),
            renderer.getOpacity(),
            renderer.isFlipX(),
            renderer.isFlipY()
        );

        canvas.drawText(
            gameObject.getName(),
            screenX + spriteWidth / 2 - gameObject.getName().length() * 2,
            screenY - 5,
            Color.BLACK,
            12
        );
    }

    private void updateFPS() {
        long currentTime = System.currentTimeMillis();
        long deltaTime = currentTime - lastFrameTime;
        if (deltaTime > 0) {
            fps = 1000.0f / deltaTime;
        }
        lastFrameTime = currentTime;
    }

    public void drawGrid(int gridSize, boolean showGrid) {
        if (!showGrid) return;
        canvas.drawGrid(gridSize, camera);
    }

    public void drawSelectionBox(GameObject gameObject, float lineWidth) {
        Transform transform = gameObject.getComponent(Transform.class);
        SpriteRenderer renderer = gameObject.getComponent(SpriteRenderer.class);

        if (transform != null && renderer != null && renderer.getSprite() != null) {
            Sprite sprite = renderer.getSprite();
            float screenX = transform.getX() - camera.getX();
            float screenY = transform.getY() - camera.getY();
            float width = sprite.getWidth() * transform.getScaleX();
            float height = sprite.getHeight() * transform.getScaleY();

            canvas.drawRectangle(screenX, screenY, width, height, lineWidth, Color.CYAN, false);

            canvas.drawText(
                "[Selected] " + gameObject.getName(),
                screenX,
                screenY - 10,
                Color.CYAN,
                11
            );
        }
    }
}

