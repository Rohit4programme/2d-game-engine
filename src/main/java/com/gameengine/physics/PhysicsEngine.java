package com.gameengine.physics;

import com.gameengine.core.GameObject;
import com.gameengine.core.Scene;
import com.gameengine.physics.components.Collider2D;
import java.util.*;

public class PhysicsEngine {
    private final List<CollisionPair> activeCollisions = new ArrayList<>();

    public void update(Scene scene, float deltaTime) {
        if (scene == null) return;

        List<GameObject> allObjects = scene.getAllGameObjects();

        for (int i = 0; i < allObjects.size(); i++) {
            Collider2D colliderA = allObjects.get(i).getComponent(Collider2D.class);
            if (colliderA == null) continue;

            for (int j = i + 1; j < allObjects.size(); j++) {
                Collider2D colliderB = allObjects.get(j).getComponent(Collider2D.class);
                if (colliderB == null) continue;

                if (colliderA.intersectsWith(colliderB)) {
                    CollisionPair pair = new CollisionPair(allObjects.get(i), allObjects.get(j));

                    if (!containsPair(pair)) {
                        activeCollisions.add(pair);

                        fireCollisionEvent(allObjects.get(i), allObjects.get(j), CollisionEvent.ENTER);
                        fireCollisionEvent(allObjects.get(j), allObjects.get(i), CollisionEvent.ENTER);
                    }
                }
            }
        }

        for (int i = activeCollisions.size() - 1; i >= 0; i--) {
            CollisionPair pair = activeCollisions.get(i);
            if (!pair.objectA.isActive() || !pair.objectB.isActive() ||
                !hasCollisionCheck(pair.objectA, pair.objectB)) {

                fireCollisionEvent(pair.objectA, pair.objectB, CollisionEvent.EXIT);
                fireCollisionEvent(pair.objectB, pair.objectA, CollisionEvent.EXIT);
                activeCollisions.remove(i);
            }
        }
    }

    private boolean containsPair(CollisionPair pair) {
        for (CollisionPair active : activeCollisions) {
            if ((active.objectA == pair.objectA && active.objectB == pair.objectB) ||
                (active.objectA == pair.objectB && active.objectB == pair.objectA)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasCollisionCheck(GameObject a, GameObject b) {
        Collider2D colliderA = a.getComponent(Collider2D.class);
        Collider2D colliderB = b.getComponent(Collider2D.class);
        return colliderA != null && colliderB != null && colliderA.intersectsWith(colliderB);
    }

    private void fireCollisionEvent(GameObject obj, GameObject other, CollisionEvent event) {

    }

    public List<GameObject> getCollisionsForObject(GameObject obj) {
        List<GameObject> collisions = new ArrayList<>();
        for (CollisionPair pair : activeCollisions) {
            if (pair.objectA == obj) {
                collisions.add(pair.objectB);
            } else if (pair.objectB == obj) {
                collisions.add(pair.objectA);
            }
        }
        return collisions;
    }

    private static class CollisionPair {
        GameObject objectA;
        GameObject objectB;

        CollisionPair(GameObject a, GameObject b) {
            this.objectA = a;
            this.objectB = b;
        }
    }

    public enum CollisionEvent {
        ENTER, STAY, EXIT
    }
}

