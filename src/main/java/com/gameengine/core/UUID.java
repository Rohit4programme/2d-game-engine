package com.gameengine.core;

import java.util.*;

public class UUID {
    private final String id;

    public UUID() {
        this.id = java.util.UUID.randomUUID().toString();
    }

    public UUID(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UUID uuid = (UUID) o;
        return Objects.equals(id, uuid.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

