package com.gameengine.gameplay;

import java.util.*;

public class InventorySystem {

    public static class InventoryItem {
        public String id;
        public String name;
        public String description;
        public int quantity;
        public int maxQuantity;
        public String iconPath;

        public InventoryItem(String id, String name, int maxQty) {
            this.id = id;
            this.name = name;
            this.maxQuantity = maxQty;
            this.quantity = 1;
            this.description = "";
            this.iconPath = "";
        }
    }

    private Map<String, InventoryItem> items;
    private int capacity;
    private int currentWeight;

    public InventorySystem(int capacity) {
        this.items = new HashMap<>();
        this.capacity = capacity;
        this.currentWeight = 0;
    }

    public boolean addItem(InventoryItem item) {
        if (items.containsKey(item.id)) {
            InventoryItem existing = items.get(item.id);
            if (existing.quantity < existing.maxQuantity) {
                existing.quantity++;
                return true;
            }
        } else if (items.size() < capacity) {
            items.put(item.id, item);
            return true;
        }
        return false;
    }

    public boolean removeItem(String itemId) {
        InventoryItem item = items.remove(itemId);
        return item != null;
    }

    public InventoryItem getItem(String itemId) {
        return items.get(itemId);
    }

    public boolean useItem(String itemId) {
        InventoryItem item = items.get(itemId);
        if (item != null) {
            item.quantity--;
            if (item.quantity <= 0) {
                items.remove(itemId);
            }
            return true;
        }
        return false;
    }

    public boolean isFull() {
        return items.size() >= capacity;
    }

    public Collection<InventoryItem> getAllItems() {
        return new ArrayList<>(items.values());
    }

    public int getCapacity() { return capacity; }
    public int getItemCount() { return items.size(); }
    public int getCurrentWeight() { return currentWeight; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
}

