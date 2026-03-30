package com.gameengine.physics.components;

import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;

public class CircleCollider2D extends Collider2D {
    private float offsetX = 0;
    private float offsetY = 0;
    private float radius = 32;

    public CircleCollider2D(GameObject gameObject) {
        super(gameObject);
    }

    public float getOffsetX() { return offsetX; }
    public float getOffsetY() { return offsetY; }
    public float getRadius() { return radius; }

    public void setOffset(float x, float y) {
        this.offsetX = x;
        this.offsetY = y;
    }

    public void setRadius(float radius) {
        this.radius = Math.max(0, radius);
    }

    @Override
    public boolean intersectsWith(Collider2D other) {
        if (other instanceof CircleCollider2D) {
            return checkCircleCollision((CircleCollider2D) other);
        } else if (other instanceof BoxCollider2D) {
            return checkCircleBoxCollision((BoxCollider2D) other);
        }
        return false;
    }

    private boolean checkCircleCollision(CircleCollider2D other) {
        Transform myTransform = gameObject.getComponent(Transform.class);
        Transform otherTransform = other.gameObject.getComponent(Transform.class);

        if (myTransform == null || otherTransform == null) return false;

        float x1 = myTransform.getX() + offsetX;
        float y1 = myTransform.getY() + offsetY;
        float x2 = otherTransform.getX() + other.offsetX;
        float y2 = otherTransform.getY() + other.offsetY;

        float dx = x2 - x1;
        float dy = y2 - y1;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        return distance < (radius + other.radius);
    }

    private boolean checkCircleBoxCollision(BoxCollider2D box) {
        Transform myTransform = gameObject.getComponent(Transform.class);
        Transform boxTransform = box.getGameObject().getComponent(Transform.class);

        if (myTransform == null || boxTransform == null) return false;

        float circleX = myTransform.getX() + offsetX;
        float circleY = myTransform.getY() + offsetY;
        float boxX = boxTransform.getX() + box.getOffsetX();
        float boxY = boxTransform.getY() + box.getOffsetY();

        float closestX = Math.max(boxX, Math.min(circleX, boxX + box.getWidth()));
        float closestY = Math.max(boxY, Math.min(circleY, boxY + box.getHeight()));

        float dx = circleX - closestX;
        float dy = circleY - closestY;

        return (dx * dx + dy * dy) < (radius * radius);
    }

    @Override
    public float[] getBounds() {
        Transform transform = gameObject.getComponent(Transform.class);
        if (transform == null) return new float[]{0, 0, radius * 2, radius * 2};

        return new float[]{
            transform.getX() + offsetX - radius,
            transform.getY() + offsetY - radius,
            radius * 2,
            radius * 2
        };
    }

    @Override
    public String getComponentType() {
        return "CircleCollider2D";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("offsetX", offsetX);
        data.put("offsetY", offsetY);
        data.put("radius", radius);
        data.put("isTrigger", isTrigger);
        return data;
    }
}

