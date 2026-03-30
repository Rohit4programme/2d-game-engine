package com.gameengine.physics;

import com.gameengine.core.GameObject;

public class PhysicsConstraint {

    public enum ConstraintType {
        DISTANCE, SPRING, FIXED, HINGE, PRISMATIC, WHEEL
    }

    public static class Constraint {
        public ConstraintType type;
        public GameObject bodyA;
        public GameObject bodyB;
        public float restLength;
        public float stiffness;
        public float damping;
        public boolean enabled;

        public Constraint(ConstraintType type, GameObject a, GameObject b) {
            this.type = type;
            this.bodyA = a;
            this.bodyB = b;
            this.enabled = true;
            this.stiffness = 0.5f;
            this.damping = 0.1f;
        }
    }

    private Constraint constraint;
    private float forceAccumulated;

    public PhysicsConstraint(Constraint constraint) {
        this.constraint = constraint;
        this.forceAccumulated = 0;
    }

    public void solve(float deltaTime) {
        if (!constraint.enabled || constraint.bodyA == null || constraint.bodyB == null) {
            return;
        }

        switch (constraint.type) {
            case DISTANCE:
                solveDistance();
                break;
            case SPRING:
                solveSpring(deltaTime);
                break;
            case FIXED:
                solveFixed();
                break;
            default:
                break;
        }
    }

    private void solveDistance() {

    }

    private void solveSpring(float deltaTime) {

        forceAccumulated = forceAccumulated * (1.0f - constraint.damping * deltaTime);
    }

    private void solveFixed() {

    }

    public Constraint getConstraint() { return constraint; }
    public void setEnabled(boolean enabled) { constraint.enabled = enabled; }
    public void setStiffness(float stiffness) { constraint.stiffness = stiffness; }
    public void setDamping(float damping) { constraint.damping = damping; }
}

