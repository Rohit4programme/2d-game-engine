package com.gameengine.events;

public class CollisionEvent extends GameEvent {
    private Object other;

    public CollisionEvent(Object source, Object other) {
        super(source);
        this.other = other;
    }

    public Object getOther() { return other; }
}

