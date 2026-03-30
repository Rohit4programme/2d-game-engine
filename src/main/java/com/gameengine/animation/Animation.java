package com.gameengine.animation;

import java.util.*;

public class Animation {
    private String name;
    private List<String> frames;
    private float frameRate;
    private boolean isLooping;
    private int currentFrame = 0;
    private float elapsedTime = 0;
    private boolean isPlaying = false;

    public Animation(String name, float frameRate) {
        this.name = name;
        this.frameRate = frameRate;
        this.frames = new ArrayList<>();
        this.isLooping = true;
    }

    public void addFrame(String frameName) {
        frames.add(frameName);
    }

    public void play() {
        isPlaying = true;
        currentFrame = 0;
        elapsedTime = 0;
    }

    public void stop() {
        isPlaying = false;
    }

    public void update(float deltaTime) {
        if (!isPlaying || frames.isEmpty()) return;

        elapsedTime += deltaTime;
        float frameDuration = 1.0f / frameRate;

        if (elapsedTime >= frameDuration) {
            elapsedTime = 0;
            currentFrame++;

            if (currentFrame >= frames.size()) {
                if (isLooping) {
                    currentFrame = 0;
                } else {
                    isPlaying = false;
                    currentFrame = frames.size() - 1;
                }
            }
        }
    }

    public String getCurrentFrame() {
        return frames.isEmpty() ? "" : frames.get(currentFrame);
    }

    public String getName() { return name; }
    public boolean isPlaying() { return isPlaying; }
    public int getCurrentFrameIndex() { return currentFrame; }
    public void setLooping(boolean loop) { this.isLooping = loop; }
    public int getFrameCount() { return frames.size(); }
}

