package com.gameengine.render;

public class Camera2D {
    private float x;
    private float y;
    private float width;
    private float height;
    private float zoom = 1.0f;

    public Camera2D(float width, float height) {
        this.width = width;
        this.height = height;
        this.x = 0;
        this.y = 0;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
    public float getZoom() { return zoom; }

    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
    public void setPosition(float x, float y) { this.x = x; this.y = y; }

    public void zoom(float amount) {
        this.zoom = Math.max(0.1f, zoom + amount);
    }

    public void setZoom(float zoom) {
        this.zoom = Math.max(0.1f, zoom);
    }

    public void move(float dx, float dy) {
        this.x += dx;
        this.y += dy;
    }

    public void followTarget(float targetX, float targetY) {
        float centerX = width / 2;
        float centerY = height / 2;
        setPosition(targetX - centerX, targetY - centerY);
    }

    @Override
    public String toString() {
        return String.format("Camera(%.0f, %.0f) Zoom: %.2f", x, y, zoom);
    }
}

