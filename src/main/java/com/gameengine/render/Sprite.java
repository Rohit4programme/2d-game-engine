package com.gameengine.render;

public class Sprite {
    private final String filePath;
    private final float width;
    private final float height;

    public Sprite(String filePath, float width, float height) {
        this.filePath = filePath;
        this.width = width;
        this.height = height;
    }

    public String getFilePath() {
        return filePath;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return filePath + " (" + (int)width + "x" + (int)height + ")";
    }
}

