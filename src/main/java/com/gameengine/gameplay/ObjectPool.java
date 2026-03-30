package com.gameengine.gameplay;

import java.util.*;
import java.util.function.Supplier;

public class ObjectPool<T> {

    private Queue<T> availableObjects;
    private Set<T> activeObjects;
    private Supplier<T> objectFactory;
    private int poolSize;

    public ObjectPool(Supplier<T> factory, int initialSize) {
        this.objectFactory = factory;
        this.poolSize = initialSize;
        this.availableObjects = new LinkedList<>();
        this.activeObjects = new HashSet<>();

        for (int i = 0; i < initialSize; i++) {
            availableObjects.offer(factory.get());
        }
    }

    public T acquire() {
        T object;

        if (availableObjects.isEmpty()) {
            object = objectFactory.get();
        } else {
            object = availableObjects.poll();
        }

        activeObjects.add(object);
        return object;
    }

    public void release(T object) {
        if (activeObjects.remove(object)) {
            availableObjects.offer(object);
        }
    }

    public void reset() {
        availableObjects.clear();
        activeObjects.clear();

        for (int i = 0; i < poolSize; i++) {
            availableObjects.offer(objectFactory.get());
        }
    }

    public int getAvailableCount() { return availableObjects.size(); }
    public int getActiveCount() { return activeObjects.size(); }
    public int getTotalCount() { return getAvailableCount() + getActiveCount(); }

    public void releaseAll() {
        List<T> toRelease = new ArrayList<>(activeObjects);
        for (T obj : toRelease) {
            release(obj);
        }
    }
}

