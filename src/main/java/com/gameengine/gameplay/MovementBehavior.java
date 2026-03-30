package com.gameengine.gameplay;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;
import com.gameengine.core.components.Transform;
import java.util.*;

public class MovementBehavior extends Component {
    private float speed;
    private float directionX;
    private float directionY;
    private float boundsX;
    private float boundsY;

    public MovementBehavior(GameObject gameObject, float speedX, float speedY, float boundsX, float boundsY) {
        super(gameObject);
        this.speed = 1.0f;
        this.directionX = speedX;
        this.directionY = speedY;
        this.boundsX = boundsX;
        this.boundsY = boundsY;
    }

    @Override
    public void onUpdate(float deltaTime) {
        Transform transform = gameObject.getComponent(Transform.class);
        if (transform == null) return;

        float x = transform.getX() + (directionX * speed);
        float y = transform.getY() + (directionY * speed);

        if (boundsX > 0) {
            if (x < 0 || x > boundsX) {
                directionX *= -1;
            }
        }

        if (boundsY > 0) {
            if (y < 0 || y > boundsY) {
                directionY *= -1;
            }
        }

        x = Math.max(0, Math.min(x, boundsX > 0 ? boundsX : Float.MAX_VALUE));
        y = Math.max(0, Math.min(y, boundsY > 0 ? boundsY : Float.MAX_VALUE));

        transform.setX(x);
        transform.setY(y);
    }

    @Override
    public Map<String, Object> serialize() {
        Map<String, Object> data = new HashMap<>();
        data.put("speed", speed);
        data.put("directionX", directionX);
        data.put("directionY", directionY);
        data.put("boundsX", boundsX);
        data.put("boundsY", boundsY);
        return data;
    }

    @Override
    public String getComponentType() {
        return "MovementBehavior";
    }

    public void setSpeed(float speed) { this.speed = speed; }
    public void setDirection(float dirX, float dirY) { this.directionX = dirX; this.directionY = dirY; }
    public float getSpeed() { return speed; }
}
