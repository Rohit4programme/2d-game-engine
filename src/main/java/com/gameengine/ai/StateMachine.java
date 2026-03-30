package com.gameengine.ai;

import java.util.*;

public class StateMachine {

    public interface State {
        void onEnter();
        void onUpdate(float deltaTime);
        void onExit();
    }

    private Map<String, State> states;
    private State currentState;
    private String currentStateName;

    public StateMachine() {
        this.states = new HashMap<>();
        this.currentState = null;
        this.currentStateName = null;
    }

    public void addState(String name, State state) {
        states.put(name, state);
    }

    public void transitionTo(String stateName) {
        if (!states.containsKey(stateName)) {
            System.err.println("State not found: " + stateName);
            return;
        }

        if (currentState != null) {
            currentState.onExit();
        }

        currentStateName = stateName;
        currentState = states.get(stateName);
        currentState.onEnter();
    }

    public void update(float deltaTime) {
        if (currentState != null) {
            currentState.onUpdate(deltaTime);
        }
    }

    public String getCurrentStateName() { return currentStateName; }
    public State getCurrentState() { return currentState; }
    public Collection<String> getStates() { return states.keySet(); }
}

