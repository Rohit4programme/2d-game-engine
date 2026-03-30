package com.gameengine.physics.components;

import com.gameengine.core.Component;
import com.gameengine.core.GameObject;

public abstract class Collider2D extends Component {
    protected boolean isTrigger = false;
    protected boolean enabled = true;

    public Collider2D(GameObject gameObject) {
        super(gameObject);
    }

    public boolean isTrigger() { return isTrigger; }
    public void setTrigger(boolean trigger) { this.isTrigger = trigger; }

    public abstract boolean intersectsWith(Collider2D other);

    public abstract float[] getBounds();

    @Override
    public abstract String getComponentType();

    @Override
    public abstract java.util.Map<String, Object> serialize();
}

