package com.gameengine.events;

import java.util.*;

public class EventManager {
    private static EventManager instance;
    private Map<Class<?>, List<EventListener>> listeners;
    private Queue<GameEvent> eventQueue;

    private EventManager() {
        this.listeners = new HashMap<>();
        this.eventQueue = new LinkedList<>();
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void subscribe(Class<?> eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    public void unsubscribe(Class<?> eventType, EventListener listener) {
        List<EventListener> list = listeners.get(eventType);
        if (list != null) {
            list.remove(listener);
        }
    }

    public void publish(GameEvent event) {
        eventQueue.add(event);
    }

    public void processEvents() {
        while (!eventQueue.isEmpty()) {
            GameEvent event = eventQueue.poll();
            List<EventListener> eventListeners = listeners.get(event.getClass());

            if (eventListeners != null) {
                for (EventListener listener : eventListeners) {
                    listener.onEvent(event);
                }
            }
        }
    }

    public int getQueueSize() { return eventQueue.size(); }
}

