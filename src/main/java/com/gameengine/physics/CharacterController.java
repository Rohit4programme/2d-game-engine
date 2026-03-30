package com.gameengine.physics;

import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;

public class CharacterController {

    private GameObject gameObject;
    private float moveSpeed;
    private float jumpForce;
    private float groundDrag;
    private float airDrag;
    private float gravityScale;
    private boolean isGrounded;
    private boolean canJump;
    private float velocityX;
    private float velocityY;
    private float maxFallSpeed;

    public CharacterController(GameObject gameObject) {
        this.gameObject = gameObject;
        this.moveSpeed = 5.0f;
        this.jumpForce = 10.0f;
        this.groundDrag = 0.1f;
        this.airDrag = 0.05f;
        this.gravityScale = 1.0f;
        this.isGrounded = false;
        this.canJump = true;
        this.velocityX = 0;
        this.velocityY = 0;
        this.maxFallSpeed = 20.0f;
    }

    public void update(float deltaTime) {

        velocityY += 9.8f * gravityScale * deltaTime;
        velocityY = Math.max(-maxFallSpeed, velocityY);

        float drag = isGrounded ? groundDrag : airDrag;
        velocityX *= (1.0f - drag * deltaTime);

        if (gameObject.hasComponent(Transform.class)) {
            Transform transform = gameObject.getComponent(Transform.class);
            transform.setX(transform.getX() + velocityX * deltaTime);
            transform.setY(transform.getY() + velocityY * deltaTime);
        }

        isGrounded = (gameObject.getComponent(Transform.class).getY() >= 0);
        if (isGrounded) {
            velocityY = 0;
            canJump = true;
        }
    }

    public void move(float direction) {
        velocityX = direction * moveSpeed;
    }

    public void jump() {
        if (isGrounded && canJump) {
            velocityY = -jumpForce;
            isGrounded = false;
            canJump = false;
        }
    }

    public void stopJump() {
        if (velocityY < 0) {
            velocityY *= 0.5f;
        }
    }

    public float getVelocityX() { return velocityX; }
    public float getVelocityY() { return velocityY; }
    public boolean isGrounded() { return isGrounded; }

    public void setMoveSpeed(float speed) { this.moveSpeed = speed; }
    public void setJumpForce(float force) { this.jumpForce = force; }
    public void setGravityScale(float scale) { this.gravityScale = scale; }
    public void setMaxFallSpeed(float speed) { this.maxFallSpeed = speed; }
}

