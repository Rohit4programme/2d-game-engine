package com.gameengine.render;

import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;

public class AdvancedCamera {
    private float x, y;
    private float zoom;
    private GameObject target;
    private float smoothDamping;
    private float velocity;
    private float targetZoom;
    private float minZoom, maxZoom;
    private float minX, maxX, minY, maxY;
    private boolean useBounds;

    public AdvancedCamera(float x, float y) {
        this.x = x;
        this.y = y;
        this.zoom = 1.0f;
        this.targetZoom = 1.0f;
        this.smoothDamping = 0.1f;
        this.velocity = 0;
        this.minZoom = 0.5f;
        this.maxZoom = 3.0f;
        this.useBounds = false;
    }

    public void follow(GameObject target) {
        this.target = target;
    }

    public void update(float deltaTime) {
        if (target != null) {
            Transform targetTransform = target.getComponent(Transform.class);
            if (targetTransform != null) {

                float targetX = targetTransform.getX();
                float targetY = targetTransform.getY();

                x = lerp(x, targetX, smoothDamping);
                y = lerp(y, targetY, smoothDamping);

                if (useBounds) {
                    x = Math.max(minX, Math.min(maxX, x));
                    y = Math.max(minY, Math.min(maxY, y));
                }
            }
        }

        zoom = lerp(zoom, targetZoom, smoothDamping * 0.5f);
        zoom = Math.max(minZoom, Math.min(maxZoom, zoom));
    }

    private float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void setZoom(float zoom) {
        this.targetZoom = zoom;
    }

    public void setSmoothDamping(float damping) {
        this.smoothDamping = damping;
    }

    public void setBounds(float minX, float maxX, float minY, float maxY) {
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
        this.useBounds = true;
    }

    public void disableBounds() {
        this.useBounds = false;
    }

    public void shake(float intensity, float duration) {

        x += (float)(Math.random() - 0.5f) * intensity;
        y += (float)(Math.random() - 0.5f) * intensity;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getZoom() { return zoom; }
    public GameObject getTarget() { return target; }
    public boolean isBoundEnabled() { return useBounds; }
}

