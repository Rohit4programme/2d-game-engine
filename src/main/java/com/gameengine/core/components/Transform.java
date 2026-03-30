package com.gameengine.core.components;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;

public class Transform extends Component {
    private float x;
    private float y;
    private float rotation;
    private float scaleX = 1.0f;
    private float scaleY = 1.0f;
    private float z = 0.0f;

    public Transform(GameObject gameObject) {
        super(gameObject);
        this.x = 0;
        this.y = 0;
        this.rotation = 0;
    }

    public Transform(GameObject gameObject, float x, float y) {
        super(gameObject);
        this.x = x;
        this.y = y;
        this.rotation = 0;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
    public void setPosition(float x, float y) { this.x = x; this.y = y; }

    public float getRotation() { return rotation; }
    public void setRotation(float rotation) { this.rotation = rotation; }

    public float getScaleX() { return scaleX; }
    public float getScaleY() { return scaleY; }
    public void setScaleX(float scale) { this.scaleX = scale; }
    public void setScaleY(float scale) { this.scaleY = scale; }
    public void setScale(float x, float y) { this.scaleX = x; this.scaleY = y; }
    public void setScale(float scale) { this.scaleX = scale; this.scaleY = scale; }

    public float getZ() { return z; }
    public void setZ(float z) { this.z = z; }

    @Override
    public String getComponentType() {
        return "Transform";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("x", x);
        data.put("y", y);
        data.put("rotation", rotation);
        data.put("scaleX", scaleX);
        data.put("scaleY", scaleY);
        data.put("z", z);
        return data;
    }
}

