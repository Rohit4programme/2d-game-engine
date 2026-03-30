package com.gameengine.ai;

import java.util.*;

public class BehaviorTree {

    public enum NodeStatus { SUCCESS, FAILURE, RUNNING }

    public abstract static class BTNode {
        protected String name;

        public BTNode(String name) {
            this.name = name;
        }

        public abstract NodeStatus update(float deltaTime);
        public String getName() { return name; }
    }

    public static class SequenceNode extends BTNode {
        private List<BTNode> children = new ArrayList<>();
        private int currentIndex = 0;

        public SequenceNode(String name) {
            super(name);
        }

        public SequenceNode addChild(BTNode node) {
            children.add(node);
            return this;
        }

        @Override
        public NodeStatus update(float deltaTime) {
            if (currentIndex >= children.size()) {
                currentIndex = 0;
                return NodeStatus.SUCCESS;
            }

            BTNode child = children.get(currentIndex);
            NodeStatus status = child.update(deltaTime);

            if (status == NodeStatus.FAILURE) {
                currentIndex = 0;
                return NodeStatus.FAILURE;
            } else if (status == NodeStatus.SUCCESS) {
                currentIndex++;
                if (currentIndex >= children.size()) {
                    currentIndex = 0;
                    return NodeStatus.SUCCESS;
                }
                return NodeStatus.RUNNING;
            }
            return NodeStatus.RUNNING;
        }
    }

    public static class SelectorNode extends BTNode {
        private List<BTNode> children = new ArrayList<>();

        public SelectorNode(String name) {
            super(name);
        }

        public SelectorNode addChild(BTNode node) {
            children.add(node);
            return this;
        }

        @Override
        public NodeStatus update(float deltaTime) {
            for (BTNode child : children) {
                NodeStatus status = child.update(deltaTime);
                if (status != NodeStatus.FAILURE) {
                    return status;
                }
            }
            return NodeStatus.FAILURE;
        }
    }

    public static class ActionNode extends BTNode {
        private java.util.function.Function<Float, NodeStatus> action;

        public ActionNode(String name, java.util.function.Function<Float, NodeStatus> action) {
            super(name);
            this.action = action;
        }

        @Override
        public NodeStatus update(float deltaTime) {
            return action.apply(deltaTime);
        }
    }

    private BTNode root;

    public BehaviorTree(BTNode root) {
        this.root = root;
    }

    public void update(float deltaTime) {
        if (root != null) {
            root.update(deltaTime);
        }
    }

    public BTNode getRoot() { return root; }
}

