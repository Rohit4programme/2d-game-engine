package com.gameengine.physics.components;

import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;

public class BoxCollider2D extends Collider2D {
    private float offsetX = 0;
    private float offsetY = 0;
    private float width = 64;
    private float height = 64;

    public BoxCollider2D(GameObject gameObject) {
        super(gameObject);
    }

    public float getOffsetX() { return offsetX; }
    public float getOffsetY() { return offsetY; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }

    public void setOffset(float x, float y) {
        this.offsetX = x;
        this.offsetY = y;
    }

    public void setSize(float width, float height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean intersectsWith(Collider2D other) {
        if (other instanceof BoxCollider2D) {
            return checkBoxCollision((BoxCollider2D) other);
        } else if (other instanceof CircleCollider2D) {
            return checkBoxCircleCollision((CircleCollider2D) other);
        }
        return false;
    }

    private boolean checkBoxCollision(BoxCollider2D other) {
        Transform myTransform = gameObject.getComponent(Transform.class);
        Transform otherTransform = other.gameObject.getComponent(Transform.class);

        if (myTransform == null || otherTransform == null) return false;

        float x1 = myTransform.getX() + offsetX;
        float y1 = myTransform.getY() + offsetY;
        float x2 = otherTransform.getX() + other.offsetX;
        float y2 = otherTransform.getY() + other.offsetY;

        return x1 < x2 + other.width &&
               x1 + width > x2 &&
               y1 < y2 + other.height &&
               y1 + height > y2;
    }

    private boolean checkBoxCircleCollision(CircleCollider2D circle) {
        Transform myTransform = gameObject.getComponent(Transform.class);
        Transform circleTransform = circle.getGameObject().getComponent(Transform.class);

        if (myTransform == null || circleTransform == null) return false;

        float boxX = myTransform.getX() + offsetX;
        float boxY = myTransform.getY() + offsetY;
        float circleX = circleTransform.getX() + circle.getOffsetX();
        float circleY = circleTransform.getY() + circle.getOffsetY();

        float closestX = Math.max(boxX, Math.min(circleX, boxX + width));
        float closestY = Math.max(boxY, Math.min(circleY, boxY + height));

        float dx = circleX - closestX;
        float dy = circleY - closestY;

        return (dx * dx + dy * dy) < (circle.getRadius() * circle.getRadius());
    }

    @Override
    public float[] getBounds() {
        Transform transform = gameObject.getComponent(Transform.class);
        if (transform == null) return new float[]{0, 0, width, height};

        return new float[]{
            transform.getX() + offsetX,
            transform.getY() + offsetY,
            width,
            height
        };
    }

    @Override
    public String getComponentType() {
        return "BoxCollider2D";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("offsetX", offsetX);
        data.put("offsetY", offsetY);
        data.put("width", width);
        data.put("height", height);
        data.put("isTrigger", isTrigger);
        return data;
    }
}

