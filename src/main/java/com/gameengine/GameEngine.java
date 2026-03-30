package com.gameengine;

import com.gameengine.assets.AssetManager;
import com.gameengine.core.Scene;
import com.gameengine.input.InputManager;
import com.gameengine.physics.PhysicsEngine;
import com.gameengine.render.RenderCanvas;
import com.gameengine.render.RenderEngine;

public class GameEngine {
    private Scene currentScene;
    private RenderEngine renderEngine;
    private PhysicsEngine physicsEngine;
    private InputManager inputManager;
    private AssetManager assetManager;

    private boolean isRunning = false;
    private boolean isPaused = false;
    private float deltaTime = 0.016f;
    private long lastFrameTime = System.currentTimeMillis();

    public GameEngine(RenderCanvas canvas, String assetPath) {
        this.renderEngine = new RenderEngine(canvas);
        this.physicsEngine = new PhysicsEngine();
        this.inputManager = new InputManager();
        this.assetManager = new AssetManager(assetPath);
    }

    public Scene getCurrentScene() { return currentScene; }

    public void setScene(Scene scene) {
        if (currentScene != null) {
            currentScene.destroy();
        }
        this.currentScene = scene;
        if (currentScene != null && isRunning) {
            currentScene.start();
        }
    }

    public RenderEngine getRenderEngine() { return renderEngine; }
    public PhysicsEngine getPhysicsEngine() { return physicsEngine; }
    public InputManager getInputManager() { return inputManager; }
    public AssetManager getAssetManager() { return assetManager; }

    public boolean isRunning() { return isRunning; }
    public boolean isPaused() { return isPaused; }

    public void start() {
        isRunning = true;
        if (currentScene != null) {
            currentScene.start();
        }
    }

    public void stop() {
        isRunning = false;
        if (currentScene != null) {
            currentScene.destroy();
        }
    }

    public void pause() {
        isPaused = true;
    }

    public void resume() {
        isPaused = false;
    }

    public void update() {
        if (!isRunning || currentScene == null) return;

        inputManager.update();

        if (!isPaused) {

            currentScene.update(deltaTime);

            physicsEngine.update(currentScene, deltaTime);

            updateDeltaTime();
        }

        renderEngine.render(currentScene);
    }

    private void updateDeltaTime() {
        long currentTime = System.currentTimeMillis();
        deltaTime = (currentTime - lastFrameTime) / 1000.0f;

        deltaTime = Math.min(deltaTime, 0.05f);
        lastFrameTime = currentTime;
    }

    public float getDeltaTime() {
        return deltaTime;
    }

    public float getFPS() {
        return renderEngine.getFPS();
    }

    public void shutdown() {
        stop();
        assetManager.unloadAll();
    }
}

