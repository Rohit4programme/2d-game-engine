package com.gameengine.physics.components;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;

public class Rigidbody2D extends Component {
    private float velocityX = 0;
    private float velocityY = 0;
    private float mass = 1.0f;
    private float drag = 0.1f;
    private float gravityScale = 1.0f;
    private boolean useGravity = true;
    private boolean isKinematic = false;
    private final float GRAVITY = 9.81f;

    public Rigidbody2D(GameObject gameObject) {
        super(gameObject);
    }

    public float getVelocityX() { return velocityX; }
    public float getVelocityY() { return velocityY; }
    public void setVelocityX(float vx) { this.velocityX = vx; }
    public void setVelocityY(float vy) { this.velocityY = vy; }
    public void setVelocity(float vx, float vy) { this.velocityX = vx; this.velocityY = vy; }

    public void addForce(float fx, float fy) {
        velocityX += fx / mass;
        velocityY += fy / mass;
    }

    public float getMass() { return mass; }
    public void setMass(float mass) { this.mass = Math.max(0.1f, mass); }

    public float getDrag() { return drag; }
    public void setDrag(float drag) { this.drag = Math.max(0, drag); }

    public float getGravityScale() { return gravityScale; }
    public void setGravityScale(float scale) { this.gravityScale = scale; }

    public boolean isUseGravity() { return useGravity; }
    public void setUseGravity(boolean useGravity) { this.useGravity = useGravity; }

    public boolean isKinematic() { return isKinematic; }
    public void setKinematic(boolean kinematic) { this.isKinematic = kinematic; }

    @Override
    public void onUpdate(float deltaTime) {
        if (isKinematic) return;

        Transform transform = gameObject.getComponent(Transform.class);
        if (transform == null) return;

        if (useGravity) {
            velocityY += GRAVITY * gravityScale * deltaTime;
        }

        velocityX *= (1 - drag * deltaTime);
        velocityY *= (1 - drag * deltaTime);

        transform.setPosition(
            transform.getX() + velocityX * deltaTime,
            transform.getY() + velocityY * deltaTime
        );
    }

    @Override
    public String getComponentType() {
        return "Rigidbody2D";
    }

    @Override
    public java.util.Map<String, Object> serialize() {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("velocityX", velocityX);
        data.put("velocityY", velocityY);
        data.put("mass", mass);
        data.put("drag", drag);
        data.put("gravityScale", gravityScale);
        data.put("useGravity", useGravity);
        data.put("isKinematic", isKinematic);
        return data;
    }
}

